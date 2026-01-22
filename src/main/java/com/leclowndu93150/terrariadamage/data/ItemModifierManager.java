package com.leclowndu93150.terrariadamage.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.leclowndu93150.terrariadamage.Terrariadamage;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

public class ItemModifierManager extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final ItemModifierManager INSTANCE = new ItemModifierManager();

    private final Map<Item, List<ModifierEntry>> itemModifiers = new HashMap<>();

    public ItemModifierManager() {
        super(GSON, "terrariadamage/item_modifiers");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resources, ResourceManager resourceManager, ProfilerFiller profiler) {
        itemModifiers.clear();

        for (Map.Entry<ResourceLocation, JsonElement> entry : resources.entrySet()) {
            try {
                var json = entry.getValue().getAsJsonObject();
                var itemId = new ResourceLocation(json.get("item").getAsString());
                var item = ForgeRegistries.ITEMS.getValue(itemId);

                if (item == null) {
                    continue;
                }

                var modifiersArray = json.getAsJsonArray("modifiers");
                List<ModifierEntry> modifiers = new ArrayList<>();

                for (var modifierElement : modifiersArray) {
                    var modifierObj = modifierElement.getAsJsonObject();
                    var attributeId = new ResourceLocation(modifierObj.get("attribute").getAsString());
                    var attribute = ForgeRegistries.ATTRIBUTES.getValue(attributeId);

                    if (attribute == null) {
                        continue;
                    }

                    var uuid = UUID.fromString(modifierObj.get("uuid").getAsString());
                    var name = modifierObj.get("name").getAsString();
                    var amount = modifierObj.get("amount").getAsDouble();
                    var operation = AttributeModifier.Operation.valueOf(
                            modifierObj.get("operation").getAsString().toUpperCase()
                    );
                    var slot = modifierObj.get("slot").getAsString();

                    modifiers.add(new ModifierEntry(attribute, uuid, name, amount, operation, slot));
                }

                itemModifiers.put(item, modifiers);

            } catch (Exception e) {
                Terrariadamage.LOGGER.error("Failed to load item modifier: {}", entry.getKey(), e);
            }
        }

        Terrariadamage.LOGGER.info("Loaded {} item modifier definitions", itemModifiers.size());
    }

    public List<ModifierEntry> getModifiers(Item item) {
        return itemModifiers.getOrDefault(item, Collections.emptyList());
    }

    public record ModifierEntry(
            Attribute attribute,
            UUID uuid,
            String name,
            double amount,
            AttributeModifier.Operation operation,
            String slot
    ) {
        public AttributeModifier createModifier() {
            return new AttributeModifier(uuid, name, amount, operation);
        }
    }
}

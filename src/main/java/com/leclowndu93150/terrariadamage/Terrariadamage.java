package com.leclowndu93150.terrariadamage;

import com.leclowndu93150.terrariadamage.data.ItemModifierManager;
import com.leclowndu93150.terrariadamage.init.TDAttributes;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Terrariadamage.MODID)
public class Terrariadamage {

    public static final String MODID = "terrariadamage";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Terrariadamage() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        TDAttributes.register(modEventBus);

        MinecraftForge.EVENT_BUS.addListener(this::onAddReloadListener);
    }

    private void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(ItemModifierManager.INSTANCE);
    }
}

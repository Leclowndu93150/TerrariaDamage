# Terraria Damage Classes

A Minecraft Forge 1.20.1 library mod that implements Terraria-style damage classes. Weapons are classified into damage types (Melee, Ranged, Magic, Summon), and armor can provide class-specific bonuses.

## Features

- **Damage Classes**: Melee, Ranged, Magic, Summon, Generic
- **Class-Specific Bonuses**: Armor can boost specific damage types
- **Additional Combat Stats**: Knockback, Attack Speed, Crit Chance
- **Fully Data-Driven**: Configure everything via JSON datapacks
- **Vanilla Tooltip Integration**: Uses vanilla attribute display (no hacky tooltip modifications)

## For Modpack Makers / Datapack Authors

### Classifying Weapons

Add items to damage class tags:

```
data/yourpack/tags/items/terrariadamage/damage_class/melee.json
```

```json
{
  "replace": false,
  "values": [
    "minecraft:iron_pickaxe",
    "yourmod:custom_sword"
  ]
}
```

Available tags:
- `terrariadamage:damage_class/melee`
- `terrariadamage:damage_class/ranged`
- `terrariadamage:damage_class/magic`
- `terrariadamage:damage_class/summon`

### Adding Armor Bonuses

Create item modifier files:

```
data/yourpack/terrariadamage/item_modifiers/my_helmet.json
```

```json
{
  "item": "minecraft:diamond_helmet",
  "modifiers": [
    {
      "attribute": "terrariadamage:melee_damage_bonus",
      "uuid": "a1b2c3d4-0001-4a5b-8c9d-0e1f2a3b4c5d",
      "name": "Diamond Melee Bonus",
      "amount": 0.10,
      "operation": "multiply_total",
      "slot": "head"
    }
  ]
}
```

### Available Attributes

| Attribute | Description | Operation | Base Value |
|-----------|-------------|-----------|------------|
| `terrariadamage:melee_damage_bonus` | Melee weapon damage | `multiply_total` | 1.0 |
| `terrariadamage:ranged_damage_bonus` | Ranged weapon damage | `multiply_total` | 1.0 |
| `terrariadamage:magic_damage_bonus` | Magic weapon damage | `multiply_total` | 1.0 |
| `terrariadamage:summon_damage_bonus` | Summon weapon damage | `multiply_total` | 1.0 |
| `terrariadamage:all_damage_bonus` | All damage types | `multiply_total` | 1.0 |
| `terrariadamage:knockback_bonus` | Knockback (melee only) | `multiply_total` | 1.0 |
| `terrariadamage:attack_speed_bonus` | Attack speed | `multiply_total` | 1.0 |
| `terrariadamage:crit_chance` | Critical hit chance | `addition` | 0.0 |

### Operations

- **`multiply_total`**: For percentage bonuses. Amount `0.05` = +5% bonus. Stacks multiplicatively.
- **`addition`**: For crit chance. Amount `0.05` = 5% crit chance. Stacks additively.

### Slot Values

`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`, `any`

## For Mod Developers

### Maven/Gradle

```gradle
// Add to your build.gradle
dependencies {
    implementation fg.deobf("com.leclowndu93150:terrariadamage:VERSION")
}
```

### API Usage

```java
import com.leclowndu93150.terrariadamage.api.DamageClass;
import com.leclowndu93150.terrariadamage.api.TDamageAPI;

// Get weapon's damage class
ItemStack weapon = player.getMainHandItem();
DamageClass damageClass = TDamageAPI.getDamageClass(weapon);

// Check specific class
if (TDamageAPI.isMeleeWeapon(weapon)) {
    // ...
}

// Get attribute for use in armor
Attribute meleeBonus = TDamageAPI.getMeleeDamageBonusAttribute();
```

### Adding Attributes to Custom Armor

```java
public class MyArmor extends ArmorItem {
    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        var builder = ImmutableMultimap.<Attribute, AttributeModifier>builder();
        builder.putAll(super.getDefaultAttributeModifiers(slot));

        if (slot == this.getEquipmentSlot()) {
            builder.put(
                TDamageAPI.getMeleeDamageBonusAttribute(),
                new AttributeModifier(
                    UUID.fromString("your-uuid-here"),
                    "My Armor Melee Bonus",
                    0.10, // +10%
                    AttributeModifier.Operation.MULTIPLY_TOTAL
                )
            );
        }

        return builder.build();
    }
}
```

## Example Datapack

An example datapack is included in `src/main/resources/examplepack/`. Copy it to your world's `datapacks` folder to test.

The example adds bonuses to iron armor:
- Iron Helmet: +5% Melee Damage, +5% Crit Chance
- Iron Chestplate: +8% Melee Damage, +15% Knockback
- Iron Leggings: +6% Melee Damage, +10% Attack Speed
- Iron Boots: +4% Melee Damage

## How It Works

1. **Weapon Classification**: Weapons are tagged into damage classes via item tags
2. **Attribute System**: Custom attributes track damage bonuses per class
3. **Damage Calculation**: When attacking, the mod checks the weapon's class and applies relevant bonuses
4. **Tooltip Display**: Uses vanilla's `MULTIPLY_TOTAL` operation for automatic percentage display

### Stacking Behavior

Damage bonuses stack **multiplicatively**:
- Helmet: +5% (1.05x)
- Chestplate: +8% (1.08x)
- Total: 1.05 × 1.08 = 1.134 (13.4% bonus)

Crit chance stacks **additively**:
- Helmet: +5%
- Boots: +3%
- Total: 8% crit chance

## License

MIT

Terraria Damage Classes - Example Datapack
==========================================

This is an example datapack showing how to use Terraria Damage Classes.

To use this datapack:
1. Copy the "examplepack" folder into your world's "datapacks" folder
2. Run /reload in-game

What this example does:
-----------------------
Iron Helmet:
  - +5% Melee Damage
  - +5% Crit Chance

Iron Chestplate:
  - +8% Melee Damage
  - +15% Knockback (melee only)

Iron Leggings:
  - +6% Melee Damage
  - +10% Attack Speed

Iron Boots:
  - +4% Melee Damage

Full Set Bonuses:
  - Melee Damage: stacks multiplicatively (1.05 * 1.08 * 1.06 * 1.04 = ~25% total)
  - 5% Crit Chance
  - 15% Knockback
  - 10% Attack Speed

Also tags iron pickaxe, shovel, and hoe as melee weapons.


File Structure:
---------------
examplepack/
├── pack.mcmeta
├── README.txt
└── data/
    └── terrariadamage_example/
        ├── terrariadamage/
        │   └── item_modifiers/
        │       ├── iron_helmet.json
        │       ├── iron_chestplate.json
        │       ├── iron_leggings.json
        │       └── iron_boots.json
        └── tags/
            └── items/
                └── terrariadamage/
                    └── damage_class/
                        └── melee.json


JSON Format for Item Modifiers:
-------------------------------
{
  "item": "minecraft:iron_helmet",
  "modifiers": [
    {
      "attribute": "terrariadamage:melee_damage_bonus",
      "uuid": "unique-uuid-here",
      "name": "Modifier Display Name",
      "amount": 0.05,
      "operation": "multiply_total",
      "slot": "head"
    }
  ]
}


Available Attributes:
---------------------
Damage Bonuses (use multiply_total, base value 1.0):
  - terrariadamage:melee_damage_bonus    - Melee weapon damage
  - terrariadamage:ranged_damage_bonus   - Ranged weapon damage
  - terrariadamage:magic_damage_bonus    - Magic weapon damage
  - terrariadamage:summon_damage_bonus   - Summon weapon damage
  - terrariadamage:all_damage_bonus      - All damage types

Combat Modifiers (use multiply_total, base value 1.0):
  - terrariadamage:knockback_bonus       - Knockback strength (melee only)
  - terrariadamage:attack_speed_bonus    - Attack speed

Crit Chance (use addition, base value 0.0):
  - terrariadamage:crit_chance           - Chance for 1.5x critical hit (0.0-1.0)


Operations:
-----------
- multiply_total: Multiplies the final value. Use for percentage bonuses.
                  Amount 0.05 = +5% bonus, displayed as "+5% Attribute Name"
                  Multiple bonuses stack multiplicatively.

- addition:       Adds directly to base value. Use for crit_chance.
                  Amount 0.05 = 5% crit chance

- multiply_base:  Multiplies only the base value (before other modifiers).


Slot Values:
------------
head, chest, legs, feet, mainhand, offhand, any


Damage Class Tags:
------------------
To classify weapons, add items to these tags:
  - terrariadamage:damage_class/melee
  - terrariadamage:damage_class/ranged
  - terrariadamage:damage_class/magic
  - terrariadamage:damage_class/summon

Example tag file (data/yourmod/tags/items/terrariadamage/damage_class/melee.json):
{
  "replace": false,
  "values": [
    "minecraft:iron_pickaxe",
    "minecraft:iron_shovel",
    "yourmod:custom_sword"
  ]
}

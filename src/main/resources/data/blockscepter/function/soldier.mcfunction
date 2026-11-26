summon armor_stand ~ ~ ~ {Pose:{Head:[-15f,0f,0f],LeftArm:[-120f,-30f,0f]},Tags:["god_armors"],ShowArms:1b,NoBasePlate:1b}
data modify entity @n[type=armor_stand] HandItems[0] set value {id:"netherite_pickaxe",components:{enchantments:{levels:{efficiency:5,fortune:3,unbreaking:3,mending:1}}}}
data modify entity @n[type=armor_stand] HandItems[1] set value {id:"netherite_sword",components:{enchantments:{levels:{sharpness:5,sweeping_edge:3,looting:3,fire_aspect:2,unbreaking:3,mending:1}}}}
data modify entity @n[type=armor_stand] ArmorItems[0] set value {id:netherite_boots,components:{"minecraft:enchantments":{levels:{protection:4,depth_strider:3,soul_speed:3,feather_falling:4,unbreaking:3,mending:1}}}}
data modify entity @n[type=armor_stand] ArmorItems[1] set value {id:netherite_leggings,components:{"minecraft:enchantments":{levels:{protection:4,swift_sneak:3,unbreaking:3,mending:1}}}}
data modify entity @n[type=armor_stand] ArmorItems[2] set value {id:netherite_chestplate,components:{"minecraft:enchantments":{levels:{protection:4,unbreaking:3,mending:1}}}}
data modify entity @n[type=armor_stand] ArmorItems[3] set value {id:netherite_helmet,components:{"minecraft:enchantments":{levels:{protection:4,aqua_affinity:1,respiration:3,unbreaking:3,mending:1}}}}
give @s crossbow[custom_model_data=3]
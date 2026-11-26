#give @s crossbow[custom_data={com.blockscepter.entity.model.BlackHoleModel:1},custom_model_data=1145,enchantments={unbreaking:5}]
setblock ~ ~ ~ chest
item replace block ~ ~ ~ container.1 with shulker_box[custom_name='"配方"']
item replace block ~ ~ ~ container.2 with shulker_box[custom_name='"可用物品"']
item replace block ~ ~ ~ container.3 with shulker_box[custom_name='"可用物品"']
item replace block ~ ~ ~ container.0 with writable_book[writable_book_content={pages:[{raw:"权杖使用方法:主手持权杖,副手持物品,右键或丢弃(默认Q)使用相关功能......测试函数：/function blockscepter:1test......权杖、创造核心配方见潜影盒"}]}]

data modify block ~ ~ ~ Items[1].components."minecraft:container" set value [{item:{id:"netherite_ingot"},slot:0},{item:{id:nether_star},slot:1},{item:{id:"netherite_ingot"},slot:2},{item:{id:diamond},slot:9},{item:{id:"blaze_rod"},slot:10},{item:{id:diamond},slot:11},{item:{id:ender_eye},slot:18},{item:{id:"breeze_rod"},slot:19},{item:{id:ender_eye},slot:20},{item:{id:"blockscepter:blockscepter"},slot:12},{slot:5,item:{id:"netherite_block"}},{slot:6,item:{id:"nether_star"}},{slot:7,item:{id:"obsidian"}},{slot:14,item:{id:"diamond_block"}},{slot:15,item:{id:"grass_block"}},{slot:16,item:{id:"lodestone"}},{slot:23,item:{id:"purpur_block"}},{slot:24,item:{id:"dragon_egg"}},{slot:25,item:{id:"ender_eye"}},{slot:17,item:{id:"blockscepter:creation_core"}},{slot:22,item:{id:"blockscepter:creation_scepter"}}]

data modify block ~ ~ ~ Items[2].components."minecraft:container" set value [{item:{id:redstone_block},slot:0},{item:{id:"brewing_stand"},slot:1},{item:{id:"netherite_block"},slot:2},{item:{id:"totem_of_undying"},slot:3},{item:{id:"tnt"},slot:4},{item:{id:"campfire"},slot:5},{item:{id:obsidian},slot:6},{item:{id:"ender_pearl"},slot:7},{item:{id:"jukebox"},slot:8},{item:{id:"enchanted_golden_apple"},slot:9},{item:{id:"ice"},slot:10},{item:{id:"lapis_block"},slot:11},{item:{id:"lightning_rod"},slot:12},{item:{id:"bedrock"},slot:13},{item:{id:"netherrack"},slot:14},{item:{id:bell},slot:15},{item:{id:"piston"},slot:16},{item:{id:"pointed_dripstone"},slot:17},{item:{id:"anvil"},slot:18},{item:{id:"snow_block"},slot:19},{item:{id:beacon},slot:20},{item:{id:"wither_skeleton_skull"},slot:21},{item:{id:"cobweb"},slot:22},{item:{id:"oak_log"},slot:23},{item:{id:"enchanting_table"},slot:24},{item:{id:"experience_bottle"},slot:25},{item:{id:"cauldron"},slot:26}]

data modify block ~ ~ ~ Items[3].components."minecraft:container" set value [{slot:0,item:{id:"emerald_block"}},{item:{id:"netherite_sword"},slot:1},{item:{id:"note_block"},slot:2},{slot:3,item:{id:"diamond_block"}},{item:{id:"gold_block"},slot:4},{item:{id:"jungle_log"},slot:5}]


#{id:"writable_book",Slot:21,components:{writable_book_content:{pages:[{raw:"权杖使用方法:主手持权杖,副手持物品,右键或丢弃(默认Q)使用相关功能"}]}}}
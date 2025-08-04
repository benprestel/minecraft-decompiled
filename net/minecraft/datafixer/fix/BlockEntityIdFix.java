/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlockEntityIdFix
/*    */   extends DataFix
/*    */ {
/*    */   public static final Map<String, String> RENAMED_BLOCK_ENTITIES;
/*    */   
/*    */   public BlockEntityIdFix(Schema schema, boolean bl) {
/* 41 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 46 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 47 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ITEM_STACK);
/* 48 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/* 49 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType2 = getOutputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/* 50 */     return TypeRewriteRule.seq(
/* 51 */         convertUnchecked("item stack block entity name hook converter", type, type2), 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 56 */         fixTypeEverywhere("BlockEntityIdFix", (Type)taggedChoiceType, (Type)taggedChoiceType2, dynamicOps -> ()));
/*    */   }
/*    */   
/*    */   static {
/*    */     RENAMED_BLOCK_ENTITIES = (Map<String, String>)DataFixUtils.make(Maps.newHashMap(), map -> {
/*    */           map.put("Airportal", "minecraft:end_portal");
/*    */           map.put("Banner", "minecraft:banner");
/*    */           map.put("Beacon", "minecraft:beacon");
/*    */           map.put("Cauldron", "minecraft:brewing_stand");
/*    */           map.put("Chest", "minecraft:chest");
/*    */           map.put("Comparator", "minecraft:comparator");
/*    */           map.put("Control", "minecraft:command_block");
/*    */           map.put("DLDetector", "minecraft:daylight_detector");
/*    */           map.put("Dropper", "minecraft:dropper");
/*    */           map.put("EnchantTable", "minecraft:enchanting_table");
/*    */           map.put("EndGateway", "minecraft:end_gateway");
/*    */           map.put("EnderChest", "minecraft:ender_chest");
/*    */           map.put("FlowerPot", "minecraft:flower_pot");
/*    */           map.put("Furnace", "minecraft:furnace");
/*    */           map.put("Hopper", "minecraft:hopper");
/*    */           map.put("MobSpawner", "minecraft:mob_spawner");
/*    */           map.put("Music", "minecraft:noteblock");
/*    */           map.put("Piston", "minecraft:piston");
/*    */           map.put("RecordPlayer", "minecraft:jukebox");
/*    */           map.put("Sign", "minecraft:sign");
/*    */           map.put("Skull", "minecraft:skull");
/*    */           map.put("Structure", "minecraft:structure_block");
/*    */           map.put("Trap", "minecraft:dispenser");
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityIdFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
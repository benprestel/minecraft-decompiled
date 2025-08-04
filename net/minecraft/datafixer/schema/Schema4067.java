/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4067 extends IdentifierNormalizingSchema {
/*    */   public Schema4067(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 17 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 18 */     map.remove("minecraft:boat");
/* 19 */     map.remove("minecraft:chest_boat");
/* 20 */     registerSimple(map, "minecraft:oak_boat");
/* 21 */     registerSimple(map, "minecraft:spruce_boat");
/* 22 */     registerSimple(map, "minecraft:birch_boat");
/* 23 */     registerSimple(map, "minecraft:jungle_boat");
/* 24 */     registerSimple(map, "minecraft:acacia_boat");
/* 25 */     registerSimple(map, "minecraft:cherry_boat");
/* 26 */     registerSimple(map, "minecraft:dark_oak_boat");
/* 27 */     registerSimple(map, "minecraft:mangrove_boat");
/* 28 */     registerSimple(map, "minecraft:bamboo_raft");
/* 29 */     registerChestBoatFix(map, "minecraft:oak_chest_boat");
/* 30 */     registerChestBoatFix(map, "minecraft:spruce_chest_boat");
/* 31 */     registerChestBoatFix(map, "minecraft:birch_chest_boat");
/* 32 */     registerChestBoatFix(map, "minecraft:jungle_chest_boat");
/* 33 */     registerChestBoatFix(map, "minecraft:acacia_chest_boat");
/* 34 */     registerChestBoatFix(map, "minecraft:cherry_chest_boat");
/* 35 */     registerChestBoatFix(map, "minecraft:dark_oak_chest_boat");
/* 36 */     registerChestBoatFix(map, "minecraft:mangrove_chest_boat");
/* 37 */     registerChestBoatFix(map, "minecraft:bamboo_chest_raft");
/* 38 */     return map;
/*    */   }
/*    */   
/*    */   private void registerChestBoatFix(Map<String, Supplier<TypeTemplate>> map, String entityId) {
/* 42 */     register(map, entityId, string -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(this))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4067.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
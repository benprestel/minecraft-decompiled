/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema1458 extends IdentifierNormalizingSchema {
/*    */   public Schema1458(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) {
/* 17 */     super.registerTypes(schema, map, map2);
/*    */ 
/*    */ 
/*    */     
/* 21 */     schema.registerType(true, TypeReferences.ENTITY, () -> DSL.and(TypeReferences.ENTITY_EQUIPMENT.in(schema), DSL.optionalFields("CustomName", TypeReferences.TEXT_COMPONENT.in(schema), (TypeTemplate)DSL.taggedChoiceLazy("id", getIdentifierType(), map))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 30 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 31 */     schema.register(map, "minecraft:beacon", () -> customName(schema));
/* 32 */     schema.register(map, "minecraft:banner", () -> customName(schema));
/* 33 */     schema.register(map, "minecraft:brewing_stand", () -> itemsAndCustomName(schema));
/* 34 */     schema.register(map, "minecraft:chest", () -> itemsAndCustomName(schema));
/* 35 */     schema.register(map, "minecraft:trapped_chest", () -> itemsAndCustomName(schema));
/* 36 */     schema.register(map, "minecraft:dispenser", () -> itemsAndCustomName(schema));
/* 37 */     schema.register(map, "minecraft:dropper", () -> itemsAndCustomName(schema));
/* 38 */     schema.register(map, "minecraft:enchanting_table", () -> customName(schema));
/* 39 */     schema.register(map, "minecraft:furnace", () -> itemsAndCustomName(schema));
/* 40 */     schema.register(map, "minecraft:hopper", () -> itemsAndCustomName(schema));
/* 41 */     schema.register(map, "minecraft:shulker_box", () -> itemsAndCustomName(schema));
/* 42 */     return map;
/*    */   }
/*    */   
/*    */   public static TypeTemplate itemsAndCustomName(Schema schema) {
/* 46 */     return DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "CustomName", TypeReferences.TEXT_COMPONENT.in(schema));
/*    */   }
/*    */   
/*    */   public static TypeTemplate customName(Schema schema) {
/* 50 */     return DSL.optionalFields("CustomName", TypeReferences.TEXT_COMPONENT.in(schema));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1458.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
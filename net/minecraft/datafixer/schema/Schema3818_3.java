/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.SequencedMap;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3818_3 extends IdentifierNormalizingSchema {
/*    */   public Schema3818_3(int i, Schema schema) {
/* 14 */     super(i, schema);
/*    */   }
/*    */   
/*    */   public static SequencedMap<String, Supplier<TypeTemplate>> method_63573(Schema schema) {
/* 18 */     LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<>();
/* 19 */     linkedHashMap.put("minecraft:bees", () -> DSL.list(DSL.optionalFields("entity_data", TypeReferences.ENTITY_TREE.in(schema))));
/* 20 */     linkedHashMap.put("minecraft:block_entity_data", () -> TypeReferences.BLOCK_ENTITY.in(schema));
/* 21 */     linkedHashMap.put("minecraft:bundle_contents", () -> DSL.list(TypeReferences.ITEM_STACK.in(schema)));
/*    */ 
/*    */     
/* 24 */     linkedHashMap.put("minecraft:can_break", () -> DSL.optionalFields("predicates", DSL.list(DSL.optionalFields("blocks", DSL.or(TypeReferences.BLOCK_NAME.in(schema), DSL.list(TypeReferences.BLOCK_NAME.in(schema)))))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 30 */     linkedHashMap.put("minecraft:can_place_on", () -> DSL.optionalFields("predicates", DSL.list(DSL.optionalFields("blocks", DSL.or(TypeReferences.BLOCK_NAME.in(schema), DSL.list(TypeReferences.BLOCK_NAME.in(schema)))))));
/*    */ 
/*    */ 
/*    */     
/* 34 */     linkedHashMap.put("minecraft:charged_projectiles", () -> DSL.list(TypeReferences.ITEM_STACK.in(schema)));
/* 35 */     linkedHashMap.put("minecraft:container", () -> DSL.list(DSL.optionalFields("item", TypeReferences.ITEM_STACK.in(schema))));
/* 36 */     linkedHashMap.put("minecraft:entity_data", () -> TypeReferences.ENTITY_TREE.in(schema));
/* 37 */     linkedHashMap.put("minecraft:pot_decorations", () -> DSL.list(TypeReferences.ITEM_NAME.in(schema)));
/* 38 */     linkedHashMap.put("minecraft:food", () -> DSL.optionalFields("using_converts_to", TypeReferences.ITEM_STACK.in(schema)));
/* 39 */     linkedHashMap.put("minecraft:custom_name", () -> TypeReferences.TEXT_COMPONENT.in(schema));
/* 40 */     linkedHashMap.put("minecraft:item_name", () -> TypeReferences.TEXT_COMPONENT.in(schema));
/* 41 */     linkedHashMap.put("minecraft:lore", () -> DSL.list(TypeReferences.TEXT_COMPONENT.in(schema)));
/*    */ 
/*    */     
/* 44 */     linkedHashMap.put("minecraft:written_book_content", () -> DSL.optionalFields("pages", DSL.list(DSL.or(DSL.optionalFields("raw", TypeReferences.TEXT_COMPONENT.in(schema), "filtered", TypeReferences.TEXT_COMPONENT.in(schema)), TypeReferences.TEXT_COMPONENT.in(schema)))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 54 */     return (SequencedMap)linkedHashMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) {
/* 59 */     super.registerTypes(schema, map, map2);
/* 60 */     schema.registerType(true, TypeReferences.DATA_COMPONENTS, () -> DSL.optionalFieldsLazy((Map)method_63573(schema)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3818_3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
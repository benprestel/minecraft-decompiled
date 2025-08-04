/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.SequencedMap;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4059 extends IdentifierNormalizingSchema {
/*    */   public Schema4059(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */   
/*    */   public static SequencedMap<String, Supplier<TypeTemplate>> method_63584(Schema schema) {
/* 17 */     SequencedMap<String, Supplier<TypeTemplate>> sequencedMap = Schema3818_3.method_63573(schema);
/* 18 */     sequencedMap.remove("minecraft:food");
/* 19 */     sequencedMap.put("minecraft:use_remainder", () -> TypeReferences.ITEM_STACK.in(schema));
/*    */ 
/*    */     
/* 22 */     sequencedMap.put("minecraft:equippable", () -> DSL.optionalFields("allowed_entities", DSL.or(TypeReferences.ENTITY_NAME.in(schema), DSL.list(TypeReferences.ENTITY_NAME.in(schema)))));
/*    */     
/* 24 */     return sequencedMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) {
/* 29 */     super.registerTypes(schema, map, map2);
/* 30 */     schema.registerType(true, TypeReferences.DATA_COMPONENTS, () -> DSL.optionalFieldsLazy((Map)method_63584(schema)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4059.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
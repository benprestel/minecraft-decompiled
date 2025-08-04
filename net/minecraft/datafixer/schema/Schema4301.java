/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4301 extends IdentifierNormalizingSchema {
/*    */   public Schema4301(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) {
/* 18 */     super.registerTypes(schema, map, map2);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 23 */     schema.registerType(true, TypeReferences.ENTITY_EQUIPMENT, () -> DSL.optional(DSL.field("equipment", DSL.optionalFields(new Pair[] { Pair.of("mainhand", TypeReferences.ITEM_STACK.in(schema)), Pair.of("offhand", TypeReferences.ITEM_STACK.in(schema)), Pair.of("feet", TypeReferences.ITEM_STACK.in(schema)), Pair.of("legs", TypeReferences.ITEM_STACK.in(schema)), Pair.of("chest", TypeReferences.ITEM_STACK.in(schema)), Pair.of("head", TypeReferences.ITEM_STACK.in(schema)), Pair.of("body", TypeReferences.ITEM_STACK.in(schema)), Pair.of("saddle", TypeReferences.ITEM_STACK.in(schema)) }))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4301.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
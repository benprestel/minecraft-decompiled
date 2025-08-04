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
/*    */ public class Schema4307 extends IdentifierNormalizingSchema {
/*    */   public Schema4307(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */   
/*    */   public static SequencedMap<String, Supplier<TypeTemplate>> method_67118(Schema schema) {
/* 17 */     SequencedMap<String, Supplier<TypeTemplate>> sequencedMap = Schema4059.method_63584(schema);
/* 18 */     sequencedMap.put("minecraft:can_place_on", () -> method_67119(schema));
/* 19 */     sequencedMap.put("minecraft:can_break", () -> method_67119(schema));
/* 20 */     return sequencedMap;
/*    */   }
/*    */   
/*    */   private static TypeTemplate method_67119(Schema schema) {
/* 24 */     TypeTemplate typeTemplate = DSL.optionalFields("blocks", DSL.or(TypeReferences.BLOCK_NAME.in(schema), DSL.list(TypeReferences.BLOCK_NAME.in(schema))));
/* 25 */     return DSL.or(typeTemplate, DSL.list(typeTemplate));
/*    */   }
/*    */ 
/*    */   
/*    */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) {
/* 30 */     super.registerTypes(schema, map, map2);
/* 31 */     schema.registerType(true, TypeReferences.DATA_COMPONENTS, () -> DSL.optionalFieldsLazy((Map)method_67118(schema)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4307.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
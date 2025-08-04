/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3439 extends IdentifierNormalizingSchema {
/*    */   public Schema3439(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 17 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 18 */     register(map, "minecraft:sign", () -> method_66179(schema));
/* 19 */     return map;
/*    */   }
/*    */   
/*    */   public static TypeTemplate method_66179(Schema schema) {
/* 23 */     return DSL.optionalFields("front_text", 
/*    */         
/* 25 */         DSL.optionalFields("messages", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema)), "filtered_messages", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema))), "back_text", 
/*    */         
/* 27 */         DSL.optionalFields("messages", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema)), "filtered_messages", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3439.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
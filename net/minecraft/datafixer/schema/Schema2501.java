/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema2501 extends IdentifierNormalizingSchema {
/*    */   public Schema2501(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void registerFurnace(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) {
/* 19 */     schema.register(map, name, () -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "CustomName", TypeReferences.TEXT_COMPONENT.in(schema), "RecipesUsed", DSL.compoundList(TypeReferences.RECIPE.in(schema), DSL.constType(DSL.intType()))));
/*    */   }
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
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 32 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 33 */     registerFurnace(schema, map, "minecraft:furnace");
/* 34 */     registerFurnace(schema, map, "minecraft:smoker");
/* 35 */     registerFurnace(schema, map, "minecraft:blast_furnace");
/* 36 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema2501.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
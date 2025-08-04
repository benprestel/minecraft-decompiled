/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema1920 extends IdentifierNormalizingSchema {
/*    */   public Schema1920(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */   
/*    */   protected static void method_17343(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) {
/* 16 */     schema.register(map, name, () -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 21 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 22 */     method_17343(schema, map, "minecraft:campfire");
/* 23 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1920.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
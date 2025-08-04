/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3938 extends IdentifierNormalizingSchema {
/*    */   public Schema3938(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */   
/*    */   protected static TypeTemplate method_59913(Schema schema) {
/* 16 */     return DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE
/* 17 */         .in(schema), "item", TypeReferences.ITEM_STACK.in(schema), "weapon", TypeReferences.ITEM_STACK.in(schema));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 23 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 24 */     schema.register(map, "minecraft:spectral_arrow", () -> method_59913(schema));
/* 25 */     schema.register(map, "minecraft:arrow", () -> method_59913(schema));
/* 26 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3938.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
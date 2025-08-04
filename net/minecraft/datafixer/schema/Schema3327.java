/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3327 extends IdentifierNormalizingSchema {
/*    */   public Schema3327(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 17 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/*    */ 
/*    */ 
/*    */     
/* 21 */     schema.register(map, "minecraft:decorated_pot", () -> DSL.optionalFields("shards", DSL.list(TypeReferences.ITEM_NAME.in(schema)), "item", TypeReferences.ITEM_STACK.in(schema)));
/*    */     
/* 23 */     schema.register(map, "minecraft:suspicious_sand", () -> DSL.optionalFields("item", TypeReferences.ITEM_STACK.in(schema)));
/* 24 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3327.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
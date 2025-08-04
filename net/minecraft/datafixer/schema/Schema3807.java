/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3807 extends IdentifierNormalizingSchema {
/*    */   public Schema3807(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 17 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/*    */ 
/*    */ 
/*    */     
/* 21 */     schema.register(map, "minecraft:vault", () -> DSL.optionalFields("config", DSL.optionalFields("key_item", TypeReferences.ITEM_STACK.in(schema)), "server_data", DSL.optionalFields("items_to_eject", DSL.list(TypeReferences.ITEM_STACK.in(schema))), "shared_data", DSL.optionalFields("display_item", TypeReferences.ITEM_STACK.in(schema))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 30 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3807.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
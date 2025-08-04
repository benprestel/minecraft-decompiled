/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema808 extends IdentifierNormalizingSchema {
/*    */   public Schema808(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */   
/*    */   protected static void targetItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String blockEntityId) {
/* 16 */     schema.register(map, blockEntityId, () -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 21 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 22 */     targetItems(schema, map, "minecraft:shulker_box");
/* 23 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema808.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
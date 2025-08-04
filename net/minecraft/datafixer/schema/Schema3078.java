/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema3078 extends IdentifierNormalizingSchema {
/*    */   public Schema3078(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */   
/*    */   protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/* 16 */     schema.registerSimple(map, entityId);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 21 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 22 */     targetEntityItems(schema, map, "minecraft:frog");
/* 23 */     targetEntityItems(schema, map, "minecraft:tadpole");
/* 24 */     return map;
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 29 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/*    */ 
/*    */ 
/*    */     
/* 33 */     schema.register(map, "minecraft:sculk_shrieker", () -> DSL.optionalFields("listener", DSL.optionalFields("event", DSL.optionalFields("game_event", TypeReferences.GAME_EVENT_NAME.in(schema)))));
/*    */ 
/*    */ 
/*    */     
/* 37 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3078.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema1470
/*    */   extends IdentifierNormalizingSchema {
/*    */   public Schema1470(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */   
/*    */   protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/* 17 */     schema.registerSimple(map, entityId);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 22 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 23 */     targetEntityItems(schema, map, "minecraft:turtle");
/* 24 */     targetEntityItems(schema, map, "minecraft:cod_mob");
/* 25 */     targetEntityItems(schema, map, "minecraft:tropical_fish");
/* 26 */     targetEntityItems(schema, map, "minecraft:salmon_mob");
/* 27 */     targetEntityItems(schema, map, "minecraft:puffer_fish");
/* 28 */     targetEntityItems(schema, map, "minecraft:phantom");
/* 29 */     targetEntityItems(schema, map, "minecraft:dolphin");
/* 30 */     targetEntityItems(schema, map, "minecraft:drowned");
/*    */ 
/*    */ 
/*    */     
/* 34 */     schema.register(map, "minecraft:trident", name -> DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE.in(schema), "Trident", TypeReferences.ITEM_STACK.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 38 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1470.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class Schema3438 extends IdentifierNormalizingSchema {
/*    */   public Schema3438(int i, Schema schema) {
/* 10 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 15 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 16 */     map.put("minecraft:brushable_block", map.remove("minecraft:suspicious_sand"));
/* 17 */     schema.registerSimple(map, "minecraft:calibrated_sculk_sensor");
/* 18 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema3438.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
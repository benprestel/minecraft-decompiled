/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class Schema1510 extends IdentifierNormalizingSchema {
/*    */   public Schema1510(int i, Schema schema) {
/* 10 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 15 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 16 */     map.put("minecraft:command_block_minecart", map.remove("minecraft:commandblock_minecart"));
/* 17 */     map.put("minecraft:end_crystal", map.remove("minecraft:ender_crystal"));
/* 18 */     map.put("minecraft:snow_golem", map.remove("minecraft:snowman"));
/* 19 */     map.put("minecraft:evoker", map.remove("minecraft:evocation_illager"));
/* 20 */     map.put("minecraft:evoker_fangs", map.remove("minecraft:evocation_fangs"));
/* 21 */     map.put("minecraft:illusioner", map.remove("minecraft:illusion_illager"));
/* 22 */     map.put("minecraft:vindicator", map.remove("minecraft:vindication_illager"));
/* 23 */     map.put("minecraft:iron_golem", map.remove("minecraft:villager_golem"));
/* 24 */     map.put("minecraft:experience_orb", map.remove("minecraft:xp_orb"));
/* 25 */     map.put("minecraft:experience_bottle", map.remove("minecraft:xp_bottle"));
/* 26 */     map.put("minecraft:eye_of_ender", map.remove("minecraft:eye_of_ender_signal"));
/* 27 */     map.put("minecraft:firework_rocket", map.remove("minecraft:fireworks_rocket"));
/* 28 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1510.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
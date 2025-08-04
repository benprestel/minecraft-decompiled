/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class Schema1486 extends IdentifierNormalizingSchema {
/*    */   public Schema1486(int i, Schema schema) {
/* 10 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 15 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 16 */     map.put("minecraft:cod", map.remove("minecraft:cod_mob"));
/* 17 */     map.put("minecraft:salmon", map.remove("minecraft:salmon_mob"));
/* 18 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1486.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
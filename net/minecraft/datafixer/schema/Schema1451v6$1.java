/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.types.templates.Hook;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements Hook.HookFunction
/*    */ {
/*    */   public <T> T apply(DynamicOps<T> ops, T value) {
/* 24 */     Dynamic<T> dynamic = new Dynamic(ops, value);
/* 25 */     return (T)((Dynamic)DataFixUtils.orElse(dynamic
/* 26 */         .get("CriteriaName").asString().result()
/*    */ 
/*    */         
/* 29 */         .map(criteriaName -> {
/*    */             int i = criteriaName.indexOf(':');
/*    */             if (i < 0) {
/*    */               return Pair.of("_special", criteriaName);
/*    */             }
/*    */             try {
/*    */               Identifier identifier = Identifier.splitOn(criteriaName.substring(0, i), '.');
/*    */               Identifier identifier2 = Identifier.splitOn(criteriaName.substring(i + 1), '.');
/*    */               return Pair.of(identifier.toString(), identifier2.toString());
/* 38 */             } catch (Exception exception) {
/*    */               
/*    */               return Pair.of("_special", criteriaName);
/*    */             }
/*    */           
/* 43 */           }).map(pair -> dynamic.set("CriteriaType", dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("type"), dynamic.createString((String)pair.getFirst()), dynamic.createString("id"), dynamic.createString((String)pair.getSecond()))))), dynamic))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 58 */       .getValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1451v6$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
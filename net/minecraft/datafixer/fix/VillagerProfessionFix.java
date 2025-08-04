/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class VillagerProfessionFix extends ChoiceFix {
/*    */   public VillagerProfessionFix(Schema outputSchema, String entity) {
/* 13 */     super(outputSchema, false, "Villager profession data fix (" + entity + ")", TypeReferences.ENTITY, entity);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 18 */     Dynamic<?> dynamic = (Dynamic)inputTyped.get(DSL.remainderFinder());
/* 19 */     return inputTyped.set(DSL.remainderFinder(), dynamic
/*    */         
/* 21 */         .remove("Profession")
/* 22 */         .remove("Career")
/* 23 */         .remove("CareerLevel")
/* 24 */         .set("VillagerData", dynamic
/*    */ 
/*    */           
/* 27 */           .createMap((Map)ImmutableMap.of(dynamic
/* 28 */               .createString("type"), dynamic.createString("minecraft:plains"), dynamic
/*    */               
/* 30 */               .createString("profession"), dynamic.createString(convertProfessionId(dynamic.get("Profession").asInt(0), dynamic.get("Career").asInt(0))), dynamic
/*    */               
/* 32 */               .createString("level"), DataFixUtils.orElse(dynamic.get("CareerLevel").result(), dynamic.createInt(1))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static String convertProfessionId(int professionId, int careerId) {
/* 41 */     if (professionId == 0) {
/* 42 */       if (careerId == 2)
/* 43 */         return "minecraft:fisherman"; 
/* 44 */       if (careerId == 3) {
/* 45 */         return "minecraft:shepherd";
/*    */       }
/* 47 */       return (careerId == 4) ? "minecraft:fletcher" : "minecraft:farmer";
/*    */     } 
/* 49 */     if (professionId == 1)
/* 50 */       return (careerId == 2) ? "minecraft:cartographer" : "minecraft:librarian"; 
/* 51 */     if (professionId == 2)
/* 52 */       return "minecraft:cleric"; 
/* 53 */     if (professionId == 3) {
/* 54 */       if (careerId == 2) {
/* 55 */         return "minecraft:weaponsmith";
/*    */       }
/* 57 */       return (careerId == 3) ? "minecraft:toolsmith" : "minecraft:armorer";
/*    */     } 
/* 59 */     if (professionId == 4) {
/* 60 */       return (careerId == 2) ? "minecraft:leatherworker" : "minecraft:butcher";
/*    */     }
/* 62 */     return (professionId == 5) ? "minecraft:nitwit" : "minecraft:none";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\VillagerProfessionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
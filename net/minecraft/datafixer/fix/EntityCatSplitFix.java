/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class EntityCatSplitFix extends EntitySimpleTransformFix {
/*    */   public EntityCatSplitFix(Schema schema, boolean bl) {
/* 10 */     super("EntityCatSplitFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entityDynamic) {
/* 15 */     if (Objects.equals("minecraft:ocelot", choice)) {
/* 16 */       int i = entityDynamic.get("CatType").asInt(0);
/* 17 */       if (i == 0) {
/* 18 */         String string = entityDynamic.get("Owner").asString("");
/* 19 */         String string2 = entityDynamic.get("OwnerUUID").asString("");
/* 20 */         if (string.length() > 0 || string2.length() > 0) {
/* 21 */           entityDynamic.set("Trusting", entityDynamic.createBoolean(true));
/*    */         }
/* 23 */       } else if (i > 0 && i < 4) {
/* 24 */         entityDynamic = entityDynamic.set("CatType", entityDynamic.createInt(i));
/* 25 */         entityDynamic = entityDynamic.set("OwnerUUID", entityDynamic.createString(entityDynamic.get("OwnerUUID").asString("")));
/* 26 */         return Pair.of("minecraft:cat", entityDynamic);
/*    */       } 
/*    */     } 
/*    */     
/* 30 */     return Pair.of(choice, entityDynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityCatSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
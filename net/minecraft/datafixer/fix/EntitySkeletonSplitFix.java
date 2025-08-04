/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class EntitySkeletonSplitFix extends EntitySimpleTransformFix {
/*    */   public EntitySkeletonSplitFix(Schema schema, boolean bl) {
/* 10 */     super("EntitySkeletonSplitFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entityDynamic) {
/* 15 */     if (Objects.equals(choice, "Skeleton")) {
/* 16 */       int i = entityDynamic.get("SkeletonType").asInt(0);
/* 17 */       if (i == 1) {
/* 18 */         choice = "WitherSkeleton";
/* 19 */       } else if (i == 2) {
/* 20 */         choice = "Stray";
/*    */       } 
/*    */     } 
/*    */     
/* 24 */     return Pair.of(choice, entityDynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntitySkeletonSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ 
/*    */ public class PointOfInterestRemoveFix extends PointOfInterestFix {
/*    */   private final Predicate<String> keepPredicate;
/*    */   
/*    */   public PointOfInterestRemoveFix(Schema outputSchema, String name, Predicate<String> removePredicate) {
/* 12 */     super(outputSchema, name);
/* 13 */     this.keepPredicate = removePredicate.negate();
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Stream<Dynamic<T>> update(Stream<Dynamic<T>> dynamics) {
/* 18 */     return dynamics.filter(this::shouldKeepRecord);
/*    */   }
/*    */   
/*    */   private <T> boolean shouldKeepRecord(Dynamic<T> dynamic) {
/* 22 */     return dynamic.get("type").asString().result().filter(this.keepPredicate).isPresent();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PointOfInterestRemoveFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
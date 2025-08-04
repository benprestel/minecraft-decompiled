/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.AdvancementProgress;
/*     */ import net.minecraft.advancement.criterion.CriterionProgress;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class AdvancementCriteriaPredicate
/*     */   extends Record
/*     */   implements PlayerPredicate.AdvancementPredicate
/*     */ {
/*     */   private final Object2BooleanMap<String> criteria;
/*     */   public static final Codec<AdvancementCriteriaPredicate> CODEC = Codecs.object2BooleanMap((Codec)Codec.STRING).xmap(AdvancementCriteriaPredicate::new, AdvancementCriteriaPredicate::criteria);
/*     */   
/*     */   AdvancementCriteriaPredicate(Object2BooleanMap<String> criteria) {
/*     */     this.criteria = criteria;
/*     */   }
/*     */   
/*     */   public boolean test(AdvancementProgress advancementProgress) {
/* 139 */     for (ObjectIterator<Object2BooleanMap.Entry<String>> objectIterator = this.criteria.object2BooleanEntrySet().iterator(); objectIterator.hasNext(); ) { Object2BooleanMap.Entry<String> entry = objectIterator.next();
/* 140 */       CriterionProgress criterionProgress = advancementProgress.getCriterionProgress((String)entry.getKey());
/* 141 */       if (criterionProgress == null || criterionProgress.isObtained() != entry.getBooleanValue()) {
/* 142 */         return false;
/*     */       } }
/*     */ 
/*     */     
/* 146 */     return true;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Object2BooleanMap<String> criteria() {
/*     */     return this.criteria;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\PlayerPredicate$AdvancementCriteriaPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
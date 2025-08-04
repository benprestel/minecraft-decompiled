/*     */ package net.minecraft.entity.ai;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Comparator;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.Angriness;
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
/*     */ @VisibleForTesting
/*     */ public final class SuspectComparator
/*     */   extends Record
/*     */   implements Comparator<Entity>
/*     */ {
/*     */   private final WardenAngerManager angerManagement;
/*     */   
/*     */   protected SuspectComparator(WardenAngerManager wardenAngerManager) {
/*     */     this.angerManagement = wardenAngerManager;
/*     */   }
/*     */   
/*     */   public int compare(Entity entity, Entity entity2) {
/* 182 */     if (entity.equals(entity2)) {
/* 183 */       return 0;
/*     */     }
/* 185 */     int i = this.angerManagement.suspectsToAngerLevel.getOrDefault(entity, 0);
/* 186 */     int j = this.angerManagement.suspectsToAngerLevel.getOrDefault(entity2, 0);
/* 187 */     this.angerManagement.primeAnger = Math.max(this.angerManagement.primeAnger, Math.max(i, j));
/* 188 */     boolean bl = Angriness.getForAnger(i).isAngry();
/* 189 */     boolean bl2 = Angriness.getForAnger(j).isAngry();
/* 190 */     if (bl != bl2) {
/* 191 */       return bl ? -1 : 1;
/*     */     }
/* 193 */     boolean bl3 = entity instanceof net.minecraft.entity.player.PlayerEntity;
/* 194 */     boolean bl4 = entity2 instanceof net.minecraft.entity.player.PlayerEntity;
/* 195 */     if (bl3 != bl4) {
/* 196 */       return bl3 ? -1 : 1;
/*     */     }
/* 198 */     return Integer.compare(j, i);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public WardenAngerManager angerManagement() {
/*     */     return this.angerManagement;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\WardenAngerManager$SuspectComparator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
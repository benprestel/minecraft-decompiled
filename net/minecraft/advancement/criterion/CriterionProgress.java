/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CriterionProgress
/*    */ {
/*    */   @Nullable
/*    */   private Instant obtainedTime;
/*    */   
/*    */   public CriterionProgress() {}
/*    */   
/*    */   public CriterionProgress(Instant obtainedTime) {
/* 15 */     this.obtainedTime = obtainedTime;
/*    */   }
/*    */   
/*    */   public boolean isObtained() {
/* 19 */     return (this.obtainedTime != null);
/*    */   }
/*    */   
/*    */   public void obtain() {
/* 23 */     this.obtainedTime = Instant.now();
/*    */   }
/*    */   
/*    */   public void reset() {
/* 27 */     this.obtainedTime = null;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Instant getObtainedTime() {
/* 32 */     return this.obtainedTime;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 36 */     return "CriterionProgress{obtained=" + String.valueOf((this.obtainedTime == null) ? "false" : this.obtainedTime) + "}";
/*    */   }
/*    */   
/*    */   public void toPacket(PacketByteBuf buf) {
/* 40 */     buf.writeNullable(this.obtainedTime, PacketByteBuf::writeInstant);
/*    */   }
/*    */   
/*    */   public static CriterionProgress fromPacket(PacketByteBuf buf) {
/* 44 */     CriterionProgress criterionProgress = new CriterionProgress();
/* 45 */     criterionProgress.obtainedTime = (Instant)buf.readNullable(PacketByteBuf::readInstant);
/* 46 */     return criterionProgress;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\CriterionProgress.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.test;
/*     */ 
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Trigger
/*     */ {
/*     */   private static final int UNTRIGGERED_TICK = -1;
/*     */   private int triggeredTick = -1;
/*     */   
/*     */   public Trigger(TimedTaskRunner timedTaskRunner) {}
/*     */   
/*     */   void trigger(int tick) {
/* 118 */     if (this.triggeredTick != -1) {
/* 119 */       throw new IllegalStateException("Condition already triggered at " + this.triggeredTick);
/*     */     }
/* 121 */     this.triggeredTick = tick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkTrigger() {
/* 126 */     int i = this.field_33153.test.getTick();
/* 127 */     if (this.triggeredTick != i) {
/* 128 */       if (this.triggeredTick == -1) {
/* 129 */         throw new GameTestException(Text.translatable("test.error.sequence.condition_not_triggered"), i);
/*     */       }
/* 131 */       throw new GameTestException(Text.translatable("test.error.sequence.condition_already_triggered", new Object[] { Integer.valueOf(this.triggeredTick) }), i);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TimedTaskRunner$Trigger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
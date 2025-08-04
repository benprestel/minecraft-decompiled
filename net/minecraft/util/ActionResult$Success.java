/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Success
/*    */   extends Record
/*    */   implements ActionResult
/*    */ {
/*    */   private final ActionResult.SwingSource swingSource;
/*    */   private final ActionResult.ItemContext itemContext;
/*    */   
/*    */   public Success(ActionResult.SwingSource swingSource, ActionResult.ItemContext itemContext) {
/*    */     this.swingSource = swingSource;
/*    */     this.itemContext = itemContext;
/*    */   }
/*    */   
/*    */   public boolean isAccepted() {
/* 66 */     return true;
/*    */   }
/*    */   
/*    */   public Success withNewHandStack(ItemStack newHandStack) {
/* 70 */     return new Success(this.swingSource, new ActionResult.ItemContext(true, newHandStack));
/*    */   }
/*    */   
/*    */   public Success noIncrementStat() {
/* 74 */     return new Success(this.swingSource, ActionResult.ItemContext.KEEP_HAND_STACK_NO_INCREMENT_STAT);
/*    */   }
/*    */   
/*    */   public boolean shouldIncrementStat() {
/* 78 */     return this.itemContext.incrementStat;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public ItemStack getNewHandStack() {
/* 86 */     return this.itemContext.newHandStack;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/ActionResult$Success;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ActionResult$Success;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ActionResult$Success;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ActionResult$Success;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ActionResult$Success;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/ActionResult$Success;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ActionResult.SwingSource swingSource() {
/*    */     return this.swingSource;
/*    */   }
/*    */   
/*    */   public ActionResult.ItemContext itemContext() {
/*    */     return this.itemContext;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ActionResult$Success.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
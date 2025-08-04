/*    */ package net.minecraft.item.tooltip;
/*    */ 
/*    */ public interface TooltipType {
/*    */   public static final class Default extends Record implements TooltipType {
/*    */     private final boolean advanced;
/*    */     private final boolean creative;
/*    */     
/*    */     public Default(boolean bl, boolean bl2) {
/*    */       this.advanced = bl;
/*    */       this.creative = bl2;
/*    */     }
/*    */     
/*    */     public boolean isAdvanced() {
/* 14 */       return this.advanced;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean isCreative() {
/* 19 */       return this.creative; }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/tooltip/TooltipType$Default;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/tooltip/TooltipType$Default; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/tooltip/TooltipType$Default;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/tooltip/TooltipType$Default; }
/*    */     public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/tooltip/TooltipType$Default;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/item/tooltip/TooltipType$Default;
/*    */       //   0	8	1	object	Ljava/lang/Object; }
/* 23 */     public Default withCreative() { return new Default(this.advanced, true); } public boolean advanced() { return this.advanced; } public boolean creative() { return this.creative; } } public static final Default BASIC = new Default(false, false), ADVANCED = new Default(true, false);
/*    */   
/*    */   boolean isAdvanced();
/*    */   
/*    */   boolean isCreative();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\tooltip\TooltipType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
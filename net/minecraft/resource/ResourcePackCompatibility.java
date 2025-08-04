/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ 
/*    */ public enum ResourcePackCompatibility
/*    */ {
/*    */   TOO_OLD("old"),
/*    */   TOO_NEW("new"),
/*    */   COMPATIBLE("compatible");
/*    */   private final Text notification;
/*    */   private final Text confirmMessage;
/*    */   
/*    */   ResourcePackCompatibility(String translationSuffix) {
/* 16 */     this.notification = (Text)Text.translatable("pack.incompatible." + translationSuffix).formatted(Formatting.GRAY);
/* 17 */     this.confirmMessage = (Text)Text.translatable("pack.incompatible.confirm." + translationSuffix);
/*    */   }
/*    */   
/*    */   public boolean isCompatible() {
/* 21 */     return (this == COMPATIBLE);
/*    */   }
/*    */   
/*    */   public static ResourcePackCompatibility from(Range<Integer> range, int current) {
/* 25 */     if (((Integer)range.maxInclusive()).intValue() < current) {
/* 26 */       return TOO_OLD;
/*    */     }
/* 28 */     return (current < ((Integer)range.minInclusive()).intValue()) ? TOO_NEW : COMPATIBLE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getNotification() {
/* 33 */     return this.notification;
/*    */   }
/*    */   
/*    */   public Text getConfirmMessage() {
/* 37 */     return this.confirmMessage;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackCompatibility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.scoreboard;
/*    */ 
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ScoreboardEntry extends Record {
/*    */   private final String owner;
/*    */   private final int value;
/*    */   
/* 11 */   public boolean hidden() { return this.owner.startsWith("#"); }
/*    */   @Nullable private final Text display; @Nullable private final NumberFormat numberFormatOverride; public ScoreboardEntry(String string, int i, @Nullable Text text, @Nullable NumberFormat numberFormat) { this.owner = string;
/*    */     this.value = i;
/*    */     this.display = text;
/* 15 */     this.numberFormatOverride = numberFormat; } public Text name() { return (Text)((this.display != null) ? this.display : Text.literal(owner())); }
/*    */ 
/*    */   
/*    */   public MutableText formatted(NumberFormat format) {
/* 19 */     return ((NumberFormat)Objects.<NumberFormat>requireNonNullElse(this.numberFormatOverride, format)).format(this.value);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/ScoreboardEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/ScoreboardEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/ScoreboardEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/scoreboard/ScoreboardEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String owner() {
/*    */     return this.owner;
/*    */   }
/*    */   
/*    */   public int value() {
/*    */     return this.value;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Text display() {
/*    */     return this.display;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public NumberFormat numberFormatOverride() {
/*    */     return this.numberFormatOverride;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
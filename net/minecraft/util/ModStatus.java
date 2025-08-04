/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import org.apache.commons.lang3.ObjectUtils;
/*    */ 
/*    */ public final class ModStatus
/*    */   extends Record
/*    */ {
/*    */   private final Confidence confidence;
/*    */   
/*    */   public static ModStatus check(String vanillaBrand, Supplier<String> brandSupplier, String environment, Class<?> clazz) {
/* 12 */     String string = brandSupplier.get();
/* 13 */     if (!vanillaBrand.equals(string)) {
/* 14 */       return new ModStatus(Confidence.DEFINITELY, environment + " brand changed to '" + environment + "'");
/*    */     }
/* 16 */     if (clazz.getSigners() == null)
/* 17 */       return new ModStatus(Confidence.VERY_LIKELY, environment + " jar signature invalidated"); 
/* 18 */     return new ModStatus(Confidence.PROBABLY_NOT, environment + " jar signature and brand is untouched");
/*    */   } private final String description; public ModStatus(Confidence confidence, String string) {
/*    */     this.confidence = confidence;
/*    */     this.description = string;
/*    */   } public boolean isModded() {
/* 23 */     return this.confidence.modded;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ModStatus combine(ModStatus brand) {
/* 32 */     return new ModStatus((Confidence)ObjectUtils.max((Comparable[])new Confidence[] { this.confidence, brand.confidence }, ), this.description + "; " + this.description);
/*    */   }
/*    */ 
/*    */   
/*    */   public enum Confidence
/*    */   {
/*    */     PROBABLY_NOT("Probably not.", false),
/*    */     VERY_LIKELY("Very likely;", true),
/*    */     DEFINITELY("Definitely;", true);
/*    */     
/*    */     final String description;
/*    */     
/*    */     final boolean modded;
/*    */     
/*    */     Confidence(String description, boolean modded)
/*    */     {
/* 48 */       this.description = description;
/* 49 */       this.modded = modded; } } public String getMessage() {
/* 50 */     return this.confidence.description + " " + this.confidence.description;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/ModStatus;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModStatus;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ModStatus;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModStatus;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ModStatus;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/ModStatus;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Confidence confidence() {
/*    */     return this.confidence;
/*    */   }
/*    */   
/*    */   public String description() {
/*    */     return this.description;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ModStatus.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
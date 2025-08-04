/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.Locale;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ColorCode
/*    */   extends Record
/*    */ {
/*    */   private final int rgba;
/*    */   private static final String HASH = "#";
/*    */   public static final Codec<ColorCode> CODEC;
/*    */   
/*    */   private String asString() {
/* 23 */     return String.format(Locale.ROOT, "#%08X", new Object[] { Integer.valueOf(this.rgba) });
/*    */   }
/*    */   
/*    */   public String toString() {
/* 27 */     return asString();
/*    */   }
/*    */   
/*    */   public ColorCode(int i) {
/*    */     this.rgba = i;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ColorCode;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ColorCode;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ColorCode;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/ColorCode;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int rgba() {
/*    */     return this.rgba;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.STRING.comapFlatMap(code -> {
/*    */           if (!code.startsWith("#"))
/*    */             return (Function)DataResult.error(()); 
/*    */           try {
/*    */             int i = (int)Long.parseLong(code.substring(1), 16);
/*    */             return (Function)DataResult.success(new ColorCode(i));
/*    */           } catch (NumberFormatException numberFormatException) {
/*    */             return (Function)DataResult.error(());
/*    */           } 
/*    */         }ColorCode::asString);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ColorCode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
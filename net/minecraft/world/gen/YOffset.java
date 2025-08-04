/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ 
/*    */ public interface YOffset
/*    */ {
/*    */   public static final Codec<YOffset> OFFSET_CODEC = Codec.xor(Fixed.CODEC, Codec.xor(AboveBottom.CODEC, BelowTop.CODEC)).xmap(YOffset::fromEither, YOffset::map);
/*    */   public static final YOffset BOTTOM = aboveBottom(0);
/*    */   public static final YOffset TOP = belowTop(0);
/*    */   
/*    */   static YOffset fixed(int offset) {
/* 15 */     return new Fixed(offset);
/*    */   }
/*    */   
/*    */   static YOffset aboveBottom(int offset) {
/* 19 */     return new AboveBottom(offset);
/*    */   }
/*    */   
/*    */   static YOffset belowTop(int offset) {
/* 23 */     return new BelowTop(offset);
/*    */   }
/*    */   
/*    */   static YOffset getBottom() {
/* 27 */     return BOTTOM;
/*    */   }
/*    */   
/*    */   static YOffset getTop() {
/* 31 */     return TOP;
/*    */   }
/*    */   
/*    */   private static YOffset fromEither(Either<Fixed, Either<AboveBottom, BelowTop>> either) {
/* 35 */     return (YOffset)either.map(Function.identity(), Either::unwrap);
/*    */   }
/*    */   
/*    */   private static Either<Fixed, Either<AboveBottom, BelowTop>> map(YOffset yOffset) {
/* 39 */     if (yOffset instanceof Fixed)
/* 40 */       return Either.left(yOffset); 
/* 41 */     return Either.right((yOffset instanceof AboveBottom) ? Either.left(yOffset) : Either.right(yOffset));
/*    */   }
/*    */   
/*    */   int getY(HeightContext paramHeightContext);
/*    */   
/*    */   public static final class AboveBottom extends Record implements YOffset {
/*    */     private final int offset;
/*    */     public static final Codec<AboveBottom> CODEC = Codec.intRange(DimensionType.MIN_HEIGHT, DimensionType.MAX_COLUMN_HEIGHT).fieldOf("above_bottom").xmap(AboveBottom::new, AboveBottom::offset).codec();
/*    */     
/*    */     public AboveBottom(int i) {
/*    */       this.offset = i;
/*    */     }
/*    */     
/* 54 */     public int getY(HeightContext context) { return context.getMinY() + this.offset; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/YOffset$AboveBottom;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/YOffset$AboveBottom; } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/YOffset$AboveBottom;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/YOffset$AboveBottom;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public String toString() {
/* 58 */       return "" + this.offset + " above bottom";
/*    */     }
/*    */     public int offset() {
/*    */       return this.offset;
/*    */     } }
/*    */   public static final class BelowTop extends Record implements YOffset { private final int offset; public static final Codec<BelowTop> CODEC = Codec.intRange(DimensionType.MIN_HEIGHT, DimensionType.MAX_COLUMN_HEIGHT).fieldOf("below_top").xmap(BelowTop::new, BelowTop::offset).codec();
/*    */     
/*    */     public BelowTop(int i) {
/*    */       this.offset = i;
/*    */     }
/*    */     
/*    */     public int getY(HeightContext context) {
/* 70 */       return context.getHeight() - 1 + context.getMinY() - this.offset;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/YOffset$BelowTop;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/YOffset$BelowTop;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/YOffset$BelowTop;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/YOffset$BelowTop;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public String toString()
/*    */     {
/* 90 */       return "" + this.offset + " below top"; } public int offset() { return this.offset; } } public static final class Fixed extends Record implements YOffset { public String toString() { return "" + this.y + " absolute"; }
/*    */ 
/*    */     
/*    */     private final int y;
/*    */     public static final Codec<Fixed> CODEC = Codec.intRange(DimensionType.MIN_HEIGHT, DimensionType.MAX_COLUMN_HEIGHT).fieldOf("absolute").xmap(Fixed::new, Fixed::y).codec();
/*    */     
/*    */     public Fixed(int i) {
/*    */       this.y = i;
/*    */     }
/*    */     
/*    */     public int getY(HeightContext context) {
/*    */       return this.y;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/YOffset$Fixed;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/gen/YOffset$Fixed;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/YOffset$Fixed;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/gen/YOffset$Fixed;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public int y() {
/*    */       return this.y;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\YOffset.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.test;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PositionedException extends GameTestException {
/*    */   private final BlockPos pos;
/*    */   private final BlockPos relativePos;
/*    */   
/*    */   public PositionedException(Text message, BlockPos pos, BlockPos relativePos, int tick) {
/* 12 */     super(message, tick);
/* 13 */     this.pos = pos;
/* 14 */     this.relativePos = relativePos;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text getText() {
/* 20 */     return (Text)Text.translatable("test.error.position", new Object[] { this.message, Integer.valueOf(this.pos.getX()), Integer.valueOf(this.pos.getY()), Integer.valueOf(this.pos.getZ()), Integer.valueOf(this.relativePos.getX()), Integer.valueOf(this.relativePos.getY()), Integer.valueOf(this.relativePos.getZ()), Integer.valueOf(this.tick) });
/*    */   }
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
/*    */   @Nullable
/*    */   public String getDebugMessage() {
/* 34 */     return getMessage();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public BlockPos getRelativePos() {
/* 39 */     return this.relativePos;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public BlockPos getPos() {
/* 44 */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\PositionedException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.DirectionTransformation;
/*    */ 
/*    */ public enum BlockMirror
/*    */   implements StringIdentifiable {
/*    */   NONE("none", DirectionTransformation.IDENTITY),
/*    */   LEFT_RIGHT("left_right", DirectionTransformation.INVERT_Z),
/*    */   FRONT_BACK("front_back", DirectionTransformation.INVERT_X);
/*    */   public static final Codec<BlockMirror> CODEC;
/*    */   @Deprecated
/*    */   public static final Codec<BlockMirror> ENUM_NAME_CODEC;
/*    */   private final String id;
/*    */   private final Text name;
/*    */   private final DirectionTransformation directionTransformation;
/*    */   
/*    */   BlockMirror(String id, DirectionTransformation directionTransformation) {
/* 22 */     this.id = id;
/* 23 */     this.name = (Text)Text.translatable("mirror." + id);
/* 24 */     this.directionTransformation = directionTransformation;
/*    */   }
/*    */   
/*    */   public int mirror(int rotation, int fullTurn) {
/* 28 */     int i = fullTurn / 2;
/* 29 */     int j = (rotation > i) ? (rotation - fullTurn) : rotation;
/* 30 */     switch (ordinal())
/*    */     
/*    */     { 
/*    */       case 2:
/* 34 */         return (fullTurn - j) % fullTurn;
/*    */       case 1:
/* 36 */         return (i - j + fullTurn) % fullTurn; }  return rotation;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockRotation getRotation(Direction direction) {
/* 41 */     Direction.Axis axis = direction.getAxis();
/* 42 */     return ((this == LEFT_RIGHT && axis == Direction.Axis.Z) || (this == FRONT_BACK && axis == Direction.Axis.X)) ? BlockRotation.CLOCKWISE_180 : BlockRotation.NONE;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Direction apply(Direction direction) {
/* 48 */     if (this == FRONT_BACK && direction.getAxis() == Direction.Axis.X) {
/* 49 */       return direction.getOpposite();
/*    */     }
/* 51 */     return (this == LEFT_RIGHT && direction.getAxis() == Direction.Axis.Z) ? direction.getOpposite() : direction;
/*    */   }
/*    */ 
/*    */   
/*    */   public DirectionTransformation getDirectionTransformation() {
/* 56 */     return this.directionTransformation;
/*    */   }
/*    */   
/*    */   public Text getName() {
/* 60 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 65 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = StringIdentifiable.createCodec(BlockMirror::values);
/*    */     ENUM_NAME_CODEC = Codecs.enumByName(BlockMirror::valueOf);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\BlockMirror.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
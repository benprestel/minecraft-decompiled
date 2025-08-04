/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ public enum BlockRotation
/*     */   implements StringIdentifiable
/*     */ {
/*     */   NONE(0, "none", DirectionTransformation.IDENTITY),
/*     */   CLOCKWISE_90(1, "clockwise_90", DirectionTransformation.ROT_90_Y_NEG),
/*     */   CLOCKWISE_180(2, "180", DirectionTransformation.ROT_180_FACE_XZ),
/*     */   COUNTERCLOCKWISE_90(3, "counterclockwise_90", DirectionTransformation.ROT_90_Y_POS);
/*     */   public static final IntFunction<BlockRotation> INDEX_MAPPER;
/*     */   public static final Codec<BlockRotation> CODEC;
/*     */   public static final PacketCodec<ByteBuf, BlockRotation> PACKET_CODEC;
/*     */   @Deprecated
/*     */   public static final Codec<BlockRotation> ENUM_NAME_CODEC;
/*     */   private final int index;
/*     */   private final String id;
/*     */   private final DirectionTransformation directionTransformation;
/*     */   
/*     */   BlockRotation(int index, String id, DirectionTransformation directionTransformation) {
/*  33 */     this.index = index;
/*  34 */     this.id = id;
/*  35 */     this.directionTransformation = directionTransformation;
/*     */   }
/*     */   
/*     */   public BlockRotation rotate(BlockRotation rotation) {
/*  39 */     switch (rotation.ordinal())
/*     */     
/*     */     { 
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
/*     */       case 2:
/*  55 */         switch (ordinal()) { default: throw new MatchException(null, null);
/*     */           
/*     */           case 0:
/*     */           
/*     */           
/*     */           case 1:
/*     */           
/*     */           
/*     */           case 2:
/*     */           
/*     */           case 3:
/*     */             break; }
/*     */       
/*     */       case 3:
/*  69 */         switch (ordinal()) { default: throw new MatchException(null, null);
/*     */           case 0: 
/*     */           case 1: 
/*     */           case 2: 
/*     */           case 3: break; } 
/*     */       case 1: switch (ordinal()) { default: throw new MatchException(null, null);
/*     */           case 0:
/*     */           
/*     */           case 1:
/*     */           
/*     */           case 2:
/*     */           
/*     */           case 3:
/*  82 */             break; }  }  return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public DirectionTransformation getDirectionTransformation() {
/*  87 */     return this.directionTransformation;
/*     */   }
/*     */   
/*     */   public Direction rotate(Direction direction) {
/*  91 */     if (direction.getAxis() == Direction.Axis.Y) {
/*  92 */       return direction;
/*     */     }
/*  94 */     switch (ordinal()) { case 2: case 3: case 1:  }  return 
/*     */ 
/*     */ 
/*     */       
/*  98 */       direction;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int rotate(int rotation, int fullTurn) {
/* 104 */     switch (ordinal()) { case 2: case 3: case 1:  }  return 
/*     */ 
/*     */ 
/*     */       
/* 108 */       rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockRotation random(Random random) {
/* 113 */     return Util.<BlockRotation>getRandom(values(), random);
/*     */   }
/*     */   
/*     */   public static List<BlockRotation> randomRotationOrder(Random random) {
/* 117 */     return Util.copyShuffled(values(), random);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 122 */     return this.id;
/*     */   }
/*     */   
/*     */   private int getIndex() {
/* 126 */     return this.index;
/*     */   }
/*     */   
/*     */   static {
/*     */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(BlockRotation::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*     */     CODEC = StringIdentifiable.createCodec(BlockRotation::values);
/*     */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, BlockRotation::getIndex);
/*     */     ENUM_NAME_CODEC = Codecs.enumByName(BlockRotation::valueOf);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\BlockRotation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
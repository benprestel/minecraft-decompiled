/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Axis
/*     */   implements StringIdentifiable, Predicate<Direction>
/*     */ {
/*     */   X("x")
/*     */   {
/*     */     public int choose(int x, int y, int z) {
/* 431 */       return x;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean choose(boolean x, boolean y, boolean z) {
/* 436 */       return x;
/*     */     }
/*     */ 
/*     */     
/*     */     public double choose(double x, double y, double z) {
/* 441 */       return x;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getPositiveDirection() {
/* 446 */       return Direction.EAST;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getNegativeDirection() {
/* 451 */       return Direction.WEST;
/*     */     }
/*     */   },
/*     */   Y("y")
/*     */   {
/*     */     public int choose(int x, int y, int z) {
/* 457 */       return y;
/*     */     }
/*     */ 
/*     */     
/*     */     public double choose(double x, double y, double z) {
/* 462 */       return y;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean choose(boolean x, boolean y, boolean z) {
/* 467 */       return y;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getPositiveDirection() {
/* 472 */       return Direction.UP;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getNegativeDirection() {
/* 477 */       return Direction.DOWN;
/*     */     }
/*     */   },
/*     */   Z("z")
/*     */   {
/*     */     public int choose(int x, int y, int z) {
/* 483 */       return z;
/*     */     }
/*     */ 
/*     */     
/*     */     public double choose(double x, double y, double z) {
/* 488 */       return z;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean choose(boolean x, boolean y, boolean z) {
/* 493 */       return z;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getPositiveDirection() {
/* 498 */       return Direction.SOUTH;
/*     */     }
/*     */ 
/*     */     
/*     */     public Direction getNegativeDirection() {
/* 503 */       return Direction.NORTH;
/*     */     }
/*     */   };
/*     */   
/*     */   public static final Axis[] VALUES;
/*     */   public static final StringIdentifiable.EnumCodec<Axis> CODEC;
/*     */   private final String id;
/*     */   
/*     */   Axis(String id) {
/* 512 */     this.id = id;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Axis fromId(String id) {
/* 517 */     return (Axis)CODEC.byId(id);
/*     */   }
/*     */   
/*     */   public String getId() {
/* 521 */     return this.id;
/*     */   }
/*     */   
/*     */   public boolean isVertical() {
/* 525 */     return (this == Y);
/*     */   }
/*     */   
/*     */   public boolean isHorizontal() {
/* 529 */     return (this == X || this == Z);
/*     */   }
/*     */   
/*     */   public abstract Direction getPositiveDirection();
/*     */   
/*     */   public abstract Direction getNegativeDirection();
/*     */   
/*     */   public Direction[] getDirections() {
/* 537 */     return new Direction[] { getPositiveDirection(), getNegativeDirection() };
/*     */   }
/*     */   
/*     */   public String toString() {
/* 541 */     return this.id;
/*     */   }
/*     */   
/*     */   public static Axis pickRandomAxis(Random random) {
/* 545 */     return (Axis)Util.getRandom((Object[])VALUES, random);
/*     */   }
/*     */   
/*     */   public boolean test(@Nullable Direction direction) {
/* 549 */     return (direction != null && direction.getAxis() == this);
/*     */   }
/*     */   
/*     */   public Direction.Type getType() {
/* 553 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 2: case 1: break; }  return 
/*     */       
/* 555 */       Direction.Type.VERTICAL;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String asString() {
/* 561 */     return this.id;
/*     */   }
/*     */   
/*     */   public abstract int choose(int paramInt1, int paramInt2, int paramInt3);
/*     */   
/*     */   public abstract double choose(double paramDouble1, double paramDouble2, double paramDouble3);
/*     */   
/*     */   public abstract boolean choose(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3);
/*     */   
/*     */   static {
/*     */     VALUES = values();
/*     */     CODEC = StringIdentifiable.createCodec(Axis::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Direction$Axis.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
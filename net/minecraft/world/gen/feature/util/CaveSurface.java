/*     */ package net.minecraft.world.gen.feature.util;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ 
/*     */ public abstract class CaveSurface {
/*     */   public static Bounded method_35326(int i, int j) {
/*  13 */     return new Bounded(i - 1, j + 1);
/*     */   }
/*     */   
/*     */   public static Bounded createBounded(int floor, int ceiling) {
/*  17 */     return new Bounded(floor, ceiling);
/*     */   }
/*     */   
/*     */   public static CaveSurface createHalfWithCeiling(int ceiling) {
/*  21 */     return new Half(ceiling, false);
/*     */   }
/*     */   
/*     */   public static CaveSurface method_35327(int i) {
/*  25 */     return new Half(i + 1, false);
/*     */   }
/*     */   
/*     */   public static CaveSurface createHalfWithFloor(int floor) {
/*  29 */     return new Half(floor, true);
/*     */   }
/*     */   
/*     */   public static CaveSurface method_35329(int i) {
/*  33 */     return new Half(i - 1, true);
/*     */   }
/*     */   
/*     */   public static CaveSurface createEmpty() {
/*  37 */     return Empty.INSTANCE;
/*     */   }
/*     */   
/*     */   public static CaveSurface create(OptionalInt ceilingHeight, OptionalInt floorHeight) {
/*  41 */     if (ceilingHeight.isPresent() && floorHeight.isPresent())
/*  42 */       return createBounded(ceilingHeight.getAsInt(), floorHeight.getAsInt()); 
/*  43 */     if (ceilingHeight.isPresent()) {
/*  44 */       return createHalfWithFloor(ceilingHeight.getAsInt());
/*     */     }
/*  46 */     return floorHeight.isPresent() ? createHalfWithCeiling(floorHeight.getAsInt()) : createEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract OptionalInt getCeilingHeight();
/*     */   
/*     */   public abstract OptionalInt getFloorHeight();
/*     */   
/*     */   public abstract OptionalInt getOptionalHeight();
/*     */   
/*     */   public CaveSurface withFloor(OptionalInt floor) {
/*  57 */     return create(floor, getCeilingHeight());
/*     */   }
/*     */   
/*     */   public CaveSurface withCeiling(OptionalInt ceiling) {
/*  61 */     return create(getFloorHeight(), ceiling);
/*     */   }
/*     */   
/*     */   public static Optional<CaveSurface> create(TestableWorld world, BlockPos pos, int height, Predicate<BlockState> canGenerate, Predicate<BlockState> canReplace) {
/*  65 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*  66 */     if (!world.testBlockState(pos, canGenerate)) {
/*  67 */       return Optional.empty();
/*     */     }
/*  69 */     int i = pos.getY();
/*  70 */     OptionalInt optionalInt = getCaveSurface(world, height, canGenerate, canReplace, mutable, i, Direction.UP);
/*  71 */     OptionalInt optionalInt2 = getCaveSurface(world, height, canGenerate, canReplace, mutable, i, Direction.DOWN);
/*  72 */     return Optional.of(create(optionalInt2, optionalInt));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static OptionalInt getCaveSurface(TestableWorld world, int height, Predicate<BlockState> canGenerate, Predicate<BlockState> canReplace, BlockPos.Mutable mutablePos, int y, Direction direction) {
/*  79 */     mutablePos.setY(y);
/*     */     
/*  81 */     for (int i = 1; i < height && world.testBlockState((BlockPos)mutablePos, canGenerate); i++) {
/*  82 */       mutablePos.move(direction);
/*     */     }
/*     */     
/*  85 */     return world.testBlockState((BlockPos)mutablePos, canReplace) ? OptionalInt.of(mutablePos.getY()) : OptionalInt.empty();
/*     */   }
/*     */   
/*     */   public static final class Bounded extends CaveSurface {
/*     */     private final int floor;
/*     */     private final int ceiling;
/*     */     
/*     */     protected Bounded(int floor, int ceiling) {
/*  93 */       this.floor = floor;
/*  94 */       this.ceiling = ceiling;
/*  95 */       if (getHeight() < 0) {
/*  96 */         throw new IllegalArgumentException("Column of negative height: " + String.valueOf(this));
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getCeilingHeight() {
/* 102 */       return OptionalInt.of(this.ceiling);
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getFloorHeight() {
/* 107 */       return OptionalInt.of(this.floor);
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getOptionalHeight() {
/* 112 */       return OptionalInt.of(getHeight());
/*     */     }
/*     */     
/*     */     public int getCeiling() {
/* 116 */       return this.ceiling;
/*     */     }
/*     */     
/*     */     public int getFloor() {
/* 120 */       return this.floor;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 124 */       return this.ceiling - this.floor - 1;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 128 */       return "C(" + this.ceiling + "-" + this.floor + ")";
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class Empty
/*     */     extends CaveSurface
/*     */   {
/*     */     static final Empty INSTANCE = new Empty();
/*     */ 
/*     */     
/*     */     public OptionalInt getCeilingHeight() {
/* 140 */       return OptionalInt.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getFloorHeight() {
/* 145 */       return OptionalInt.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getOptionalHeight() {
/* 150 */       return OptionalInt.empty();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 154 */       return "C(-)";
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Half extends CaveSurface {
/*     */     private final int height;
/*     */     private final boolean floor;
/*     */     
/*     */     public Half(int height, boolean floor) {
/* 163 */       this.height = height;
/* 164 */       this.floor = floor;
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getCeilingHeight() {
/* 169 */       return this.floor ? OptionalInt.empty() : OptionalInt.of(this.height);
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getFloorHeight() {
/* 174 */       return this.floor ? OptionalInt.of(this.height) : OptionalInt.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalInt getOptionalHeight() {
/* 179 */       return OptionalInt.empty();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 183 */       return this.floor ? ("C(" + this.height + "-)") : ("C(-" + this.height + ")");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\CaveSurface.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
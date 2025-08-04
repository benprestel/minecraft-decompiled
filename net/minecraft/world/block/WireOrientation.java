/*     */ package net.minecraft.world.block;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.EnumMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WireOrientation
/*     */ {
/*     */   public static final PacketCodec<ByteBuf, WireOrientation> PACKET_CODEC = PacketCodecs.indexed(WireOrientation::fromOrdinal, WireOrientation::ordinal);
/*     */   private static final WireOrientation[] VALUES;
/*     */   private final Direction up;
/*     */   private final Direction front;
/*     */   private final Direction right;
/*     */   private final SideBias sideBias;
/*     */   private final int ordinal;
/*     */   private final List<Direction> directionsByPriority;
/*     */   private final List<Direction> horizontalDirections;
/*     */   private final List<Direction> verticalDirections;
/*     */   private final Map<Direction, WireOrientation> siblingsByFront;
/*     */   private final Map<Direction, WireOrientation> siblingsByUp;
/*     */   private final Map<SideBias, WireOrientation> siblingsBySideBias;
/*     */   
/*     */   private WireOrientation(Direction up, Direction front, SideBias sideBias) {
/*  36 */     this.siblingsByFront = new EnumMap<>(Direction.class); this.siblingsByUp = new EnumMap<>(Direction.class); this.siblingsBySideBias = new EnumMap<>(SideBias.class); this.up = up;
/*  37 */     this.front = front;
/*  38 */     this.sideBias = sideBias;
/*  39 */     this.ordinal = ordinalFromComponents(up, front, sideBias);
/*  40 */     Vec3i vec3i = front.getVector().crossProduct(up.getVector());
/*  41 */     Direction direction = Direction.fromVector(vec3i, null);
/*  42 */     Objects.requireNonNull(direction);
/*  43 */     if (this.sideBias == SideBias.RIGHT) {
/*  44 */       this.right = direction;
/*     */     } else {
/*  46 */       this.right = direction.getOpposite();
/*     */     } 
/*     */     
/*  49 */     this.directionsByPriority = List.of(this.front.getOpposite(), this.front, this.right, this.right.getOpposite(), this.up.getOpposite(), this.up);
/*  50 */     this.horizontalDirections = this.directionsByPriority.stream().filter(direction -> (direction.getAxis() != this.up.getAxis())).toList();
/*  51 */     this.verticalDirections = this.directionsByPriority.stream().filter(direction -> (direction.getAxis() == this.up.getAxis())).toList();
/*     */   }
/*     */   
/*     */   public static WireOrientation of(Direction up, Direction front, SideBias sideBias) {
/*  55 */     return VALUES[ordinalFromComponents(up, front, sideBias)];
/*     */   }
/*     */   
/*     */   public WireOrientation withUp(Direction direction) {
/*  59 */     return this.siblingsByUp.get(direction);
/*     */   }
/*     */   
/*     */   public WireOrientation withFront(Direction direction) {
/*  63 */     return this.siblingsByFront.get(direction);
/*     */   }
/*     */   
/*     */   public WireOrientation withFrontIfNotUp(Direction direction) {
/*  67 */     return (direction.getAxis() == this.up.getAxis()) ? this : this.siblingsByFront.get(direction);
/*     */   }
/*     */   
/*     */   public WireOrientation withFrontAndSideBias(Direction direction) {
/*  71 */     WireOrientation wireOrientation = withFront(direction);
/*  72 */     return (this.front == wireOrientation.right) ? wireOrientation.withOppositeSideBias() : wireOrientation;
/*     */   }
/*     */   
/*     */   public WireOrientation withSideBias(SideBias sideBias) {
/*  76 */     return this.siblingsBySideBias.get(sideBias);
/*     */   }
/*     */   
/*     */   public WireOrientation withOppositeSideBias() {
/*  80 */     return withSideBias(this.sideBias.opposite());
/*     */   }
/*     */   
/*     */   public Direction getFront() {
/*  84 */     return this.front;
/*     */   }
/*     */   
/*     */   public Direction getUp() {
/*  88 */     return this.up;
/*     */   }
/*     */   
/*     */   public Direction getRight() {
/*  92 */     return this.right;
/*     */   }
/*     */   
/*     */   public SideBias getSideBias() {
/*  96 */     return this.sideBias;
/*     */   }
/*     */   
/*     */   public List<Direction> getDirectionsByPriority() {
/* 100 */     return this.directionsByPriority;
/*     */   }
/*     */   
/*     */   public List<Direction> getHorizontalDirections() {
/* 104 */     return this.horizontalDirections;
/*     */   }
/*     */   
/*     */   public List<Direction> getVerticalDirections() {
/* 108 */     return this.verticalDirections;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 112 */     return "[up=" + String.valueOf(this.up) + ",front=" + String.valueOf(this.front) + ",sideBias=" + String.valueOf(this.sideBias) + "]";
/*     */   }
/*     */   
/*     */   public int ordinal() {
/* 116 */     return this.ordinal;
/*     */   }
/*     */   
/*     */   public static WireOrientation fromOrdinal(int ordinal) {
/* 120 */     return VALUES[ordinal];
/*     */   }
/*     */   
/*     */   public static WireOrientation random(Random random) {
/* 124 */     return (WireOrientation)Util.getRandom((Object[])VALUES, random);
/*     */   }
/*     */   
/*     */   private static WireOrientation initializeValuesArray(WireOrientation prime, WireOrientation[] valuesOut) {
/* 128 */     if (valuesOut[prime.ordinal()] != null) {
/* 129 */       return valuesOut[prime.ordinal()];
/*     */     }
/* 131 */     valuesOut[prime.ordinal()] = prime;
/*     */     
/* 133 */     for (SideBias sideBias : SideBias.values()) {
/* 134 */       prime.siblingsBySideBias.put(sideBias, initializeValuesArray(new WireOrientation(prime.up, prime.front, sideBias), valuesOut));
/*     */     }
/*     */     
/* 137 */     for (Direction direction : Direction.values()) {
/* 138 */       Direction direction2 = prime.up;
/* 139 */       if (direction == prime.up) {
/* 140 */         direction2 = prime.front.getOpposite();
/*     */       }
/*     */       
/* 143 */       if (direction == prime.up.getOpposite()) {
/* 144 */         direction2 = prime.front;
/*     */       }
/*     */       
/* 147 */       prime.siblingsByFront.put(direction, initializeValuesArray(new WireOrientation(direction2, direction, prime.sideBias), valuesOut));
/*     */     } 
/*     */     
/* 150 */     for (Direction direction : Direction.values()) {
/* 151 */       Direction direction2 = prime.front;
/* 152 */       if (direction == prime.front) {
/* 153 */         direction2 = prime.up.getOpposite();
/*     */       }
/*     */       
/* 156 */       if (direction == prime.front.getOpposite()) {
/* 157 */         direction2 = prime.up;
/*     */       }
/*     */       
/* 160 */       prime.siblingsByUp.put(direction, initializeValuesArray(new WireOrientation(direction, direction2, prime.sideBias), valuesOut));
/*     */     } 
/*     */     
/* 163 */     return prime;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   protected static int ordinalFromComponents(Direction up, Direction front, SideBias sideBias) {
/*     */     int i;
/* 169 */     if (up.getAxis() == front.getAxis()) {
/* 170 */       throw new IllegalStateException("Up-vector and front-vector can not be on the same axis");
/*     */     }
/*     */     
/* 173 */     if (up.getAxis() == Direction.Axis.Y) {
/* 174 */       i = (front.getAxis() == Direction.Axis.X) ? 1 : 0;
/*     */     } else {
/* 176 */       i = (front.getAxis() == Direction.Axis.Y) ? 1 : 0;
/*     */     } 
/*     */     
/* 179 */     int j = i << 1 | front.getDirection().ordinal();
/* 180 */     return ((up.ordinal() << 2) + j << 1) + sideBias.ordinal();
/*     */   } static {
/*     */     VALUES = (WireOrientation[])Util.make(() -> {
/*     */           WireOrientation[] wireOrientations = new WireOrientation[48];
/*     */           initializeValuesArray(new WireOrientation(Direction.UP, Direction.NORTH, SideBias.LEFT), wireOrientations);
/*     */           return (Supplier)wireOrientations;
/*     */         });
/*     */   }
/*     */   public enum SideBias { LEFT("left"),
/*     */     RIGHT("right");
/*     */     SideBias(String name) {
/* 191 */       this.name = name;
/*     */     }
/*     */     private final String name;
/*     */     public SideBias opposite() {
/* 195 */       return (this == LEFT) ? RIGHT : LEFT;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 199 */       return this.name;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\WireOrientation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
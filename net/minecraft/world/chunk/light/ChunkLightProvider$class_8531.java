/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import net.minecraft.util.math.Direction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class class_8531
/*     */ {
/*     */   private static final int DIRECTION_BIT_OFFSET = 4;
/*     */   private static final int field_44738 = 6;
/*     */   private static final long field_44739 = 15L;
/*     */   private static final long DIRECTION_BIT_MASK = 1008L;
/*     */   private static final long field_44741 = 1024L;
/*     */   private static final long field_44742 = 2048L;
/*     */   
/*     */   public static long packWithOneDirectionCleared(int lightLevel, Direction direction) {
/* 246 */     long l = clearDirectionBit(1008L, direction);
/* 247 */     return withLightLevel(l, lightLevel);
/*     */   }
/*     */   
/*     */   public static long packWithAllDirectionsSet(int lightLevel) {
/* 251 */     return withLightLevel(1008L, lightLevel);
/*     */   }
/*     */   
/*     */   public static long method_51573(int lightLevel, boolean trivial) {
/* 255 */     long l = 1008L;
/* 256 */     l |= 0x800L;
/* 257 */     if (trivial) {
/* 258 */       l |= 0x400L;
/*     */     }
/*     */     
/* 261 */     return withLightLevel(l, lightLevel);
/*     */   }
/*     */   
/*     */   public static long packWithOneDirectionCleared(int lightLevel, boolean trivial, Direction direction) {
/* 265 */     long l = clearDirectionBit(1008L, direction);
/* 266 */     if (trivial) {
/* 267 */       l |= 0x400L;
/*     */     }
/*     */     
/* 270 */     return withLightLevel(l, lightLevel);
/*     */   }
/*     */   
/*     */   public static long method_51579(int lightLevel, boolean trivial, Direction direction) {
/* 274 */     long l = 0L;
/* 275 */     if (trivial) {
/* 276 */       l |= 0x400L;
/*     */     }
/*     */     
/* 279 */     l = setDirectionBit(l, direction);
/* 280 */     return withLightLevel(l, lightLevel);
/*     */   }
/*     */   
/*     */   public static long method_51578(boolean down, boolean north, boolean south, boolean west, boolean east) {
/* 284 */     long l = withLightLevel(0L, 15);
/* 285 */     if (down) {
/* 286 */       l = setDirectionBit(l, Direction.DOWN);
/*     */     }
/*     */     
/* 289 */     if (north) {
/* 290 */       l = setDirectionBit(l, Direction.NORTH);
/*     */     }
/*     */     
/* 293 */     if (south) {
/* 294 */       l = setDirectionBit(l, Direction.SOUTH);
/*     */     }
/*     */     
/* 297 */     if (west) {
/* 298 */       l = setDirectionBit(l, Direction.WEST);
/*     */     }
/*     */     
/* 301 */     if (east) {
/* 302 */       l = setDirectionBit(l, Direction.EAST);
/*     */     }
/*     */     
/* 305 */     return l;
/*     */   }
/*     */   
/*     */   public static int getLightLevel(long packed) {
/* 309 */     return (int)(packed & 0xFL);
/*     */   }
/*     */   
/*     */   public static boolean isTrivial(long packed) {
/* 313 */     return ((packed & 0x400L) != 0L);
/*     */   }
/*     */   
/*     */   public static boolean method_51582(long packed) {
/* 317 */     return ((packed & 0x800L) != 0L);
/*     */   }
/*     */   
/*     */   public static boolean isDirectionBitSet(long packed, Direction direction) {
/* 321 */     return ((packed & 1L << direction.ordinal() + 4) != 0L);
/*     */   }
/*     */   
/*     */   private static long withLightLevel(long packed, int lightLevel) {
/* 325 */     return packed & 0xFFFFFFFFFFFFFFF0L | lightLevel & 0xFL;
/*     */   }
/*     */   
/*     */   private static long setDirectionBit(long packed, Direction direction) {
/* 329 */     return packed | 1L << direction.ordinal() + 4;
/*     */   }
/*     */   
/*     */   private static long clearDirectionBit(long packed, Direction direction) {
/* 333 */     return packed & (1L << direction.ordinal() + 4 ^ 0xFFFFFFFFFFFFFFFFL);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkLightProvider$class_8531.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
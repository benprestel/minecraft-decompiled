/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Spike
/*     */ {
/*     */   public static final Codec<Spike> CODEC;
/*     */   private final int centerX;
/*     */   private final int centerZ;
/*     */   private final int radius;
/*     */   private final int height;
/*     */   private final boolean guarded;
/*     */   private final Box boundingBox;
/*     */   
/*     */   static {
/* 124 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("centerX").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("centerZ").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("radius").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("height").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.BOOL.fieldOf("guarded").orElse(Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, Spike::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Spike(int centerX, int centerZ, int radius, int height, boolean guarded) {
/* 141 */     this.centerX = centerX;
/* 142 */     this.centerZ = centerZ;
/* 143 */     this.radius = radius;
/* 144 */     this.height = height;
/* 145 */     this.guarded = guarded;
/* 146 */     this.boundingBox = new Box((centerX - radius), DimensionType.MIN_HEIGHT, (centerZ - radius), (centerX + radius), DimensionType.MAX_COLUMN_HEIGHT, (centerZ + radius));
/*     */   }
/*     */   
/*     */   public boolean isInChunk(BlockPos pos) {
/* 150 */     return (ChunkSectionPos.getSectionCoord(pos.getX()) == ChunkSectionPos.getSectionCoord(this.centerX) && 
/* 151 */       ChunkSectionPos.getSectionCoord(pos.getZ()) == ChunkSectionPos.getSectionCoord(this.centerZ));
/*     */   }
/*     */   
/*     */   public int getCenterX() {
/* 155 */     return this.centerX;
/*     */   }
/*     */   
/*     */   public int getCenterZ() {
/* 159 */     return this.centerZ;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/* 163 */     return this.radius;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 167 */     return this.height;
/*     */   }
/*     */   
/*     */   public boolean isGuarded() {
/* 171 */     return this.guarded;
/*     */   }
/*     */   
/*     */   public Box getBoundingBox() {
/* 175 */     return this.boundingBox;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndSpikeFeature$Spike.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
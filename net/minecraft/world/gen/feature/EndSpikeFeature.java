/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.google.common.cache.CacheLoader;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FireBlock;
/*     */ import net.minecraft.block.PaneBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ModifiableWorld;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class EndSpikeFeature extends Feature<EndSpikeFeatureConfig> {
/*     */   public static final int COUNT = 10;
/*     */   
/*     */   public EndSpikeFeature(Codec<EndSpikeFeatureConfig> codec) {
/*  39 */     super(codec);
/*     */   }
/*     */   private static final int DISTANCE_FROM_ORIGIN = 42; private static final LoadingCache<Long, List<Spike>> CACHE = CacheBuilder.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build(new SpikeCache());
/*     */   public static List<Spike> getSpikes(StructureWorldAccess world) {
/*  43 */     Random random = Random.create(world.getSeed());
/*  44 */     long l = random.nextLong() & 0xFFFFL;
/*  45 */     return (List<Spike>)CACHE.getUnchecked(Long.valueOf(l));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<EndSpikeFeatureConfig> context) {
/*  50 */     EndSpikeFeatureConfig endSpikeFeatureConfig = (EndSpikeFeatureConfig)context.getConfig();
/*  51 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  52 */     Random random = context.getRandom();
/*  53 */     BlockPos blockPos = context.getOrigin();
/*  54 */     List<Spike> list = endSpikeFeatureConfig.getSpikes();
/*  55 */     if (list.isEmpty()) {
/*  56 */       list = getSpikes(structureWorldAccess);
/*     */     }
/*     */     
/*  59 */     for (Spike spike : list) {
/*  60 */       if (spike.isInChunk(blockPos)) {
/*  61 */         generateSpike((ServerWorldAccess)structureWorldAccess, random, endSpikeFeatureConfig, spike);
/*     */       }
/*     */     } 
/*     */     
/*  65 */     return true;
/*     */   }
/*     */   
/*     */   private void generateSpike(ServerWorldAccess world, Random random, EndSpikeFeatureConfig config, Spike spike) {
/*  69 */     int i = spike.getRadius();
/*     */     
/*  71 */     for (BlockPos blockPos : BlockPos.iterate(new BlockPos(spike.getCenterX() - i, world.getBottomY(), spike.getCenterZ() - i), new BlockPos(spike.getCenterX() + i, spike.getHeight() + 10, spike.getCenterZ() + i))) {
/*     */ 
/*     */ 
/*     */       
/*  75 */       if (blockPos.getSquaredDistance(spike.getCenterX(), blockPos.getY(), spike.getCenterZ()) <= (i * i + 1) && blockPos.getY() < spike.getHeight()) {
/*  76 */         setBlockState((ModifiableWorld)world, blockPos, Blocks.OBSIDIAN.getDefaultState()); continue;
/*  77 */       }  if (blockPos.getY() > 65) {
/*  78 */         setBlockState((ModifiableWorld)world, blockPos, Blocks.AIR.getDefaultState());
/*     */       }
/*     */     } 
/*     */     
/*  82 */     if (spike.isGuarded()) {
/*  83 */       int j = -2;
/*  84 */       int k = 2;
/*  85 */       int l = 3;
/*  86 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */       
/*  88 */       for (int m = -2; m <= 2; m++) {
/*  89 */         for (int n = -2; n <= 2; n++) {
/*  90 */           for (int o = 0; o <= 3; o++) {
/*  91 */             boolean bl = (MathHelper.abs(m) == 2);
/*  92 */             boolean bl2 = (MathHelper.abs(n) == 2);
/*  93 */             boolean bl3 = (o == 3);
/*  94 */             if (bl || bl2 || bl3) {
/*  95 */               boolean bl4 = (m == -2 || m == 2 || bl3);
/*  96 */               boolean bl5 = (n == -2 || n == 2 || bl3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 102 */               BlockState blockState = (BlockState)((BlockState)((BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf((bl4 && n != -2)))).with((Property)PaneBlock.SOUTH, Boolean.valueOf((bl4 && n != 2)))).with((Property)PaneBlock.WEST, Boolean.valueOf((bl5 && m != -2)))).with((Property)PaneBlock.EAST, Boolean.valueOf((bl5 && m != 2)));
/* 103 */               setBlockState((ModifiableWorld)world, (BlockPos)mutable.set(spike.getCenterX() + m, spike.getHeight() + o, spike.getCenterZ() + n), blockState);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     EndCrystalEntity endCrystalEntity = (EndCrystalEntity)EntityType.END_CRYSTAL.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 111 */     if (endCrystalEntity != null) {
/* 112 */       endCrystalEntity.setBeamTarget(config.getPos());
/* 113 */       endCrystalEntity.setInvulnerable(config.isCrystalInvulnerable());
/* 114 */       endCrystalEntity.refreshPositionAndAngles(spike.getCenterX() + 0.5D, (spike.getHeight() + 1), spike.getCenterZ() + 0.5D, random.nextFloat() * 360.0F, 0.0F);
/* 115 */       world.spawnEntity((Entity)endCrystalEntity);
/* 116 */       BlockPos blockPos = endCrystalEntity.getBlockPos();
/* 117 */       setBlockState((ModifiableWorld)world, blockPos.down(), Blocks.BEDROCK.getDefaultState());
/* 118 */       setBlockState((ModifiableWorld)world, blockPos, FireBlock.getState((BlockView)world, blockPos));
/*     */     } 
/*     */   }
/*     */   public static class Spike { public static final Codec<Spike> CODEC; private final int centerX; private final int centerZ;
/*     */     
/*     */     static {
/* 124 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("centerX").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("centerZ").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("radius").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.INT.fieldOf("height").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.BOOL.fieldOf("guarded").orElse(Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, Spike::new));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private final int radius;
/*     */ 
/*     */     
/*     */     private final int height;
/*     */ 
/*     */     
/*     */     private final boolean guarded;
/*     */     
/*     */     private final Box boundingBox;
/*     */ 
/*     */     
/*     */     public Spike(int centerX, int centerZ, int radius, int height, boolean guarded) {
/* 141 */       this.centerX = centerX;
/* 142 */       this.centerZ = centerZ;
/* 143 */       this.radius = radius;
/* 144 */       this.height = height;
/* 145 */       this.guarded = guarded;
/* 146 */       this.boundingBox = new Box((centerX - radius), DimensionType.MIN_HEIGHT, (centerZ - radius), (centerX + radius), DimensionType.MAX_COLUMN_HEIGHT, (centerZ + radius));
/*     */     }
/*     */     
/*     */     public boolean isInChunk(BlockPos pos) {
/* 150 */       return (ChunkSectionPos.getSectionCoord(pos.getX()) == ChunkSectionPos.getSectionCoord(this.centerX) && 
/* 151 */         ChunkSectionPos.getSectionCoord(pos.getZ()) == ChunkSectionPos.getSectionCoord(this.centerZ));
/*     */     }
/*     */     
/*     */     public int getCenterX() {
/* 155 */       return this.centerX;
/*     */     }
/*     */     
/*     */     public int getCenterZ() {
/* 159 */       return this.centerZ;
/*     */     }
/*     */     
/*     */     public int getRadius() {
/* 163 */       return this.radius;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 167 */       return this.height;
/*     */     }
/*     */     
/*     */     public boolean isGuarded() {
/* 171 */       return this.guarded;
/*     */     }
/*     */     
/*     */     public Box getBoundingBox() {
/* 175 */       return this.boundingBox;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class SpikeCache extends CacheLoader<Long, List<Spike>> {
/*     */     public List<EndSpikeFeature.Spike> load(Long long_) {
/* 181 */       IntArrayList intArrayList = Util.shuffle(IntStream.range(0, 10), Random.create(long_.longValue()));
/* 182 */       List<EndSpikeFeature.Spike> list = Lists.newArrayList();
/*     */       
/* 184 */       for (int i = 0; i < 10; i++) {
/* 185 */         int j = MathHelper.floor(42.0D * Math.cos(2.0D * (-3.141592653589793D + 0.3141592653589793D * i)));
/* 186 */         int k = MathHelper.floor(42.0D * Math.sin(2.0D * (-3.141592653589793D + 0.3141592653589793D * i)));
/* 187 */         int l = intArrayList.get(i).intValue();
/* 188 */         int m = 2 + l / 3;
/* 189 */         int n = 76 + l * 3;
/* 190 */         boolean bl = (l == 1 || l == 2);
/* 191 */         list.add(new EndSpikeFeature.Spike(j, k, m, n, bl));
/*     */       } 
/*     */       
/* 194 */       return list;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndSpikeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
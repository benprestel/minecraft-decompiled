/*     */ package net.minecraft.sound;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class AmbientDesertBlockSounds {
/*     */   private static final int SAND_SOUND_CHANCE = 2100;
/*     */   private static final int DRY_GRASS_SOUND_CHANCE = 200;
/*     */   private static final int DEAD_BUSH_SOUND_CHANCE = 130;
/*     */   private static final int DEAD_BUSH_BADLANDS_PENALTY_CHANCE = 3;
/*     */   private static final int REQUIRED_SAND_CHECK_DIRECTIONS = 3;
/*     */   private static final int SAND_CHECK_HORIZONTAL_DISTANCE = 8;
/*     */   private static final int field_59764 = 5;
/*     */   private static final int field_59765 = 4;
/*     */   
/*     */   public static void tryPlaySandSounds(World world, BlockPos pos, Random random) {
/*  23 */     if (!world.getBlockState(pos.up()).isOf(Blocks.AIR))
/*  24 */       return;  if (random.nextInt(2100) == 0 && canPlaySandSoundsAt(world, pos)) {
/*  25 */       world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_SAND_IDLE, SoundCategory.AMBIENT, 1.0F, 1.0F, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tryPlayDryGrassSounds(World world, BlockPos pos, Random random) {
/*  31 */     if (random.nextInt(200) == 0 && triggersDryVegetationSounds(world, pos.down())) {
/*  32 */       world.playSoundClient(SoundEvents.BLOCK_DRY_GRASS_AMBIENT, SoundCategory.AMBIENT, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void tryPlayDeadBushSounds(World world, BlockPos pos, Random random) {
/*  37 */     if (random.nextInt(130) == 0) {
/*  38 */       BlockState blockState = world.getBlockState(pos.down());
/*  39 */       if ((blockState.isOf(Blocks.RED_SAND) || blockState.isIn(BlockTags.TERRACOTTA)) && random.nextInt(3) != 0) {
/*     */         return;
/*     */       }
/*     */       
/*  43 */       if (triggersDryVegetationSounds(world, pos.down())) {
/*  44 */         world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_DEADBUSH_IDLE, SoundCategory.AMBIENT, 1.0F, 1.0F, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean triggersDryVegetationSounds(World world, BlockPos pos) {
/*  50 */     return (world.getBlockState(pos).isIn(BlockTags.TRIGGERS_AMBIENT_DESERT_DRY_VEGETATION_BLOCK_SOUNDS) && world.getBlockState(pos.down()).isIn(BlockTags.TRIGGERS_AMBIENT_DESERT_DRY_VEGETATION_BLOCK_SOUNDS));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canPlaySandSoundsAt(World world, BlockPos pos) {
/*  55 */     int i = 0;
/*  56 */     int j = 0;
/*  57 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*  59 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  60 */       mutable.set((Vec3i)pos).move(direction, 8);
/*  61 */       if (checkForSandSoundTriggers(world, mutable) && i++ >= 3) {
/*  62 */         return true;
/*     */       }
/*     */       
/*  65 */       j++;
/*  66 */       int k = 4 - j;
/*  67 */       int l = k + i;
/*  68 */       boolean bl = (l >= 3);
/*  69 */       if (!bl) {
/*  70 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  74 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean checkForSandSoundTriggers(World world, BlockPos.Mutable pos) {
/*  78 */     int i = world.getTopY(Heightmap.Type.WORLD_SURFACE, (BlockPos)pos) - 1;
/*  79 */     if (Math.abs(i - pos.getY()) <= 5) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       boolean bl = world.getBlockState((BlockPos)pos.setY(i + 1)).isAir();
/*  97 */       return (bl && triggersSandSounds(world.getBlockState((BlockPos)pos.setY(i))));
/*     */     }  pos.move(Direction.UP, 6); BlockState blockState = world.getBlockState((BlockPos)pos); pos.move(Direction.DOWN); for (int j = 0; j < 10; j++) {
/*     */       BlockState blockState2 = world.getBlockState((BlockPos)pos); if (blockState.isAir() && triggersSandSounds(blockState2))
/*     */         return true;  blockState = blockState2; pos.move(Direction.DOWN);
/*     */     } 
/* 102 */     return false; } private static boolean triggersSandSounds(BlockState state) { return state.isIn(BlockTags.TRIGGERS_AMBIENT_DESERT_SAND_BLOCK_SOUNDS); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\AmbientDesertBlockSounds.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
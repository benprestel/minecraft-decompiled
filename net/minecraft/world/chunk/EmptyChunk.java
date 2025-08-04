/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ChunkLevelType;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EmptyChunk extends WorldChunk {
/*    */   private final RegistryEntry<Biome> biomeEntry;
/*    */   
/*    */   public EmptyChunk(World world, ChunkPos pos, RegistryEntry<Biome> biomeEntry) {
/* 20 */     super(world, pos);
/* 21 */     this.biomeEntry = biomeEntry;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getBlockState(BlockPos pos) {
/* 26 */     return Blocks.VOID_AIR.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState setBlockState(BlockPos pos, BlockState state, int flags) {
/* 32 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public FluidState getFluidState(BlockPos pos) {
/* 37 */     return Fluids.EMPTY.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLuminance(BlockPos pos) {
/* 42 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity getBlockEntity(BlockPos pos, WorldChunk.CreationType creationType) {
/* 48 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addBlockEntity(BlockEntity blockEntity) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void setBlockEntity(BlockEntity blockEntity) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeBlockEntity(BlockPos pos) {}
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 65 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean areSectionsEmptyBetween(int lowerHeight, int upperHeight) {
/* 70 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public ChunkLevelType getLevelType() {
/* 75 */     return ChunkLevelType.FULL;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/* 80 */     return this.biomeEntry;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\EmptyChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ 
/*    */ public class MossBlock extends Block implements Fertilizable {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.CONFIGURED_FEATURE).fieldOf("feature").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, MossBlock::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<MossBlock> CODEC;
/*    */   
/*    */   private final RegistryKey<ConfiguredFeature<?, ?>> feature;
/*    */   
/*    */   public MapCodec<MossBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MossBlock(RegistryKey<ConfiguredFeature<?, ?>> feature, AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/* 30 */     this.feature = feature;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 35 */     return world.getBlockState(pos.up()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 40 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 45 */     world.getRegistryManager()
/* 46 */       .getOptional(RegistryKeys.CONFIGURED_FEATURE)
/* 47 */       .flatMap(registry -> registry.getOptional(this.feature))
/* 48 */       .ifPresent(entry -> ((ConfiguredFeature)entry.value()).generate((StructureWorldAccess)serverWorld, serverWorld.getChunkManager().getChunkGenerator(), random, blockPos.up()));
/*    */   }
/*    */ 
/*    */   
/*    */   public Fertilizable.FertilizableType getFertilizableType() {
/* 53 */     return Fertilizable.FertilizableType.NEIGHBOR_SPREADER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MossBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
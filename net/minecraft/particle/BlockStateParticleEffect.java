/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.fabricmc.fabric.api.particle.v1.FabricBlockStateParticleEffect;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.collection.IndexedIterable;
/*    */ 
/*    */ public class BlockStateParticleEffect
/*    */   implements ParticleEffect, FabricBlockStateParticleEffect {
/*    */   private static final Codec<BlockState> BLOCK_STATE_CODEC = Codec.withAlternative(BlockState.CODEC, Registries.BLOCK.getCodec(), Block::getDefaultState);
/*    */   
/*    */   public static MapCodec<BlockStateParticleEffect> createCodec(ParticleType<BlockStateParticleEffect> type) {
/* 19 */     return BLOCK_STATE_CODEC.xmap(state -> new BlockStateParticleEffect(particleType, state), effect -> effect.blockState).fieldOf("block_state");
/*    */   }
/*    */   private final ParticleType<BlockStateParticleEffect> type; private final BlockState blockState;
/*    */   
/*    */   public static PacketCodec<? super RegistryByteBuf, BlockStateParticleEffect> createPacketCodec(ParticleType<BlockStateParticleEffect> type) {
/* 24 */     return PacketCodecs.entryOf((IndexedIterable)Block.STATE_IDS).xmap(state -> new BlockStateParticleEffect(particleType, state), effect -> effect.blockState);
/*    */   }
/*    */   
/*    */   public BlockStateParticleEffect(ParticleType<BlockStateParticleEffect> type, BlockState blockState) {
/* 28 */     this.type = type;
/* 29 */     this.blockState = blockState;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<BlockStateParticleEffect> getType() {
/* 34 */     return this.type;
/*    */   }
/*    */   
/*    */   public BlockState getBlockState() {
/* 38 */     return this.blockState;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\BlockStateParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
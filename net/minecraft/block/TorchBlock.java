/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleType;
/*    */ import net.minecraft.particle.SimpleParticleType;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class TorchBlock extends AbstractTorchBlock {
/*    */   static {
/* 17 */     PARTICLE_TYPE_CODEC = Registries.PARTICLE_TYPE.getCodec().comapFlatMap(particleType -> { SimpleParticleType simpleParticleType = (SimpleParticleType)particleType; return (Function)((particleType instanceof SimpleParticleType) ? DataResult.success(simpleParticleType) : DataResult.error(())); }particleType -> particleType).fieldOf("particle_options");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 24 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)PARTICLE_TYPE_CODEC.forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, TorchBlock::new));
/*    */   }
/*    */   protected static final MapCodec<SimpleParticleType> PARTICLE_TYPE_CODEC; public static final MapCodec<TorchBlock> CODEC;
/*    */   protected final SimpleParticleType particle;
/*    */   
/*    */   public MapCodec<? extends TorchBlock> getCodec() {
/* 30 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TorchBlock(SimpleParticleType particle, AbstractBlock.Settings settings) {
/* 34 */     super(settings);
/* 35 */     this.particle = particle;
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 40 */     double d = pos.getX() + 0.5D;
/* 41 */     double e = pos.getY() + 0.7D;
/* 42 */     double f = pos.getZ() + 0.5D;
/* 43 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, 0.0D, 0.0D, 0.0D);
/* 44 */     world.addParticleClient((ParticleEffect)this.particle, d, e, f, 0.0D, 0.0D, 0.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TorchBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
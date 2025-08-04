/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityCollisionHandler;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WitherRoseBlock extends FlowerBlock {
/*    */   static {
/* 25 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)STEW_EFFECT_CODEC.forGetter(FlowerBlock::getStewEffects), (App)createSettingsCodec()).apply((Applicative)instance, WitherRoseBlock::new));
/*    */   }
/*    */   public static final MapCodec<WitherRoseBlock> CODEC;
/*    */   
/*    */   public MapCodec<WitherRoseBlock> getCodec() {
/* 30 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WitherRoseBlock(RegistryEntry<StatusEffect> registryEntry, float f, AbstractBlock.Settings settings) {
/* 34 */     this(createStewEffectList(registryEntry, f), settings);
/*    */   }
/*    */   
/*    */   public WitherRoseBlock(SuspiciousStewEffectsComponent suspiciousStewEffectsComponent, AbstractBlock.Settings settings) {
/* 38 */     super(suspiciousStewEffectsComponent, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 43 */     return (super.canPlantOnTop(floor, world, pos) || floor.isOf(Blocks.NETHERRACK) || floor.isOf(Blocks.SOUL_SAND) || floor.isOf(Blocks.SOUL_SOIL));
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 48 */     VoxelShape voxelShape = getOutlineShape(state, (BlockView)world, pos, ShapeContext.absent());
/* 49 */     Vec3d vec3d = voxelShape.getBoundingBox().getCenter();
/* 50 */     double d = pos.getX() + vec3d.x;
/* 51 */     double e = pos.getZ() + vec3d.z;
/*    */     
/* 53 */     for (int i = 0; i < 3; i++) {
/* 54 */       if (random.nextBoolean()) {
/* 55 */         world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d + random.nextDouble() / 5.0D, pos.getY() + 0.5D - random.nextDouble(), e + random.nextDouble() / 5.0D, 0.0D, 0.0D, 0.0D);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 64 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (world
/* 65 */         .getDifficulty() != Difficulty.PEACEFUL && entity instanceof LivingEntity) {
/* 66 */         LivingEntity livingEntity = (LivingEntity)entity;
/* 67 */         if (!livingEntity.isInvulnerableTo(serverWorld, world.getDamageSources().wither()))
/* 68 */           livingEntity.addStatusEffect(getContactEffect()); 
/*    */       }  }
/*    */   
/*    */   }
/*    */   
/*    */   public StatusEffectInstance getContactEffect() {
/* 74 */     return new StatusEffectInstance(StatusEffects.WITHER, 40);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WitherRoseBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
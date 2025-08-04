/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HoneyBlock
/*     */   extends TranslucentBlock
/*     */ {
/*     */   public static final MapCodec<HoneyBlock> CODEC = createCodec(HoneyBlock::new);
/*     */   private static final double field_31101 = 0.13D;
/*     */   private static final double field_31102 = 0.08D;
/*     */   private static final double field_31103 = 0.05D;
/*     */   private static final int TICKS_PER_SECOND = 20;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 15.0D);
/*     */   
/*     */   public MapCodec<HoneyBlock> getCodec() {
/*  32 */     return CODEC;
/*     */   }
/*     */   
/*     */   public HoneyBlock(AbstractBlock.Settings settings) {
/*  36 */     super(settings);
/*     */   }
/*     */   
/*     */   private static boolean hasHoneyBlockEffects(Entity entity) {
/*  40 */     return (entity instanceof net.minecraft.entity.LivingEntity || entity instanceof net.minecraft.entity.vehicle.AbstractMinecartEntity || entity instanceof net.minecraft.entity.TntEntity || entity instanceof net.minecraft.entity.vehicle.AbstractBoatEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  45 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/*  50 */     entity.playSound(SoundEvents.BLOCK_HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
/*  51 */     if (!world.isClient) {
/*  52 */       world.sendEntityStatus(entity, (byte)54);
/*     */     }
/*     */     
/*  55 */     if (entity.handleFallDamage(fallDistance, 0.2F, world.getDamageSources().fall())) {
/*  56 */       entity.playSound(this.soundGroup.getFallSound(), this.soundGroup.getVolume() * 0.5F, this.soundGroup.getPitch() * 0.75F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  62 */     if (isSliding(pos, entity)) {
/*  63 */       triggerAdvancement(entity, pos);
/*  64 */       updateSlidingVelocity(entity);
/*  65 */       addCollisionEffects(world, entity);
/*     */     } 
/*     */     
/*  68 */     super.onEntityCollision(state, world, pos, entity, handler);
/*     */   }
/*     */   
/*     */   private static double method_65067(double d) {
/*  72 */     return d / 0.9800000190734863D + 0.08D;
/*     */   }
/*     */   
/*     */   private static double method_65068(double d) {
/*  76 */     return (d - 0.08D) * 0.9800000190734863D;
/*     */   }
/*     */   
/*     */   private boolean isSliding(BlockPos pos, Entity entity) {
/*  80 */     if (entity.isOnGround())
/*  81 */       return false; 
/*  82 */     if (entity.getY() > pos.getY() + 0.9375D - 1.0E-7D)
/*  83 */       return false; 
/*  84 */     if (method_65067((entity.getVelocity()).y) >= -0.08D) {
/*  85 */       return false;
/*     */     }
/*  87 */     double d = Math.abs(pos.getX() + 0.5D - entity.getX());
/*  88 */     double e = Math.abs(pos.getZ() + 0.5D - entity.getZ());
/*  89 */     double f = 0.4375D + (entity.getWidth() / 2.0F);
/*  90 */     return (d + 1.0E-7D > f || e + 1.0E-7D > f);
/*     */   }
/*     */ 
/*     */   
/*     */   private void triggerAdvancement(Entity entity, BlockPos pos) {
/*  95 */     if (entity instanceof ServerPlayerEntity && entity.getWorld().getTime() % 20L == 0L) {
/*  96 */       Criteria.SLIDE_DOWN_BLOCK.trigger((ServerPlayerEntity)entity, entity.getWorld().getBlockState(pos));
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateSlidingVelocity(Entity entity) {
/* 101 */     Vec3d vec3d = entity.getVelocity();
/* 102 */     if (method_65067((entity.getVelocity()).y) < -0.13D) {
/* 103 */       double d = -0.05D / method_65067((entity.getVelocity()).y);
/* 104 */       entity.setVelocity(new Vec3d(vec3d.x * d, method_65068(-0.05D), vec3d.z * d));
/*     */     } else {
/* 106 */       entity.setVelocity(new Vec3d(vec3d.x, method_65068(-0.05D), vec3d.z));
/*     */     } 
/*     */     
/* 109 */     entity.onLanding();
/*     */   }
/*     */   
/*     */   private void addCollisionEffects(World world, Entity entity) {
/* 113 */     if (hasHoneyBlockEffects(entity)) {
/* 114 */       if (world.random.nextInt(5) == 0) {
/* 115 */         entity.playSound(SoundEvents.BLOCK_HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 118 */       if (!world.isClient && world.random.nextInt(5) == 0) {
/* 119 */         world.sendEntityStatus(entity, (byte)53);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addRegularParticles(Entity entity) {
/* 125 */     addParticles(entity, 5);
/*     */   }
/*     */   
/*     */   public static void addRichParticles(Entity entity) {
/* 129 */     addParticles(entity, 10);
/*     */   }
/*     */   
/*     */   private static void addParticles(Entity entity, int count) {
/* 133 */     if (!(entity.getWorld()).isClient)
/* 134 */       return;  BlockState blockState = Blocks.HONEY_BLOCK.getDefaultState();
/*     */     
/* 136 */     for (int i = 0; i < count; i++)
/* 137 */       entity.getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), entity.getX(), entity.getY(), entity.getZ(), 0.0D, 0.0D, 0.0D); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HoneyBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
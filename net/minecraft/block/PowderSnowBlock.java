/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.CollisionEvent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PowderSnowBlock
/*     */   extends Block implements FluidDrainable {
/*     */   public static final MapCodec<PowderSnowBlock> CODEC = createCodec(PowderSnowBlock::new);
/*     */   private static final float field_31216 = 0.083333336F;
/*     */   private static final float HORIZONTAL_MOVEMENT_MULTIPLIER = 0.9F;
/*     */   private static final float VERTICAL_MOVEMENT_MULTIPLIER = 1.5F;
/*     */   private static final float field_31219 = 2.5F;
/*     */   private static final VoxelShape FALLING_SHAPE = VoxelShapes.cuboid(0.0D, 0.0D, 0.0D, 1.0D, 0.8999999761581421D, 1.0D);
/*     */   private static final double field_36189 = 4.0D;
/*     */   private static final double SMALL_FALL_SOUND_MAX_DISTANCE = 7.0D;
/*     */   
/*     */   public MapCodec<PowderSnowBlock> getCodec() {
/*  46 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PowderSnowBlock(AbstractBlock.Settings settings) {
/*  50 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/*  55 */     return stateFrom.isOf(this) ? true : super.isSideInvisible(state, stateFrom, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  60 */     if (!(entity instanceof LivingEntity) || entity.getBlockStateAtPos().isOf(this)) {
/*  61 */       entity.slowMovement(state, new Vec3d(0.8999999761581421D, 1.5D, 0.8999999761581421D));
/*  62 */       if (world.isClient) {
/*  63 */         Random random = world.getRandom();
/*  64 */         boolean bl = (entity.lastRenderX != entity.getX() || entity.lastRenderZ != entity.getZ());
/*  65 */         if (bl && random.nextBoolean()) {
/*  66 */           world.addParticleClient((ParticleEffect)ParticleTypes.SNOWFLAKE, entity.getX(), (pos.getY() + 1), entity.getZ(), (MathHelper.nextBetween(random, -1.0F, 1.0F) * 0.083333336F), 0.05000000074505806D, (MathHelper.nextBetween(random, -1.0F, 1.0F) * 0.083333336F));
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     BlockPos blockPos = pos.toImmutable();
/*  80 */     handler.addPreCallback(CollisionEvent.EXTINGUISH, entity -> {
/*     */           if (world instanceof ServerWorld) {
/*     */             ServerWorld serverWorld = (ServerWorld)world;
/*     */ 
/*     */             
/*     */             if (entity.isOnFire() && (serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) || entity instanceof net.minecraft.entity.player.PlayerEntity) && entity.canModifyAt(serverWorld, blockPos)) {
/*     */               world.breakBlock(blockPos, false);
/*     */             }
/*     */           } 
/*     */         });
/*     */     
/*  91 */     handler.addEvent(CollisionEvent.FREEZE);
/*  92 */     handler.addEvent(CollisionEvent.EXTINGUISH);
/*     */   }
/*     */   
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/*     */     LivingEntity livingEntity;
/*  97 */     if (fallDistance >= 4.0D && entity instanceof LivingEntity) { livingEntity = (LivingEntity)entity; } else { return; }
/*  98 */      LivingEntity.FallSounds fallSounds = livingEntity.getFallSounds();
/*  99 */     SoundEvent soundEvent = (fallDistance < 7.0D) ? fallSounds.small() : fallSounds.big();
/* 100 */     entity.playSound(soundEvent, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/* 106 */     VoxelShape voxelShape = getCollisionShape(state, world, pos, ShapeContext.of(entity));
/* 107 */     return voxelShape.isEmpty() ? VoxelShapes.fullCube() : voxelShape;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 112 */     if (!context.isPlacement() && context instanceof EntityShapeContext) { EntityShapeContext entityShapeContext = (EntityShapeContext)context;
/* 113 */       Entity entity = entityShapeContext.getEntity();
/* 114 */       if (entity != null) {
/* 115 */         if (entity.fallDistance > 2.5D) {
/* 116 */           return FALLING_SHAPE;
/*     */         }
/*     */         
/* 119 */         boolean bl = entity instanceof net.minecraft.entity.FallingBlockEntity;
/* 120 */         if (bl || (canWalkOnPowderSnow(entity) && context.isAbove(VoxelShapes.fullCube(), pos, false) && !context.isDescending())) {
/* 121 */           return super.getCollisionShape(state, world, pos, context);
/*     */         }
/*     */       }  }
/*     */ 
/*     */     
/* 126 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 131 */     return VoxelShapes.empty();
/*     */   }
/*     */   
/*     */   public static boolean canWalkOnPowderSnow(Entity entity) {
/* 135 */     if (entity.getType().isIn(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS)) {
/* 136 */       return true;
/*     */     }
/* 138 */     return (entity instanceof LivingEntity) ? ((LivingEntity)entity).getEquippedStack(EquipmentSlot.FEET).isOf(Items.LEATHER_BOOTS) : false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack tryDrainFluid(@Nullable LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) {
/* 144 */     world.setBlockState(pos, Blocks.AIR.getDefaultState(), 11);
/* 145 */     if (!world.isClient()) {
/* 146 */       world.syncWorldEvent(2001, pos, Block.getRawIdFromState(state));
/*     */     }
/*     */     
/* 149 */     return new ItemStack((ItemConvertible)Items.POWDER_SNOW_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 154 */     return Optional.of(SoundEvents.ITEM_BUCKET_FILL_POWDER_SNOW);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 159 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PowderSnowBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
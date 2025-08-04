/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.EndPortalBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.feature.EndPlatformFeature;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EndPortalBlock extends BlockWithEntity implements Portal {
/*     */   public static final MapCodec<EndPortalBlock> CODEC = createCodec(EndPortalBlock::new);
/*     */   
/*     */   public MapCodec<EndPortalBlock> getCodec() {
/*  34 */     return CODEC;
/*     */   }
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 6.0D, 12.0D);
/*     */   public EndPortalBlock(AbstractBlock.Settings settings) {
/*  38 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  43 */     return (BlockEntity)new EndPortalBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  48 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/*  53 */     return state.getOutlineShape(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  58 */     if (entity.canUsePortals(false)) {
/*  59 */       if (!world.isClient && world.getRegistryKey() == World.END && entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (!serverPlayerEntity.seenCredits) {
/*  60 */           serverPlayerEntity.detachForDimensionChange(); return;
/*     */         }  }
/*  62 */        entity.tryUsePortal(this, pos);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity, BlockPos pos) {
/*     */     float f;
/*     */     Set<PositionFlag> set;
/*  70 */     RegistryKey<World> registryKey = (world.getRegistryKey() == World.END) ? World.OVERWORLD : World.END;
/*  71 */     ServerWorld serverWorld = world.getServer().getWorld(registryKey);
/*  72 */     if (serverWorld == null) {
/*  73 */       return null;
/*     */     }
/*  75 */     boolean bl = (registryKey == World.END);
/*  76 */     BlockPos blockPos = bl ? ServerWorld.END_SPAWN_POS : serverWorld.getSpawnPos();
/*  77 */     Vec3d vec3d = blockPos.toBottomCenterPos();
/*     */ 
/*     */     
/*  80 */     if (bl) {
/*  81 */       EndPlatformFeature.generate((ServerWorldAccess)serverWorld, BlockPos.ofFloored((Position)vec3d).down(), true);
/*  82 */       f = Direction.WEST.getPositiveHorizontalDegrees();
/*  83 */       set = PositionFlag.combine(new Set[] { PositionFlag.DELTA, Set.of(PositionFlag.X_ROT) });
/*  84 */       if (entity instanceof ServerPlayerEntity) {
/*  85 */         vec3d = vec3d.subtract(0.0D, 1.0D, 0.0D);
/*     */       }
/*     */     } else {
/*  88 */       f = serverWorld.getSpawnAngle();
/*  89 */       set = PositionFlag.combine(new Set[] { PositionFlag.DELTA, PositionFlag.ROT });
/*  90 */       if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  91 */         return serverPlayerEntity.getRespawnTarget(false, TeleportTarget.NO_OP); }
/*     */ 
/*     */       
/*  94 */       vec3d = entity.getWorldSpawnPos(serverWorld, blockPos).toBottomCenterPos();
/*     */     } 
/*     */     
/*  97 */     return new TeleportTarget(serverWorld, vec3d, Vec3d.ZERO, f, 0.0F, set, TeleportTarget.SEND_TRAVEL_THROUGH_PORTAL_PACKET
/*  98 */         .then(TeleportTarget.ADD_PORTAL_CHUNK_TICKET));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 105 */     double d = pos.getX() + random.nextDouble();
/* 106 */     double e = pos.getY() + 0.8D;
/* 107 */     double f = pos.getZ() + random.nextDouble();
/* 108 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 113 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canBucketPlace(BlockState state, Fluid fluid) {
/* 118 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockRenderType getRenderType(BlockState state) {
/* 123 */     return BlockRenderType.INVISIBLE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EndPortalBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.EndGatewayBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EndGatewayBlock extends BlockWithEntity implements Portal {
/*     */   public static final MapCodec<EndGatewayBlock> CODEC = createCodec(EndGatewayBlock::new);
/*     */   
/*     */   public MapCodec<EndGatewayBlock> getCodec() {
/*  30 */     return CODEC;
/*     */   }
/*     */   
/*     */   public EndGatewayBlock(AbstractBlock.Settings settings) {
/*  34 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  39 */     return (BlockEntity)new EndGatewayBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  45 */     return validateTicker(type, BlockEntityType.END_GATEWAY, world.isClient ? EndGatewayBlockEntity::clientTick : EndGatewayBlockEntity::serverTick);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  50 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/*  51 */     if (!(blockEntity instanceof EndGatewayBlockEntity))
/*  52 */       return;  int i = ((EndGatewayBlockEntity)blockEntity).getDrawnSidesCount();
/*     */     
/*  54 */     for (int j = 0; j < i; j++) {
/*  55 */       double d = pos.getX() + random.nextDouble();
/*  56 */       double e = pos.getY() + random.nextDouble();
/*  57 */       double f = pos.getZ() + random.nextDouble();
/*  58 */       double g = (random.nextDouble() - 0.5D) * 0.5D;
/*  59 */       double h = (random.nextDouble() - 0.5D) * 0.5D;
/*  60 */       double k = (random.nextDouble() - 0.5D) * 0.5D;
/*  61 */       int l = random.nextInt(2) * 2 - 1;
/*  62 */       if (random.nextBoolean()) {
/*  63 */         f = pos.getZ() + 0.5D + 0.25D * l;
/*  64 */         k = (random.nextFloat() * 2.0F * l);
/*     */       } else {
/*  66 */         d = pos.getX() + 0.5D + 0.25D * l;
/*  67 */         g = (random.nextFloat() * 2.0F * l);
/*     */       } 
/*     */       
/*  70 */       world.addParticleClient((ParticleEffect)ParticleTypes.PORTAL, d, e, f, g, h, k);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/*  77 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canBucketPlace(BlockState state, Fluid fluid) {
/*  82 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  87 */     if (entity.canUsePortals(false)) {
/*     */       
/*  89 */       BlockEntity blockEntity = world.getBlockEntity(pos); if (!world.isClient && blockEntity instanceof EndGatewayBlockEntity) {
/*  90 */         EndGatewayBlockEntity endGatewayBlockEntity = (EndGatewayBlockEntity)blockEntity; if (!endGatewayBlockEntity.needsCooldownBeforeTeleporting()) {
/*  91 */           entity.tryUsePortal(this, pos);
/*  92 */           EndGatewayBlockEntity.startTeleportCooldown(world, pos, state, endGatewayBlockEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   @Nullable
/*     */   public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity, BlockPos pos) { EndGatewayBlockEntity endGatewayBlockEntity;
/*  99 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof EndGatewayBlockEntity) { endGatewayBlockEntity = (EndGatewayBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */       
/* 111 */       return null; }
/*     */      Vec3d vec3d = endGatewayBlockEntity.getOrCreateExitPortalPos(world, pos);
/*     */     if (vec3d == null)
/*     */       return null; 
/*     */     if (entity instanceof net.minecraft.entity.projectile.thrown.EnderPearlEntity)
/*     */       return new TeleportTarget(world, vec3d, Vec3d.ZERO, 0.0F, 0.0F, Set.of(), TeleportTarget.ADD_PORTAL_CHUNK_TICKET); 
/* 117 */     return new TeleportTarget(world, vec3d, Vec3d.ZERO, 0.0F, 0.0F, PositionFlag.combine(new Set[] { PositionFlag.DELTA, PositionFlag.ROT }, ), TeleportTarget.ADD_PORTAL_CHUNK_TICKET); } protected BlockRenderType getRenderType(BlockState state) { return BlockRenderType.INVISIBLE; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EndGatewayBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
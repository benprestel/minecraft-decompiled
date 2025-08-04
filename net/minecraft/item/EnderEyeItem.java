/*     */ package net.minecraft.item;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.EndPortalFrameBlock;
/*     */ import net.minecraft.block.pattern.BlockPattern;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EyeOfEnderEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class EnderEyeItem extends Item {
/*     */   public EnderEyeItem(Item.Settings settings) {
/*  32 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  37 */     World world = context.getWorld();
/*  38 */     BlockPos blockPos = context.getBlockPos();
/*  39 */     BlockState blockState = world.getBlockState(blockPos);
/*  40 */     if (!blockState.isOf(Blocks.END_PORTAL_FRAME) || ((Boolean)blockState.get((Property)EndPortalFrameBlock.EYE)).booleanValue())
/*  41 */       return (ActionResult)ActionResult.PASS; 
/*  42 */     if (world.isClient) {
/*  43 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     }
/*  45 */     BlockState blockState2 = (BlockState)blockState.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(true));
/*  46 */     Block.pushEntitiesUpBeforeBlockChange(blockState, blockState2, (WorldAccess)world, blockPos);
/*  47 */     world.setBlockState(blockPos, blockState2, 2);
/*  48 */     world.updateComparators(blockPos, Blocks.END_PORTAL_FRAME);
/*  49 */     context.getStack().decrement(1);
/*  50 */     world.syncWorldEvent(1503, blockPos, 0);
/*  51 */     BlockPattern.Result result = EndPortalFrameBlock.getCompletedFramePattern().searchAround((WorldView)world, blockPos);
/*  52 */     if (result != null) {
/*  53 */       BlockPos blockPos2 = result.getFrontTopLeft().add(-3, 0, -3);
/*     */       
/*  55 */       for (int i = 0; i < 3; i++) {
/*  56 */         for (int j = 0; j < 3; j++) {
/*  57 */           BlockPos blockPos3 = blockPos2.add(i, 0, j);
/*  58 */           world.breakBlock(blockPos3, true, null);
/*  59 */           world.setBlockState(blockPos3, Blocks.END_PORTAL.getDefaultState(), 2);
/*     */         } 
/*     */       } 
/*     */       
/*  63 */       world.syncGlobalEvent(1038, blockPos2.add(1, 0, 1), 0);
/*     */     } 
/*     */     
/*  66 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/*  72 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*  77 */     ItemStack itemStack = user.getStackInHand(hand);
/*  78 */     BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.NONE);
/*  79 */     if (blockHitResult.getType() == HitResult.Type.BLOCK && world.getBlockState(blockHitResult.getBlockPos()).isOf(Blocks.END_PORTAL_FRAME)) {
/*  80 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  82 */     user.setCurrentHand(hand);
/*  83 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  84 */       BlockPos blockPos = serverWorld.locateStructure(StructureTags.EYE_OF_ENDER_LOCATED, user.getBlockPos(), 100, false);
/*  85 */       if (blockPos == null) {
/*  86 */         return (ActionResult)ActionResult.CONSUME;
/*     */       }
/*     */       
/*  89 */       EyeOfEnderEntity eyeOfEnderEntity = new EyeOfEnderEntity(world, user.getX(), user.getBodyY(0.5D), user.getZ());
/*  90 */       eyeOfEnderEntity.setItem(itemStack);
/*  91 */       eyeOfEnderEntity.initTargetPos(Vec3d.of((Vec3i)blockPos));
/*  92 */       world.emitGameEvent((RegistryEntry)GameEvent.PROJECTILE_SHOOT, eyeOfEnderEntity.getPos(), GameEvent.Emitter.of((Entity)user));
/*  93 */       world.spawnEntity((Entity)eyeOfEnderEntity);
/*  94 */       if (user instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)user;
/*  95 */         Criteria.USED_ENDER_EYE.trigger(serverPlayerEntity, blockPos); }
/*     */ 
/*     */       
/*  98 */       float f = MathHelper.lerp(world.random.nextFloat(), 0.33F, 0.5F);
/*  99 */       world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_ENDER_EYE_LAUNCH, SoundCategory.NEUTRAL, 1.0F, f);
/* 100 */       itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 101 */       user.incrementStat(Stats.USED.getOrCreateStat(this)); }
/*     */ 
/*     */     
/* 104 */     return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EnderEyeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.TntEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TntBlock extends Block {
/*     */   public static final MapCodec<TntBlock> CODEC = createCodec(TntBlock::new);
/*     */   
/*     */   public MapCodec<TntBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty UNSTABLE = Properties.UNSTABLE;
/*     */   public TntBlock(AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*  42 */     setDefaultState((BlockState)getDefaultState().with((Property)UNSTABLE, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  47 */     if (oldState.isOf(state.getBlock()))
/*  48 */       return;  if (world.isReceivingRedstonePower(pos) && primeTnt(world, pos)) {
/*  49 */       world.removeBlock(pos, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  56 */     if (world.isReceivingRedstonePower(pos) && primeTnt(world, pos)) {
/*  57 */       world.removeBlock(pos, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/*  63 */     if (!world.isClient() && !(player.getAbilities()).creativeMode && ((Boolean)state.get((Property)UNSTABLE)).booleanValue()) {
/*  64 */       primeTnt(world, pos);
/*     */     }
/*     */     
/*  67 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDestroyedByExplosion(ServerWorld world, BlockPos pos, Explosion explosion) {
/*  72 */     if (!world.getGameRules().getBoolean(GameRules.TNT_EXPLODES))
/*  73 */       return;  TntEntity tntEntity = new TntEntity((World)world, pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, explosion.getCausingEntity());
/*  74 */     int i = tntEntity.getFuse();
/*  75 */     tntEntity.setFuse((short)(world.random.nextInt(i / 4) + i / 8));
/*  76 */     world.spawnEntity((Entity)tntEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean primeTnt(World world, BlockPos pos) {
/*  81 */     return primeTnt(world, pos, (LivingEntity)null);
/*     */   }
/*     */   
/*     */   private static boolean primeTnt(World world, BlockPos pos, @Nullable LivingEntity igniter) {
/*  85 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES)) {
/*  86 */         TntEntity tntEntity = new TntEntity(world, pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, igniter);
/*  87 */         world.spawnEntity((Entity)tntEntity);
/*  88 */         world.playSound(null, tntEntity.getX(), tntEntity.getY(), tntEntity.getZ(), SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*  89 */         world.emitGameEvent((Entity)igniter, (RegistryEntry)GameEvent.PRIME_FUSE, pos);
/*  90 */         return true;
/*     */       }  }
/*  92 */      return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  98 */     if (!stack.isOf(Items.FLINT_AND_STEEL) && !stack.isOf(Items.FIRE_CHARGE)) {
/*  99 */       return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */     }
/* 101 */     if (primeTnt(world, pos, (LivingEntity)player))
/* 102 */     { world.setBlockState(pos, Blocks.AIR.getDefaultState(), 11);
/* 103 */       Item item = stack.getItem();
/* 104 */       if (stack.isOf(Items.FLINT_AND_STEEL)) {
/* 105 */         stack.damage(1, (LivingEntity)player, LivingEntity.getSlotForHand(hand));
/*     */       } else {
/* 107 */         stack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */       } 
/*     */       
/* 110 */       player.incrementStat(Stats.USED.getOrCreateStat(item)); }
/* 111 */     else if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES)) {
/* 112 */         player.sendMessage((Text)Text.translatable("block.minecraft.tnt.disabled"), true);
/* 113 */         return (ActionResult)ActionResult.PASS;
/*     */       }  }
/*     */     
/* 116 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 122 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 123 */       BlockPos blockPos = hit.getBlockPos();
/* 124 */       Entity entity = projectile.getOwner();
/* 125 */       if (projectile.isOnFire() && projectile.canModifyAt(serverWorld, blockPos))
/*     */       {
/* 127 */         if (primeTnt(world, blockPos, (entity instanceof LivingEntity) ? (LivingEntity)entity : null)) {
/* 128 */           world.removeBlock(blockPos, false);
/*     */         }
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean shouldDropItemsOnExplosion(Explosion explosion) {
/* 135 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 140 */     builder.add(new Property[] { (Property)UNSTABLE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TntBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
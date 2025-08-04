/*     */ package net.minecraft.server.network;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsageContext;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ServerPlayerInteractionManager {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   protected ServerWorld world;
/*     */   protected final ServerPlayerEntity player;
/*     */   private GameMode gameMode;
/*     */   @Nullable
/*     */   private GameMode previousGameMode;
/*     */   private boolean mining;
/*     */   private int startMiningTime;
/*     */   private BlockPos miningPos;
/*     */   private int tickCounter;
/*     */   private boolean failedToMine;
/*     */   private BlockPos failedMiningPos;
/*     */   private int failedStartMiningTime;
/*     */   private int blockBreakingProgress;
/*     */   
/*     */   public ServerPlayerInteractionManager(ServerPlayerEntity player) {
/*  47 */     this.gameMode = GameMode.DEFAULT; this.miningPos = BlockPos.ORIGIN; this.failedMiningPos = BlockPos.ORIGIN; this.blockBreakingProgress = -1; this.player = player;
/*  48 */     this.world = player.getWorld();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean changeGameMode(GameMode gameMode) {
/*  57 */     if (gameMode == this.gameMode) {
/*  58 */       return false;
/*     */     }
/*  60 */     setGameMode(gameMode, this.previousGameMode);
/*  61 */     this.player.sendAbilitiesUpdate();
/*  62 */     this.world.getServer().getPlayerManager().sendToAll((Packet)new PlayerListS2CPacket(PlayerListS2CPacket.Action.UPDATE_GAME_MODE, this.player));
/*  63 */     this.world.updateSleepingPlayers();
/*  64 */     if (gameMode == GameMode.CREATIVE) {
/*  65 */       this.player.clearCurrentExplosion();
/*     */     }
/*     */     
/*  68 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setGameMode(GameMode gameMode, @Nullable GameMode previousGameMode) {
/*  73 */     this.previousGameMode = previousGameMode;
/*  74 */     this.gameMode = gameMode;
/*  75 */     gameMode.setAbilities(this.player.getAbilities());
/*     */   }
/*     */   
/*     */   public GameMode getGameMode() {
/*  79 */     return this.gameMode;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public GameMode getPreviousGameMode() {
/*  84 */     return this.previousGameMode;
/*     */   }
/*     */   
/*     */   public boolean isSurvivalLike() {
/*  88 */     return this.gameMode.isSurvivalLike();
/*     */   }
/*     */   
/*     */   public boolean isCreative() {
/*  92 */     return this.gameMode.isCreative();
/*     */   }
/*     */   
/*     */   public void update() {
/*  96 */     this.tickCounter++;
/*  97 */     if (this.failedToMine) {
/*  98 */       BlockState blockState = this.world.getBlockState(this.failedMiningPos);
/*  99 */       if (blockState.isAir()) {
/* 100 */         this.failedToMine = false;
/*     */       } else {
/* 102 */         float f = continueMining(blockState, this.failedMiningPos, this.failedStartMiningTime);
/* 103 */         if (f >= 1.0F) {
/* 104 */           this.failedToMine = false;
/* 105 */           tryBreakBlock(this.failedMiningPos);
/*     */         } 
/*     */       } 
/* 108 */     } else if (this.mining) {
/* 109 */       BlockState blockState = this.world.getBlockState(this.miningPos);
/* 110 */       if (blockState.isAir()) {
/* 111 */         this.world.setBlockBreakingInfo(this.player.getId(), this.miningPos, -1);
/* 112 */         this.blockBreakingProgress = -1;
/* 113 */         this.mining = false;
/*     */       } else {
/* 115 */         continueMining(blockState, this.miningPos, this.startMiningTime);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private float continueMining(BlockState state, BlockPos pos, int failedStartMiningTime) {
/* 121 */     int i = this.tickCounter - failedStartMiningTime;
/* 122 */     float f = state.calcBlockBreakingDelta(this.player, (BlockView)this.player.getWorld(), pos) * (i + 1);
/* 123 */     int j = (int)(f * 10.0F);
/* 124 */     if (j != this.blockBreakingProgress) {
/* 125 */       this.world.setBlockBreakingInfo(this.player.getId(), pos, j);
/* 126 */       this.blockBreakingProgress = j;
/*     */     } 
/*     */     
/* 129 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   private void onBlockBreakingAction(BlockPos pos, boolean success, int sequence, String reason) {}
/*     */   
/*     */   public void processBlockBreakingAction(BlockPos pos, PlayerActionC2SPacket.Action action, Direction direction, int worldHeight, int sequence) {
/* 136 */     if (!this.player.canInteractWithBlockAt(pos, 1.0D)) {
/* 137 */       onBlockBreakingAction(pos, false, sequence, "too far"); return;
/* 138 */     }  if (pos.getY() > worldHeight) {
/* 139 */       this.player.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket(pos, this.world.getBlockState(pos)));
/* 140 */       onBlockBreakingAction(pos, false, sequence, "too high"); return;
/*     */     } 
/* 142 */     if (action == PlayerActionC2SPacket.Action.START_DESTROY_BLOCK) {
/* 143 */       if (!this.world.canEntityModifyAt((Entity)this.player, pos)) {
/* 144 */         this.player.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket(pos, this.world.getBlockState(pos)));
/* 145 */         onBlockBreakingAction(pos, false, sequence, "may not interact");
/*     */         
/*     */         return;
/*     */       } 
/* 149 */       if ((this.player.getAbilities()).creativeMode) {
/* 150 */         finishMining(pos, sequence, "creative destroy");
/*     */         
/*     */         return;
/*     */       } 
/* 154 */       if (this.player.isBlockBreakingRestricted((World)this.world, pos, this.gameMode)) {
/* 155 */         this.player.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket(pos, this.world.getBlockState(pos)));
/* 156 */         onBlockBreakingAction(pos, false, sequence, "block action restricted");
/*     */         
/*     */         return;
/*     */       } 
/* 160 */       this.startMiningTime = this.tickCounter;
/* 161 */       float f = 1.0F;
/* 162 */       BlockState blockState = this.world.getBlockState(pos);
/* 163 */       if (!blockState.isAir()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 172 */         EnchantmentHelper.onHitBlock(this.world, this.player.getMainHandStack(), (LivingEntity)this.player, (Entity)this.player, EquipmentSlot.MAINHAND, Vec3d.ofCenter((Vec3i)pos), blockState, item -> this.player.sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));
/*     */         
/* 174 */         blockState.onBlockBreakStart((World)this.world, pos, this.player);
/* 175 */         f = blockState.calcBlockBreakingDelta(this.player, (BlockView)this.player.getWorld(), pos);
/*     */       } 
/*     */       
/* 178 */       if (!blockState.isAir() && f >= 1.0F) {
/* 179 */         finishMining(pos, sequence, "insta mine");
/*     */       } else {
/* 181 */         if (this.mining) {
/* 182 */           this.player.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket(this.miningPos, this.world.getBlockState(this.miningPos)));
/* 183 */           onBlockBreakingAction(pos, false, sequence, "abort destroying since another started (client insta mine, server disagreed)");
/*     */         } 
/*     */         
/* 186 */         this.mining = true;
/* 187 */         this.miningPos = pos.toImmutable();
/* 188 */         int i = (int)(f * 10.0F);
/* 189 */         this.world.setBlockBreakingInfo(this.player.getId(), pos, i);
/* 190 */         onBlockBreakingAction(pos, true, sequence, "actual start of destroying");
/* 191 */         this.blockBreakingProgress = i;
/*     */       } 
/* 193 */     } else if (action == PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK) {
/* 194 */       if (pos.equals(this.miningPos)) {
/* 195 */         int j = this.tickCounter - this.startMiningTime;
/* 196 */         BlockState blockState = this.world.getBlockState(pos);
/* 197 */         if (!blockState.isAir()) {
/* 198 */           float g = blockState.calcBlockBreakingDelta(this.player, (BlockView)this.player.getWorld(), pos) * (j + 1);
/* 199 */           if (g >= 0.7F) {
/* 200 */             this.mining = false;
/* 201 */             this.world.setBlockBreakingInfo(this.player.getId(), pos, -1);
/* 202 */             finishMining(pos, sequence, "destroyed");
/*     */             
/*     */             return;
/*     */           } 
/* 206 */           if (!this.failedToMine) {
/* 207 */             this.mining = false;
/* 208 */             this.failedToMine = true;
/* 209 */             this.failedMiningPos = pos;
/* 210 */             this.failedStartMiningTime = this.startMiningTime;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 215 */       onBlockBreakingAction(pos, true, sequence, "stopped destroying");
/* 216 */     } else if (action == PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK) {
/* 217 */       this.mining = false;
/* 218 */       if (!Objects.equals(this.miningPos, pos)) {
/* 219 */         LOGGER.warn("Mismatch in destroy block pos: {} {}", this.miningPos, pos);
/* 220 */         this.world.setBlockBreakingInfo(this.player.getId(), this.miningPos, -1);
/* 221 */         onBlockBreakingAction(pos, true, sequence, "aborted mismatched destroying");
/*     */       } 
/*     */       
/* 224 */       this.world.setBlockBreakingInfo(this.player.getId(), pos, -1);
/* 225 */       onBlockBreakingAction(pos, true, sequence, "aborted destroying");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void finishMining(BlockPos pos, int sequence, String reason) {
/* 231 */     if (tryBreakBlock(pos)) {
/* 232 */       onBlockBreakingAction(pos, true, sequence, reason);
/*     */     } else {
/* 234 */       this.player.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket(pos, this.world.getBlockState(pos)));
/* 235 */       onBlockBreakingAction(pos, false, sequence, reason);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean tryBreakBlock(BlockPos pos) {
/* 240 */     BlockState blockState = this.world.getBlockState(pos);
/* 241 */     if (!this.player.getMainHandStack().canMine(blockState, (World)this.world, pos, this.player)) {
/* 242 */       return false;
/*     */     }
/* 244 */     BlockEntity blockEntity = this.world.getBlockEntity(pos);
/* 245 */     Block block = blockState.getBlock();
/* 246 */     if (block instanceof net.minecraft.block.OperatorBlock && !this.player.isCreativeLevelTwoOp()) {
/* 247 */       this.world.updateListeners(pos, blockState, blockState, 3);
/* 248 */       return false;
/* 249 */     }  if (this.player.isBlockBreakingRestricted((World)this.world, pos, this.gameMode)) {
/* 250 */       return false;
/*     */     }
/* 252 */     BlockState blockState2 = block.onBreak((World)this.world, pos, blockState, this.player);
/* 253 */     boolean bl = this.world.removeBlock(pos, false);
/* 254 */     if (bl) {
/* 255 */       block.onBroken((WorldAccess)this.world, pos, blockState2);
/*     */     }
/*     */     
/* 258 */     if (this.player.shouldSkipBlockDrops()) {
/* 259 */       return true;
/*     */     }
/* 261 */     ItemStack itemStack = this.player.getMainHandStack();
/* 262 */     ItemStack itemStack2 = itemStack.copy();
/* 263 */     boolean bl2 = this.player.canHarvest(blockState2);
/* 264 */     itemStack.postMine((World)this.world, blockState2, pos, this.player);
/* 265 */     if (bl && bl2) {
/* 266 */       block.afterBreak((World)this.world, this.player, pos, blockState2, blockEntity, itemStack2);
/*     */     }
/*     */     
/* 269 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactItem(ServerPlayerEntity player, World world, ItemStack stack, Hand hand) {
/*     */     ItemStack itemStack;
/* 276 */     if (this.gameMode == GameMode.SPECTATOR)
/* 277 */       return (ActionResult)ActionResult.PASS; 
/* 278 */     if (player.getItemCooldownManager().isCoolingDown(stack)) {
/* 279 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 281 */     int i = stack.getCount();
/* 282 */     int j = stack.getDamage();
/* 283 */     ActionResult actionResult = stack.use(world, player, hand);
/*     */     
/* 285 */     if (actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult;
/* 286 */       itemStack = Objects.<ItemStack>requireNonNullElse(success.getNewHandStack(), player.getStackInHand(hand)); }
/*     */     else
/* 288 */     { itemStack = player.getStackInHand(hand); }
/*     */ 
/*     */     
/* 291 */     if (itemStack == stack && itemStack.getCount() == i && itemStack.getMaxUseTime((LivingEntity)player) <= 0 && itemStack.getDamage() == j)
/* 292 */       return actionResult; 
/* 293 */     if (actionResult instanceof ActionResult.Fail && itemStack.getMaxUseTime((LivingEntity)player) > 0 && !player.isUsingItem()) {
/* 294 */       return actionResult;
/*     */     }
/* 296 */     if (stack != itemStack) {
/* 297 */       player.setStackInHand(hand, itemStack);
/*     */     }
/*     */     
/* 300 */     if (itemStack.isEmpty()) {
/* 301 */       player.setStackInHand(hand, ItemStack.EMPTY);
/*     */     }
/*     */     
/* 304 */     if (!player.isUsingItem()) {
/* 305 */       player.playerScreenHandler.syncState();
/*     */     }
/*     */     
/* 308 */     return actionResult;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactBlock(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, BlockHitResult hitResult) {
/*     */     ActionResult actionResult2;
/* 314 */     BlockPos blockPos = hitResult.getBlockPos();
/* 315 */     BlockState blockState = world.getBlockState(blockPos);
/* 316 */     if (!blockState.getBlock().isEnabled(world.getEnabledFeatures()))
/* 317 */       return (ActionResult)ActionResult.FAIL; 
/* 318 */     if (this.gameMode == GameMode.SPECTATOR) {
/* 319 */       NamedScreenHandlerFactory namedScreenHandlerFactory = blockState.createScreenHandlerFactory(world, blockPos);
/* 320 */       if (namedScreenHandlerFactory != null) {
/* 321 */         player.openHandledScreen(namedScreenHandlerFactory);
/* 322 */         return (ActionResult)ActionResult.CONSUME;
/*     */       } 
/* 324 */       return (ActionResult)ActionResult.PASS;
/*     */     } 
/*     */     
/* 327 */     boolean bl = (!player.getMainHandStack().isEmpty() || !player.getOffHandStack().isEmpty());
/* 328 */     boolean bl2 = (player.shouldCancelInteraction() && bl);
/* 329 */     ItemStack itemStack = stack.copy();
/* 330 */     if (!bl2) {
/* 331 */       ActionResult actionResult = blockState.onUseWithItem(player.getStackInHand(hand), world, player, hand, hitResult);
/* 332 */       if (actionResult.isAccepted()) {
/* 333 */         Criteria.ITEM_USED_ON_BLOCK.trigger(player, blockPos, itemStack);
/* 334 */         return actionResult;
/*     */       } 
/*     */       
/* 337 */       if (actionResult instanceof ActionResult.PassToDefaultBlockAction && hand == Hand.MAIN_HAND) {
/* 338 */         actionResult2 = blockState.onUse(world, player, hitResult);
/* 339 */         if (actionResult2.isAccepted()) {
/* 340 */           Criteria.DEFAULT_BLOCK_USE.trigger(player, blockPos);
/* 341 */           return actionResult2;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 346 */     if (stack.isEmpty() || player.getItemCooldownManager().isCoolingDown(stack))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 363 */       return (ActionResult)ActionResult.PASS; }  ItemUsageContext itemUsageContext = new ItemUsageContext(player, hand, hitResult); if (player.isInCreativeMode()) {
/*     */       int i = stack.getCount(); actionResult2 = stack.useOnBlock(itemUsageContext); stack.setCount(i);
/*     */     } else {
/*     */       actionResult2 = stack.useOnBlock(itemUsageContext);
/*     */     }  if (actionResult2.isAccepted())
/*     */       Criteria.ITEM_USED_ON_BLOCK.trigger(player, blockPos, itemStack); 
/* 369 */     return actionResult2; } public void setWorld(ServerWorld world) { this.world = world; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayerInteractionManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
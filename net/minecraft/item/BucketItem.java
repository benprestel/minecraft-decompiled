/*     */ package net.minecraft.item;
/*     */ 
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.FluidDrainable;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BucketItem
/*     */   extends Item implements FluidModificationItem {
/*     */   private final Fluid fluid;
/*     */   
/*     */   public BucketItem(Fluid fluid, Item.Settings settings) {
/*  36 */     super(settings);
/*  37 */     this.fluid = fluid;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*  42 */     ItemStack itemStack = user.getStackInHand(hand);
/*     */     
/*  44 */     BlockHitResult blockHitResult = raycast(world, user, (this.fluid == Fluids.EMPTY) ? RaycastContext.FluidHandling.SOURCE_ONLY : RaycastContext.FluidHandling.NONE);
/*     */     
/*  46 */     if (blockHitResult.getType() == HitResult.Type.MISS)
/*  47 */       return (ActionResult)ActionResult.PASS; 
/*  48 */     if (blockHitResult.getType() == HitResult.Type.BLOCK) {
/*     */ 
/*     */       
/*  51 */       BlockPos blockPos = blockHitResult.getBlockPos();
/*  52 */       Direction direction = blockHitResult.getSide();
/*  53 */       BlockPos blockPos2 = blockPos.offset(direction);
/*  54 */       if (!world.canEntityModifyAt((Entity)user, blockPos) || !user.canPlaceOn(blockPos2, direction, itemStack))
/*  55 */         return (ActionResult)ActionResult.FAIL; 
/*  56 */       if (this.fluid == Fluids.EMPTY) {
/*  57 */         BlockState blockState1 = world.getBlockState(blockPos);
/*  58 */         Block block = blockState1.getBlock(); if (block instanceof FluidDrainable) { FluidDrainable fluidDrainable = (FluidDrainable)block;
/*  59 */           ItemStack itemStack2 = fluidDrainable.tryDrainFluid((LivingEntity)user, (WorldAccess)world, blockPos, blockState1);
/*  60 */           if (!itemStack2.isEmpty()) {
/*  61 */             user.incrementStat(Stats.USED.getOrCreateStat(this));
/*  62 */             fluidDrainable.getBucketFillSound().ifPresent(sound -> playerEntity.playSound(sound, 1.0F, 1.0F));
/*  63 */             world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.FLUID_PICKUP, blockPos);
/*  64 */             ItemStack itemStack3 = ItemUsage.exchangeStack(itemStack, user, itemStack2);
/*  65 */             if (!world.isClient) {
/*  66 */               Criteria.FILLED_BUCKET.trigger((ServerPlayerEntity)user, itemStack2);
/*     */             }
/*     */             
/*  69 */             return (ActionResult)ActionResult.SUCCESS.withNewHandStack(itemStack3);
/*     */           }  }
/*     */ 
/*     */         
/*  73 */         return (ActionResult)ActionResult.FAIL;
/*     */       } 
/*  75 */       BlockState blockState = world.getBlockState(blockPos);
/*  76 */       BlockPos blockPos3 = (blockState.getBlock() instanceof net.minecraft.block.FluidFillable && this.fluid == Fluids.WATER) ? blockPos : blockPos2;
/*  77 */       if (placeFluid((LivingEntity)user, world, blockPos3, blockHitResult)) {
/*  78 */         onEmptied((LivingEntity)user, world, itemStack, blockPos3);
/*  79 */         if (user instanceof ServerPlayerEntity) {
/*  80 */           Criteria.PLACED_BLOCK.trigger((ServerPlayerEntity)user, blockPos3, itemStack);
/*     */         }
/*     */         
/*  83 */         user.incrementStat(Stats.USED.getOrCreateStat(this));
/*  84 */         ItemStack itemStack2 = ItemUsage.exchangeStack(itemStack, user, getEmptiedStack(itemStack, user));
/*  85 */         return (ActionResult)ActionResult.SUCCESS.withNewHandStack(itemStack2);
/*     */       } 
/*  87 */       return (ActionResult)ActionResult.FAIL;
/*     */     } 
/*     */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ItemStack getEmptiedStack(ItemStack stack, PlayerEntity player) {
/*  94 */     return !player.isInCreativeMode() ? new ItemStack(Items.BUCKET) : stack;
/*     */   }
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
/*     */   
/*     */   public void onEmptied(@Nullable LivingEntity user, World world, ItemStack stack, BlockPos pos) {}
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
/*     */   public boolean placeFluid(@Nullable LivingEntity user, World world, BlockPos pos, @Nullable BlockHitResult hitResult) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   4: astore #6
/*     */     //   6: aload #6
/*     */     //   8: instanceof net/minecraft/fluid/FlowableFluid
/*     */     //   11: ifeq -> 24
/*     */     //   14: aload #6
/*     */     //   16: checkcast net/minecraft/fluid/FlowableFluid
/*     */     //   19: astore #5
/*     */     //   21: goto -> 26
/*     */     //   24: iconst_0
/*     */     //   25: ireturn
/*     */     //   26: aload_2
/*     */     //   27: aload_3
/*     */     //   28: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   31: astore #6
/*     */     //   33: aload #6
/*     */     //   35: invokevirtual getBlock : ()Lnet/minecraft/block/Block;
/*     */     //   38: astore #7
/*     */     //   40: aload #6
/*     */     //   42: aload_0
/*     */     //   43: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   46: invokevirtual canBucketPlace : (Lnet/minecraft/fluid/Fluid;)Z
/*     */     //   49: istore #8
/*     */     //   51: aload #6
/*     */     //   53: invokevirtual isAir : ()Z
/*     */     //   56: ifne -> 98
/*     */     //   59: iload #8
/*     */     //   61: ifne -> 98
/*     */     //   64: aload #7
/*     */     //   66: instanceof net/minecraft/block/FluidFillable
/*     */     //   69: ifeq -> 102
/*     */     //   72: aload #7
/*     */     //   74: checkcast net/minecraft/block/FluidFillable
/*     */     //   77: astore #10
/*     */     //   79: aload #10
/*     */     //   81: aload_1
/*     */     //   82: aload_2
/*     */     //   83: aload_3
/*     */     //   84: aload #6
/*     */     //   86: aload_0
/*     */     //   87: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   90: invokeinterface canFillWithFluid : (Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/fluid/Fluid;)Z
/*     */     //   95: ifeq -> 102
/*     */     //   98: iconst_1
/*     */     //   99: goto -> 103
/*     */     //   102: iconst_0
/*     */     //   103: istore #9
/*     */     //   105: iload #9
/*     */     //   107: ifne -> 144
/*     */     //   110: aload #4
/*     */     //   112: ifnull -> 142
/*     */     //   115: aload_0
/*     */     //   116: aload_1
/*     */     //   117: aload_2
/*     */     //   118: aload #4
/*     */     //   120: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   123: aload #4
/*     */     //   125: invokevirtual getSide : ()Lnet/minecraft/util/math/Direction;
/*     */     //   128: invokevirtual offset : (Lnet/minecraft/util/math/Direction;)Lnet/minecraft/util/math/BlockPos;
/*     */     //   131: aconst_null
/*     */     //   132: invokevirtual placeFluid : (Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/hit/BlockHitResult;)Z
/*     */     //   135: ifeq -> 142
/*     */     //   138: iconst_1
/*     */     //   139: goto -> 143
/*     */     //   142: iconst_0
/*     */     //   143: ireturn
/*     */     //   144: aload_2
/*     */     //   145: invokevirtual getDimension : ()Lnet/minecraft/world/dimension/DimensionType;
/*     */     //   148: invokevirtual ultrawarm : ()Z
/*     */     //   151: ifeq -> 276
/*     */     //   154: aload_0
/*     */     //   155: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   158: getstatic net/minecraft/registry/tag/FluidTags.WATER : Lnet/minecraft/registry/tag/TagKey;
/*     */     //   161: invokevirtual isIn : (Lnet/minecraft/registry/tag/TagKey;)Z
/*     */     //   164: ifeq -> 276
/*     */     //   167: aload_3
/*     */     //   168: invokevirtual getX : ()I
/*     */     //   171: istore #10
/*     */     //   173: aload_3
/*     */     //   174: invokevirtual getY : ()I
/*     */     //   177: istore #11
/*     */     //   179: aload_3
/*     */     //   180: invokevirtual getZ : ()I
/*     */     //   183: istore #12
/*     */     //   185: aload_2
/*     */     //   186: aload_1
/*     */     //   187: aload_3
/*     */     //   188: getstatic net/minecraft/sound/SoundEvents.BLOCK_FIRE_EXTINGUISH : Lnet/minecraft/sound/SoundEvent;
/*     */     //   191: getstatic net/minecraft/sound/SoundCategory.BLOCKS : Lnet/minecraft/sound/SoundCategory;
/*     */     //   194: ldc_w 0.5
/*     */     //   197: ldc_w 2.6
/*     */     //   200: aload_2
/*     */     //   201: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   204: invokeinterface nextFloat : ()F
/*     */     //   209: aload_2
/*     */     //   210: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   213: invokeinterface nextFloat : ()F
/*     */     //   218: fsub
/*     */     //   219: ldc_w 0.8
/*     */     //   222: fmul
/*     */     //   223: fadd
/*     */     //   224: invokevirtual playSound : (Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FF)V
/*     */     //   227: iconst_0
/*     */     //   228: istore #13
/*     */     //   230: iload #13
/*     */     //   232: bipush #8
/*     */     //   234: if_icmpge -> 274
/*     */     //   237: aload_2
/*     */     //   238: getstatic net/minecraft/particle/ParticleTypes.LARGE_SMOKE : Lnet/minecraft/particle/SimpleParticleType;
/*     */     //   241: iload #10
/*     */     //   243: i2d
/*     */     //   244: invokestatic random : ()D
/*     */     //   247: dadd
/*     */     //   248: iload #11
/*     */     //   250: i2d
/*     */     //   251: invokestatic random : ()D
/*     */     //   254: dadd
/*     */     //   255: iload #12
/*     */     //   257: i2d
/*     */     //   258: invokestatic random : ()D
/*     */     //   261: dadd
/*     */     //   262: dconst_0
/*     */     //   263: dconst_0
/*     */     //   264: dconst_0
/*     */     //   265: invokevirtual addParticleClient : (Lnet/minecraft/particle/ParticleEffect;DDDDDD)V
/*     */     //   268: iinc #13, 1
/*     */     //   271: goto -> 230
/*     */     //   274: iconst_1
/*     */     //   275: ireturn
/*     */     //   276: aload #7
/*     */     //   278: instanceof net/minecraft/block/FluidFillable
/*     */     //   281: ifeq -> 328
/*     */     //   284: aload #7
/*     */     //   286: checkcast net/minecraft/block/FluidFillable
/*     */     //   289: astore #10
/*     */     //   291: aload_0
/*     */     //   292: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   295: getstatic net/minecraft/fluid/Fluids.WATER : Lnet/minecraft/fluid/FlowableFluid;
/*     */     //   298: if_acmpne -> 328
/*     */     //   301: aload #10
/*     */     //   303: aload_2
/*     */     //   304: aload_3
/*     */     //   305: aload #6
/*     */     //   307: aload #5
/*     */     //   309: iconst_0
/*     */     //   310: invokevirtual getStill : (Z)Lnet/minecraft/fluid/FluidState;
/*     */     //   313: invokeinterface tryFillWithFluid : (Lnet/minecraft/world/WorldAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/fluid/FluidState;)Z
/*     */     //   318: pop
/*     */     //   319: aload_0
/*     */     //   320: aload_1
/*     */     //   321: aload_2
/*     */     //   322: aload_3
/*     */     //   323: invokevirtual playEmptyingSound : (Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/WorldAccess;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   326: iconst_1
/*     */     //   327: ireturn
/*     */     //   328: aload_2
/*     */     //   329: getfield isClient : Z
/*     */     //   332: ifne -> 355
/*     */     //   335: iload #8
/*     */     //   337: ifeq -> 355
/*     */     //   340: aload #6
/*     */     //   342: invokevirtual isLiquid : ()Z
/*     */     //   345: ifne -> 355
/*     */     //   348: aload_2
/*     */     //   349: aload_3
/*     */     //   350: iconst_1
/*     */     //   351: invokevirtual breakBlock : (Lnet/minecraft/util/math/BlockPos;Z)Z
/*     */     //   354: pop
/*     */     //   355: aload_2
/*     */     //   356: aload_3
/*     */     //   357: aload_0
/*     */     //   358: getfield fluid : Lnet/minecraft/fluid/Fluid;
/*     */     //   361: invokevirtual getDefaultState : ()Lnet/minecraft/fluid/FluidState;
/*     */     //   364: invokevirtual getBlockState : ()Lnet/minecraft/block/BlockState;
/*     */     //   367: bipush #11
/*     */     //   369: invokevirtual setBlockState : (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;I)Z
/*     */     //   372: ifne -> 386
/*     */     //   375: aload #6
/*     */     //   377: invokevirtual getFluidState : ()Lnet/minecraft/fluid/FluidState;
/*     */     //   380: invokevirtual isStill : ()Z
/*     */     //   383: ifeq -> 395
/*     */     //   386: aload_0
/*     */     //   387: aload_1
/*     */     //   388: aload_2
/*     */     //   389: aload_3
/*     */     //   390: invokevirtual playEmptyingSound : (Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/WorldAccess;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   393: iconst_1
/*     */     //   394: ireturn
/*     */     //   395: iconst_0
/*     */     //   396: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #103	-> 0
/*     */     //   #104	-> 24
/*     */     //   #106	-> 26
/*     */     //   #107	-> 33
/*     */     //   #108	-> 40
/*     */     //   #109	-> 51
/*     */     //   #109	-> 53
/*     */     //   #109	-> 72
/*     */     //   #112	-> 105
/*     */     //   #113	-> 110
/*     */     //   #114	-> 144
/*     */     //   #115	-> 167
/*     */     //   #116	-> 173
/*     */     //   #117	-> 179
/*     */     //   #118	-> 185
/*     */     //   #122	-> 227
/*     */     //   #123	-> 237
/*     */     //   #122	-> 268
/*     */     //   #126	-> 274
/*     */     //   #127	-> 276
/*     */     //   #128	-> 301
/*     */     //   #129	-> 319
/*     */     //   #130	-> 326
/*     */     //   #132	-> 328
/*     */     //   #133	-> 348
/*     */     //   #136	-> 355
/*     */     //   #139	-> 386
/*     */     //   #140	-> 393
/*     */     //   #137	-> 395
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	397	0	this	Lnet/minecraft/item/BucketItem;
/*     */     //   0	397	1	user	Lnet/minecraft/entity/LivingEntity;
/*     */     //   0	397	2	world	Lnet/minecraft/world/World;
/*     */     //   0	397	3	pos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   0	397	4	hitResult	Lnet/minecraft/util/hit/BlockHitResult;
/*     */     //   21	3	5	flowableFluid	Lnet/minecraft/fluid/FlowableFluid;
/*     */     //   26	371	5	flowableFluid	Lnet/minecraft/fluid/FlowableFluid;
/*     */     //   33	364	6	blockState	Lnet/minecraft/block/BlockState;
/*     */     //   40	357	7	block	Lnet/minecraft/block/Block;
/*     */     //   51	346	8	bl	Z
/*     */     //   79	19	10	fluidFillable	Lnet/minecraft/block/FluidFillable;
/*     */     //   105	292	9	bl2	Z
/*     */     //   173	103	10	i	I
/*     */     //   179	97	11	j	I
/*     */     //   185	91	12	k	I
/*     */     //   230	44	13	l	I
/*     */     //   291	37	10	fluidFillable	Lnet/minecraft/block/FluidFillable;
/*     */   }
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
/*     */   protected void playEmptyingSound(@Nullable LivingEntity user, WorldAccess world, BlockPos pos) {
/* 147 */     SoundEvent soundEvent = this.fluid.isIn(FluidTags.LAVA) ? SoundEvents.ITEM_BUCKET_EMPTY_LAVA : SoundEvents.ITEM_BUCKET_EMPTY;
/* 148 */     world.playSound((Entity)user, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 149 */     world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.FLUID_PLACE, pos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BucketItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
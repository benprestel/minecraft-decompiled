/*     */ package net.minecraft.item;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockRenderType;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.BrushableBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BrushableBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Arm;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class BrushItem extends Item {
/*     */   public static final int ANIMATION_DURATION = 10;
/*     */   private static final int MAX_BRUSH_TIME = 200;
/*     */   
/*     */   public BrushItem(Item.Settings settings) {
/*  34 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  39 */     PlayerEntity playerEntity = context.getPlayer();
/*  40 */     if (playerEntity != null && getHitResult(playerEntity).getType() == HitResult.Type.BLOCK) {
/*  41 */       playerEntity.setCurrentHand(context.getHand());
/*     */     }
/*     */     
/*  44 */     return (ActionResult)ActionResult.CONSUME;
/*     */   }
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/*  49 */     return UseAction.BRUSH;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/*  54 */     return 200;
/*     */   }
/*     */   
/*     */   public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
/*     */     PlayerEntity playerEntity;
/*  59 */     if (remainingUseTicks >= 0 && user instanceof PlayerEntity) { playerEntity = (PlayerEntity)user;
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
/*     */        }
/*     */     
/*     */     else
/*     */     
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
/*  92 */       user.stopUsingItem(); return; }  HitResult hitResult = getHitResult(playerEntity); if (hitResult instanceof BlockHitResult) { BlockHitResult blockHitResult = (BlockHitResult)hitResult; if (hitResult.getType() == HitResult.Type.BLOCK) { int i = getMaxUseTime(stack, user) - remainingUseTicks + 1; boolean bl = (i % 10 == 5); if (bl) { SoundEvent soundEvent; BlockPos blockPos = blockHitResult.getBlockPos(); BlockState blockState = world.getBlockState(blockPos); Arm arm = (user.getActiveHand() == Hand.MAIN_HAND) ? playerEntity.getMainArm() : playerEntity.getMainArm().getOpposite(); if (blockState.hasBlockBreakParticles() && blockState.getRenderType() != BlockRenderType.INVISIBLE)
/*     */             addDustParticles(world, blockHitResult, blockState, user.getRotationVec(0.0F), arm);  Block block = blockState.getBlock(); if (block instanceof BrushableBlock) { BrushableBlock brushableBlock = (BrushableBlock)block; soundEvent = brushableBlock.getBrushingSound(); } else { soundEvent = SoundEvents.ITEM_BRUSH_BRUSHING_GENERIC; }  world.playSound((Entity)playerEntity, blockPos, soundEvent, SoundCategory.BLOCKS); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; BlockEntity blockEntity = world.getBlockEntity(blockPos); if (blockEntity instanceof BrushableBlockEntity) { BrushableBlockEntity brushableBlockEntity = (BrushableBlockEntity)blockEntity; boolean bl2 = brushableBlockEntity.brush(world.getTime(), serverWorld, (LivingEntity)playerEntity, blockHitResult.getSide(), stack); if (bl2) { EquipmentSlot equipmentSlot = stack.equals(playerEntity.getEquippedStack(EquipmentSlot.OFFHAND)) ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND; stack.damage(1, (LivingEntity)playerEntity, equipmentSlot); }  }  }
/*     */            }
/*     */          return; }
/*     */        }
/*  97 */      user.stopUsingItem(); } private HitResult getHitResult(PlayerEntity user) { return ProjectileUtil.getCollision((Entity)user, EntityPredicates.CAN_HIT, user.getBlockInteractionRange()); }
/*     */ 
/*     */   
/*     */   private void addDustParticles(World world, BlockHitResult hitResult, BlockState state, Vec3d userRotation, Arm arm) {
/* 101 */     double d = 3.0D;
/* 102 */     int i = (arm == Arm.RIGHT) ? 1 : -1;
/* 103 */     int j = world.getRandom().nextBetweenExclusive(7, 12);
/* 104 */     BlockStateParticleEffect blockStateParticleEffect = new BlockStateParticleEffect(ParticleTypes.BLOCK, state);
/* 105 */     Direction direction = hitResult.getSide();
/* 106 */     DustParticlesOffset dustParticlesOffset = DustParticlesOffset.fromSide(userRotation, direction);
/* 107 */     Vec3d vec3d = hitResult.getPos();
/*     */     
/* 109 */     for (int k = 0; k < j; k++)
/* 110 */       world.addParticleClient((ParticleEffect)blockStateParticleEffect, vec3d.x - (
/*     */           
/* 112 */           (direction == Direction.WEST) ? 1.0E-6F : 0.0F), vec3d.y, vec3d.z - (
/*     */           
/* 114 */           (direction == Direction.NORTH) ? 1.0E-6F : 0.0F), dustParticlesOffset
/* 115 */           .xd() * i * 3.0D * world.getRandom().nextDouble(), 0.0D, dustParticlesOffset
/*     */           
/* 117 */           .zd() * i * 3.0D * world.getRandom().nextDouble()); 
/*     */   }
/*     */   private static final class DustParticlesOffset extends Record { private final double xd; private final double yd; private final double zd; private static final double field_42685 = 1.0D; private static final double field_42686 = 0.1D;
/*     */     private DustParticlesOffset(double d, double e, double f) {
/*     */       this.xd = d;
/*     */       this.yd = e;
/*     */       this.zd = f;
/*     */     }
/*     */     
/*     */     public static DustParticlesOffset fromSide(Vec3d userRotation, Direction side) {
/* 127 */       double d = 0.0D;
/*     */       
/* 129 */       switch (BrushItem.null.field_42684[side.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 134 */         new DustParticlesOffset(0.1D, 0.0D, 1.0D);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public double xd() {
/*     */       return this.xd;
/*     */     }
/*     */     
/*     */     public double yd() {
/*     */       return this.yd;
/*     */     }
/*     */     
/*     */     public double zd() {
/*     */       return this.zd;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BrushItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
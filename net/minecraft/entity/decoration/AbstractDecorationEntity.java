/*     */ package net.minecraft.entity.decoration;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AbstractRedstoneGateBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ 
/*     */ public abstract class AbstractDecorationEntity extends BlockAttachedEntity {
/*     */   protected static final Predicate<Entity> PREDICATE;
/*  26 */   private static final TrackedData<Direction> FACING = DataTracker.registerData(AbstractDecorationEntity.class, TrackedDataHandlerRegistry.FACING); private static final Direction DEFAULT_FACING = Direction.SOUTH; static { PREDICATE = (entity -> entity instanceof AbstractDecorationEntity); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractDecorationEntity(EntityType<? extends AbstractDecorationEntity> entityType, World world) {
/*  31 */     super((EntityType)entityType, world);
/*     */   }
/*     */   
/*     */   protected AbstractDecorationEntity(EntityType<? extends AbstractDecorationEntity> type, World world, BlockPos pos) {
/*  35 */     this(type, world);
/*  36 */     this.attachedBlockPos = pos;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  41 */     builder.add(FACING, DEFAULT_FACING);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  46 */     super.onTrackedDataSet(data);
/*  47 */     if (data.equals(FACING)) {
/*  48 */       setFacing(getHorizontalFacing());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction getHorizontalFacing() {
/*  54 */     return (Direction)this.dataTracker.get(FACING);
/*     */   }
/*     */   
/*     */   protected void setFacingInternal(Direction facing) {
/*  58 */     this.dataTracker.set(FACING, facing);
/*     */   }
/*     */   
/*     */   protected void setFacing(Direction facing) {
/*  62 */     Objects.requireNonNull(facing);
/*  63 */     Validate.isTrue(facing.getAxis().isHorizontal());
/*  64 */     setFacingInternal(facing);
/*  65 */     setYaw((facing.getHorizontalQuarterTurns() * 90));
/*  66 */     this.lastYaw = getYaw();
/*  67 */     updateAttachmentPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateAttachmentPosition() {
/*  72 */     if (getHorizontalFacing() == null)
/*  73 */       return;  Box box = calculateBoundingBox(this.attachedBlockPos, getHorizontalFacing());
/*  74 */     Vec3d vec3d = box.getCenter();
/*  75 */     setPos(vec3d.x, vec3d.y, vec3d.z);
/*  76 */     setBoundingBox(box);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canStayAttached() {
/*  84 */     if (!getWorld().isSpaceEmpty(this)) {
/*  85 */       return false;
/*     */     }
/*  87 */     boolean bl = BlockPos.stream(getAttachmentBox()).allMatch(pos -> {
/*     */           BlockState blockState = getWorld().getBlockState(pos);
/*  89 */           return (blockState.isSolid() || AbstractRedstoneGateBlock.isRedstoneGate(blockState));
/*     */         });
/*  91 */     return !bl ? false : getWorld().getOtherEntities(this, getBoundingBox(), PREDICATE).isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box getAttachmentBox() {
/*  96 */     return getBoundingBox().offset(getHorizontalFacing().getUnitVector().mul(-0.5F)).contract(1.0E-7D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemEntity dropStack(ServerWorld world, ItemStack stack, float yOffset) {
/* 104 */     ItemEntity itemEntity = new ItemEntity(getWorld(), getX() + (getHorizontalFacing().getOffsetX() * 0.15F), getY() + yOffset, getZ() + (getHorizontalFacing().getOffsetZ() * 0.15F), stack);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     itemEntity.setToDefaultPickupDelay();
/* 111 */     getWorld().spawnEntity((Entity)itemEntity);
/* 112 */     return itemEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public float applyRotation(BlockRotation rotation) {
/* 117 */     Direction direction = getHorizontalFacing();
/* 118 */     if (direction.getAxis() != Direction.Axis.Y) {
/* 119 */       switch (null.field_7101[rotation.ordinal()]) {
/*     */         case 1:
/* 121 */           direction = direction.getOpposite();
/*     */           break;
/*     */         case 2:
/* 124 */           direction = direction.rotateYCounterclockwise();
/*     */           break;
/*     */         case 3:
/* 127 */           direction = direction.rotateYClockwise();
/*     */           break;
/*     */       } 
/* 130 */       setFacing(direction);
/*     */     } 
/*     */     
/* 133 */     float f = MathHelper.wrapDegrees(getYaw());
/*     */     
/* 135 */     switch (null.field_7101[rotation.ordinal()]) { case 1: case 2: case 3:  }  return 
/*     */ 
/*     */ 
/*     */       
/* 139 */       f;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float applyMirror(BlockMirror mirror) {
/* 145 */     return applyRotation(mirror.getRotation(getHorizontalFacing()));
/*     */   }
/*     */   
/*     */   protected abstract Box calculateBoundingBox(BlockPos paramBlockPos, Direction paramDirection);
/*     */   
/*     */   public abstract void onPlace();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\AbstractDecorationEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
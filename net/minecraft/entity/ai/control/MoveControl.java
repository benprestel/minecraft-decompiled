/*     */ package net.minecraft.entity.ai.control;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ 
/*     */ public class MoveControl implements Control {
/*     */   public static final float field_30197 = 5.0E-4F;
/*     */   public static final float REACHED_DESTINATION_DISTANCE_SQUARED = 2.5000003E-7F;
/*     */   protected static final int field_30199 = 90;
/*     */   protected final MobEntity entity;
/*     */   protected double targetX;
/*     */   protected double targetY;
/*     */   protected double targetZ;
/*     */   protected double speed;
/*     */   protected float forwardMovement;
/*     */   protected float sidewaysMovement;
/*     */   protected State state;
/*     */   
/*     */   public MoveControl(MobEntity entity) {
/*  29 */     this.state = State.WAIT; this.entity = entity;
/*     */   }
/*     */   
/*     */   public boolean isMoving() {
/*  33 */     return (this.state == State.MOVE_TO);
/*     */   }
/*     */   
/*     */   public double getSpeed() {
/*  37 */     return this.speed;
/*     */   }
/*     */   
/*     */   public void moveTo(double x, double y, double z, double speed) {
/*  41 */     this.targetX = x;
/*  42 */     this.targetY = y;
/*  43 */     this.targetZ = z;
/*  44 */     this.speed = speed;
/*  45 */     if (this.state != State.JUMPING) {
/*  46 */       this.state = State.MOVE_TO;
/*     */     }
/*     */   }
/*     */   
/*     */   public void strafeTo(float forward, float sideways) {
/*  51 */     this.state = State.STRAFE;
/*  52 */     this.forwardMovement = forward;
/*  53 */     this.sidewaysMovement = sideways;
/*  54 */     this.speed = 0.25D;
/*     */   }
/*     */   
/*     */   public void tick() {
/*  58 */     if (this.state == State.STRAFE) {
/*  59 */       float f = (float)this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
/*  60 */       float g = (float)this.speed * f;
/*  61 */       float h = this.forwardMovement;
/*  62 */       float i = this.sidewaysMovement;
/*  63 */       float j = MathHelper.sqrt(h * h + i * i);
/*  64 */       if (j < 1.0F) {
/*  65 */         j = 1.0F;
/*     */       }
/*     */       
/*  68 */       j = g / j;
/*  69 */       h *= j;
/*  70 */       i *= j;
/*  71 */       float k = MathHelper.sin(this.entity.getYaw() * 0.017453292F);
/*  72 */       float l = MathHelper.cos(this.entity.getYaw() * 0.017453292F);
/*  73 */       float m = h * l - i * k;
/*  74 */       float n = i * l + h * k;
/*  75 */       if (!isPosWalkable(m, n)) {
/*  76 */         this.forwardMovement = 1.0F;
/*  77 */         this.sidewaysMovement = 0.0F;
/*     */       } 
/*     */       
/*  80 */       this.entity.setMovementSpeed(g);
/*  81 */       this.entity.setForwardSpeed(this.forwardMovement);
/*  82 */       this.entity.setSidewaysSpeed(this.sidewaysMovement);
/*  83 */       this.state = State.WAIT;
/*  84 */     } else if (this.state == State.MOVE_TO) {
/*  85 */       this.state = State.WAIT;
/*  86 */       double d = this.targetX - this.entity.getX();
/*  87 */       double e = this.targetZ - this.entity.getZ();
/*  88 */       double o = this.targetY - this.entity.getY();
/*  89 */       double p = d * d + o * o + e * e;
/*  90 */       if (p < 2.500000277905201E-7D) {
/*  91 */         this.entity.setForwardSpeed(0.0F);
/*     */         
/*     */         return;
/*     */       } 
/*  95 */       float n = (float)(MathHelper.atan2(e, d) * 57.2957763671875D) - 90.0F;
/*  96 */       this.entity.setYaw(wrapDegrees(this.entity.getYaw(), n, 90.0F));
/*  97 */       this.entity.setMovementSpeed((float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
/*  98 */       BlockPos blockPos = this.entity.getBlockPos();
/*  99 */       BlockState blockState = this.entity.getWorld().getBlockState(blockPos);
/* 100 */       VoxelShape voxelShape = blockState.getCollisionShape((BlockView)this.entity.getWorld(), blockPos);
/* 101 */       if ((o > this.entity.getStepHeight() && d * d + e * e < Math.max(1.0F, this.entity.getWidth())) || (
/* 102 */         !voxelShape.isEmpty() && this.entity.getY() < voxelShape.getMax(Direction.Axis.Y) + blockPos.getY() && !blockState.isIn(BlockTags.DOORS) && !blockState.isIn(BlockTags.FENCES))) {
/*     */ 
/*     */ 
/*     */         
/* 106 */         this.entity.getJumpControl().setActive();
/* 107 */         this.state = State.JUMPING;
/*     */       } 
/* 109 */     } else if (this.state == State.JUMPING) {
/* 110 */       this.entity.setMovementSpeed((float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
/* 111 */       if (this.entity.isOnGround() || (this.entity.isInFluid() && this.entity.shouldSwimInFluids())) {
/* 112 */         this.state = State.WAIT;
/*     */       }
/*     */     } else {
/* 115 */       this.entity.setForwardSpeed(0.0F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isPosWalkable(float x, float z) {
/* 120 */     EntityNavigation entityNavigation = this.entity.getNavigation();
/* 121 */     if (entityNavigation != null) {
/* 122 */       PathNodeMaker pathNodeMaker = entityNavigation.getNodeMaker();
/* 123 */       if (pathNodeMaker != null && pathNodeMaker.getDefaultNodeType(this.entity, BlockPos.ofFloored(this.entity.getX() + x, this.entity.getBlockY(), this.entity.getZ() + z)) != PathNodeType.WALKABLE)
/*     */       {
/*     */         
/* 126 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 130 */     return true;
/*     */   }
/*     */   
/*     */   protected float wrapDegrees(float from, float to, float max) {
/* 134 */     float f = MathHelper.wrapDegrees(to - from);
/* 135 */     if (f > max) {
/* 136 */       f = max;
/*     */     }
/*     */     
/* 139 */     if (f < -max) {
/* 140 */       f = -max;
/*     */     }
/*     */     
/* 143 */     float g = from + f;
/* 144 */     if (g < 0.0F) {
/* 145 */       g += 360.0F;
/* 146 */     } else if (g > 360.0F) {
/* 147 */       g -= 360.0F;
/*     */     } 
/*     */     
/* 150 */     return g;
/*     */   }
/*     */   
/*     */   public double getTargetX() {
/* 154 */     return this.targetX;
/*     */   }
/*     */   
/*     */   public double getTargetY() {
/* 158 */     return this.targetY;
/*     */   }
/*     */   
/*     */   public double getTargetZ() {
/* 162 */     return this.targetZ;
/*     */   }
/*     */   
/*     */   public void setWaiting() {
/* 166 */     this.state = State.WAIT;
/* 167 */   } protected enum State { WAIT, MOVE_TO, STRAFE, JUMPING; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\MoveControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
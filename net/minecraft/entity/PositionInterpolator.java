/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PositionInterpolator {
/*     */   public static final int DEFAULT_INTERPOLATION_DURATION = 3;
/*     */   private final Entity entity;
/*     */   private int lerpDuration;
/*     */   private final Data data;
/*     */   @Nullable
/*     */   private Vec3d lastPos;
/*     */   @Nullable
/*     */   private Vec2f lastRotation;
/*     */   @Nullable
/*     */   private final Consumer<PositionInterpolator> callback;
/*     */   
/*     */   public PositionInterpolator(Entity entity) {
/*  22 */     this(entity, 3, null);
/*     */   }
/*     */   
/*     */   public PositionInterpolator(Entity entity, int lerpDuration) {
/*  26 */     this(entity, lerpDuration, null);
/*     */   }
/*     */   
/*     */   public PositionInterpolator(Entity entity, @Nullable Consumer<PositionInterpolator> callback) {
/*  30 */     this(entity, 3, callback);
/*     */   }
/*     */   
/*     */   public PositionInterpolator(Entity entity, int lerpDuration, @Nullable Consumer<PositionInterpolator> callback) {
/*  34 */     this.data = new Data(0, Vec3d.ZERO, 0.0F, 0.0F); this.lerpDuration = lerpDuration;
/*  35 */     this.entity = entity;
/*  36 */     this.callback = callback;
/*     */   }
/*     */   
/*     */   public Vec3d getLerpedPos() {
/*  40 */     return (this.data.step > 0) ? this.data.pos : this.entity.getPos();
/*     */   }
/*     */   
/*     */   public float getLerpedYaw() {
/*  44 */     return (this.data.step > 0) ? this.data.yaw : this.entity.getYaw();
/*     */   }
/*     */   
/*     */   public float getLerpedPitch() {
/*  48 */     return (this.data.step > 0) ? this.data.pitch : this.entity.getPitch();
/*     */   }
/*     */   
/*     */   public void refreshPositionAndAngles(Vec3d pow, float yaw, float pitch) {
/*  52 */     if (this.lerpDuration == 0) {
/*  53 */       this.entity.refreshPositionAndAngles(pow, yaw, pitch);
/*  54 */       clear(); return;
/*     */     } 
/*  56 */     this.data.step = this.lerpDuration;
/*  57 */     this.data.pos = pow;
/*  58 */     this.data.yaw = yaw;
/*  59 */     this.data.pitch = pitch;
/*  60 */     this.lastPos = this.entity.getPos();
/*  61 */     this.lastRotation = new Vec2f(this.entity.getPitch(), this.entity.getYaw());
/*  62 */     if (this.callback != null) {
/*  63 */       this.callback.accept(this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInterpolating() {
/*  69 */     return (this.data.step > 0);
/*     */   }
/*     */   
/*     */   public void setLerpDuration(int lerpDuration) {
/*  73 */     this.lerpDuration = lerpDuration;
/*     */   }
/*     */   
/*     */   public void tick() {
/*  77 */     if (!isInterpolating()) {
/*  78 */       clear(); return;
/*     */     } 
/*  80 */     double d = 1.0D / this.data.step;
/*  81 */     if (this.lastPos != null) {
/*  82 */       Vec3d vec3d = this.entity.getPos().subtract(this.lastPos);
/*  83 */       if (this.entity.getWorld().isSpaceEmpty(this.entity, this.entity.calculateDefaultBoundingBox(this.data.pos.add(vec3d)))) {
/*  84 */         this.data.addPos(vec3d);
/*     */       }
/*     */     } 
/*     */     
/*  88 */     if (this.lastRotation != null) {
/*  89 */       float f = this.entity.getYaw() - this.lastRotation.y;
/*  90 */       float g = this.entity.getPitch() - this.lastRotation.x;
/*  91 */       this.data.addRotation(f, g);
/*     */     } 
/*     */     
/*  94 */     double e = MathHelper.lerp(d, this.entity.getX(), this.data.pos.x);
/*  95 */     double h = MathHelper.lerp(d, this.entity.getY(), this.data.pos.y);
/*  96 */     double i = MathHelper.lerp(d, this.entity.getZ(), this.data.pos.z);
/*  97 */     Vec3d vec3d2 = new Vec3d(e, h, i);
/*  98 */     float j = (float)MathHelper.lerpAngleDegrees(d, this.entity.getYaw(), this.data.yaw);
/*  99 */     float k = (float)MathHelper.lerp(d, this.entity.getPitch(), this.data.pitch);
/* 100 */     this.entity.setPosition(vec3d2);
/* 101 */     this.entity.setRotation(j, k);
/* 102 */     this.data.tick();
/* 103 */     this.lastPos = vec3d2;
/* 104 */     this.lastRotation = new Vec2f(this.entity.getPitch(), this.entity.getYaw());
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 109 */     this.data.step = 0;
/* 110 */     this.lastPos = null;
/* 111 */     this.lastRotation = null;
/*     */   }
/*     */   
/*     */   private static class Data {
/*     */     protected int step;
/*     */     Vec3d pos;
/*     */     float yaw;
/*     */     float pitch;
/*     */     
/*     */     Data(int step, Vec3d pos, float yaw, float pitch) {
/* 121 */       this.step = step;
/* 122 */       this.pos = pos;
/* 123 */       this.yaw = yaw;
/* 124 */       this.pitch = pitch;
/*     */     }
/*     */     
/*     */     public void tick() {
/* 128 */       this.step--;
/*     */     }
/*     */     
/*     */     public void addPos(Vec3d pos) {
/* 132 */       this.pos = this.pos.add(pos);
/*     */     }
/*     */     
/*     */     public void addRotation(float yaw, float pitch) {
/* 136 */       this.yaw += yaw;
/* 137 */       this.pitch += pitch;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\PositionInterpolator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
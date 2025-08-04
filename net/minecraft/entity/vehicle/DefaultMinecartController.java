/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.AbstractRailBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PoweredRailBlock;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DefaultMinecartController extends MinecartController {
/*     */   private static final double field_52547 = 0.01D;
/*     */   private static final double field_54466 = 0.2D;
/*     */   private static final double field_54467 = 0.4D;
/*     */   private static final double field_54468 = 0.4D;
/*     */   private final PositionInterpolator interpolator;
/*     */   private Vec3d velocity;
/*     */   
/*     */   public DefaultMinecartController(AbstractMinecartEntity abstractMinecartEntity) {
/*  36 */     super(abstractMinecartEntity); this.velocity = Vec3d.ZERO;
/*  37 */     this.interpolator = new PositionInterpolator(abstractMinecartEntity, this::onLerp);
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionInterpolator getInterpolator() {
/*  42 */     return this.interpolator;
/*     */   }
/*     */   
/*     */   public void onLerp(PositionInterpolator interpolator) {
/*  46 */     setVelocity(this.velocity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLerpTargetVelocity(double x, double y, double z) {
/*  51 */     this.velocity = new Vec3d(x, y, z);
/*  52 */     setVelocity(this.velocity);
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     ServerWorld serverWorld;
/*  57 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world;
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
/*     */ 
/*     */       
/*  93 */       if (this.interpolator.isInterpolating())
/*  94 */       { this.interpolator.tick(); }
/*     */       else
/*  96 */       { this.minecart.refreshPosition();
/*  97 */         setPitch(getPitch() % 360.0F);
/*  98 */         setYaw(getYaw() % 360.0F); }  return; }
/*     */      this.minecart.applyGravity(); BlockPos blockPos = this.minecart.getRailOrMinecartPos(); BlockState blockState = getWorld().getBlockState(blockPos); boolean bl = AbstractRailBlock.isRail(blockState); this.minecart.setOnRail(bl); if (bl) { moveOnRail(serverWorld); if (blockState.isOf(Blocks.ACTIVATOR_RAIL))
/*     */         this.minecart.onActivatorRail(blockPos.getX(), blockPos.getY(), blockPos.getZ(), ((Boolean)blockState.get((Property)PoweredRailBlock.POWERED)).booleanValue());  }
/*     */     else { this.minecart.moveOffRail(serverWorld); }
/*     */      this.minecart.tickBlockCollision(); setPitch(0.0F); double d = this.minecart.lastX - getX(); double e = this.minecart.lastZ - getZ(); if (d * d + e * e > 0.001D) { setYaw((float)(MathHelper.atan2(e, d) * 180.0D / Math.PI)); if (this.minecart.isYawFlipped())
/*     */         setYaw(getYaw() + 180.0F);  }
/*     */      double f = MathHelper.wrapDegrees(getYaw() - this.minecart.lastYaw); if (f < -170.0D || f >= 170.0D) { setYaw(getYaw() + 180.0F); this.minecart.setYawFlipped(!this.minecart.isYawFlipped()); }
/* 105 */      setPitch(getPitch() % 360.0F); setYaw(getYaw() % 360.0F); handleCollision(); } public void moveOnRail(ServerWorld world) { Vec3d vec3d3; double r; BlockPos blockPos = this.minecart.getRailOrMinecartPos();
/* 106 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 107 */     this.minecart.onLanding();
/* 108 */     double d = this.minecart.getX();
/* 109 */     double e = this.minecart.getY();
/* 110 */     double f = this.minecart.getZ();
/* 111 */     Vec3d vec3d = snapPositionToRail(d, e, f);
/* 112 */     e = blockPos.getY();
/* 113 */     boolean bl = false;
/* 114 */     boolean bl2 = false;
/* 115 */     if (blockState.isOf(Blocks.POWERED_RAIL)) {
/* 116 */       bl = ((Boolean)blockState.get((Property)PoweredRailBlock.POWERED)).booleanValue();
/* 117 */       bl2 = !bl;
/*     */     } 
/*     */     
/* 120 */     double g = 0.0078125D;
/* 121 */     if (this.minecart.isTouchingWater()) {
/* 122 */       g *= 0.2D;
/*     */     }
/*     */     
/* 125 */     Vec3d vec3d2 = getVelocity();
/* 126 */     RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 127 */     switch (null.field_7682[railShape.ordinal()]) {
/*     */       case 1:
/* 129 */         setVelocity(vec3d2.add(-g, 0.0D, 0.0D));
/* 130 */         e++;
/*     */         break;
/*     */       case 2:
/* 133 */         setVelocity(vec3d2.add(g, 0.0D, 0.0D));
/* 134 */         e++;
/*     */         break;
/*     */       case 3:
/* 137 */         setVelocity(vec3d2.add(0.0D, 0.0D, g));
/* 138 */         e++;
/*     */         break;
/*     */       case 4:
/* 141 */         setVelocity(vec3d2.add(0.0D, 0.0D, -g));
/* 142 */         e++;
/*     */         break;
/*     */     } 
/* 145 */     vec3d2 = getVelocity();
/* 146 */     Pair<Vec3i, Vec3i> pair = AbstractMinecartEntity.getAdjacentRailPositionsByShape(railShape);
/* 147 */     Vec3i vec3i = (Vec3i)pair.getFirst();
/* 148 */     Vec3i vec3i2 = (Vec3i)pair.getSecond();
/* 149 */     double h = (vec3i2.getX() - vec3i.getX());
/* 150 */     double i = (vec3i2.getZ() - vec3i.getZ());
/* 151 */     double j = Math.sqrt(h * h + i * i);
/* 152 */     double k = vec3d2.x * h + vec3d2.z * i;
/* 153 */     if (k < 0.0D) {
/* 154 */       h = -h;
/* 155 */       i = -i;
/*     */     } 
/*     */     
/* 158 */     double l = Math.min(2.0D, vec3d2.horizontalLength());
/* 159 */     vec3d2 = new Vec3d(l * h / j, vec3d2.y, l * i / j);
/* 160 */     setVelocity(vec3d2);
/* 161 */     Entity entity = this.minecart.getFirstPassenger();
/*     */     
/* 163 */     Entity entity1 = this.minecart.getFirstPassenger(); if (entity1 instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity1;
/* 164 */       vec3d3 = serverPlayerEntity.getInputVelocityForMinecart(); }
/*     */     else
/* 166 */     { vec3d3 = Vec3d.ZERO; }
/*     */ 
/*     */     
/* 169 */     if (entity instanceof net.minecraft.entity.player.PlayerEntity && vec3d3.lengthSquared() > 0.0D) {
/* 170 */       Vec3d vec3d4 = vec3d3.normalize();
/* 171 */       double m = getVelocity().horizontalLengthSquared();
/* 172 */       if (vec3d4.lengthSquared() > 0.0D && m < 0.01D) {
/* 173 */         setVelocity(getVelocity().add(vec3d3.x * 0.001D, 0.0D, vec3d3.z * 0.001D));
/* 174 */         bl2 = false;
/*     */       } 
/*     */     } 
/*     */     
/* 178 */     if (bl2) {
/* 179 */       double d1 = getVelocity().horizontalLength();
/* 180 */       if (d1 < 0.03D) {
/* 181 */         setVelocity(Vec3d.ZERO);
/*     */       } else {
/* 183 */         setVelocity(getVelocity().multiply(0.5D, 0.0D, 0.5D));
/*     */       } 
/*     */     } 
/*     */     
/* 187 */     double n = blockPos.getX() + 0.5D + vec3i.getX() * 0.5D;
/* 188 */     double o = blockPos.getZ() + 0.5D + vec3i.getZ() * 0.5D;
/* 189 */     double p = blockPos.getX() + 0.5D + vec3i2.getX() * 0.5D;
/* 190 */     double q = blockPos.getZ() + 0.5D + vec3i2.getZ() * 0.5D;
/* 191 */     h = p - n;
/* 192 */     i = q - o;
/*     */     
/* 194 */     if (h == 0.0D) {
/* 195 */       r = f - blockPos.getZ();
/* 196 */     } else if (i == 0.0D) {
/* 197 */       r = d - blockPos.getX();
/*     */     } else {
/* 199 */       double d1 = d - n;
/* 200 */       double d2 = f - o;
/* 201 */       r = (d1 * h + d2 * i) * 2.0D;
/*     */     } 
/*     */     
/* 204 */     d = n + h * r;
/* 205 */     f = o + i * r;
/* 206 */     setPos(d, e, f);
/* 207 */     double s = this.minecart.hasPassengers() ? 0.75D : 1.0D;
/* 208 */     double t = this.minecart.getMaxSpeed(world);
/* 209 */     vec3d2 = getVelocity();
/* 210 */     this.minecart.move(MovementType.SELF, new Vec3d(MathHelper.clamp(s * vec3d2.x, -t, t), 0.0D, MathHelper.clamp(s * vec3d2.z, -t, t)));
/* 211 */     if (vec3i.getY() != 0 && MathHelper.floor(this.minecart.getX()) - blockPos.getX() == vec3i.getX() && MathHelper.floor(this.minecart.getZ()) - blockPos.getZ() == vec3i.getZ()) {
/*     */ 
/*     */       
/* 214 */       setPos(this.minecart.getX(), this.minecart.getY() + vec3i.getY(), this.minecart.getZ());
/* 215 */     } else if (vec3i2.getY() != 0 && MathHelper.floor(this.minecart.getX()) - blockPos.getX() == vec3i2.getX() && MathHelper.floor(this.minecart.getZ()) - blockPos.getZ() == vec3i2.getZ()) {
/*     */ 
/*     */       
/* 218 */       setPos(this.minecart.getX(), this.minecart.getY() + vec3i2.getY(), this.minecart.getZ());
/*     */     } 
/*     */     
/* 221 */     setVelocity(this.minecart.applySlowdown(getVelocity()));
/* 222 */     Vec3d vec3d5 = snapPositionToRail(this.minecart.getX(), this.minecart.getY(), this.minecart.getZ());
/* 223 */     if (vec3d5 != null && vec3d != null) {
/* 224 */       double u = (vec3d.y - vec3d5.y) * 0.05D;
/* 225 */       Vec3d vec3d6 = getVelocity();
/* 226 */       double v = vec3d6.horizontalLength();
/* 227 */       if (v > 0.0D) {
/* 228 */         setVelocity(vec3d6.multiply((v + u) / v, 1.0D, (v + u) / v));
/*     */       }
/*     */       
/* 231 */       setPos(this.minecart.getX(), vec3d5.y, this.minecart.getZ());
/*     */     } 
/*     */     
/* 234 */     int w = MathHelper.floor(this.minecart.getX());
/* 235 */     int x = MathHelper.floor(this.minecart.getZ());
/* 236 */     if (w != blockPos.getX() || x != blockPos.getZ()) {
/* 237 */       Vec3d vec3d6 = getVelocity();
/* 238 */       double v = vec3d6.horizontalLength();
/* 239 */       setVelocity(v * (w - blockPos.getX()), vec3d6.y, v * (x - blockPos.getZ()));
/*     */     } 
/*     */     
/* 242 */     if (bl) {
/* 243 */       Vec3d vec3d6 = getVelocity();
/* 244 */       double v = vec3d6.horizontalLength();
/* 245 */       if (v > 0.01D) {
/* 246 */         double y = 0.06D;
/* 247 */         setVelocity(vec3d6.add(vec3d6.x / v * 0.06D, 0.0D, vec3d6.z / v * 0.06D));
/*     */       } else {
/* 249 */         Vec3d vec3d7 = getVelocity();
/* 250 */         double z = vec3d7.x;
/* 251 */         double aa = vec3d7.z;
/* 252 */         if (railShape == RailShape.EAST_WEST) {
/* 253 */           if (this.minecart.willHitBlockAt(blockPos.west())) {
/* 254 */             z = 0.02D;
/* 255 */           } else if (this.minecart.willHitBlockAt(blockPos.east())) {
/* 256 */             z = -0.02D;
/*     */           }
/*     */         
/* 259 */         } else if (railShape == RailShape.NORTH_SOUTH) {
/*     */ 
/*     */ 
/*     */           
/* 263 */           if (this.minecart.willHitBlockAt(blockPos.north())) {
/* 264 */             aa = 0.02D;
/* 265 */           } else if (this.minecart.willHitBlockAt(blockPos.south())) {
/* 266 */             aa = -0.02D;
/*     */           } 
/*     */         } else {
/*     */           return;
/* 270 */         }  setVelocity(z, vec3d7.y, aa);
/*     */       } 
/*     */     }  }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d simulateMovement(double x, double y, double z, double movement) {
/* 277 */     int i = MathHelper.floor(x);
/* 278 */     int j = MathHelper.floor(y);
/* 279 */     int k = MathHelper.floor(z);
/* 280 */     if (getWorld().getBlockState(new BlockPos(i, j - 1, k)).isIn(BlockTags.RAILS)) {
/* 281 */       j--;
/*     */     }
/*     */     
/* 284 */     BlockState blockState = getWorld().getBlockState(new BlockPos(i, j, k));
/* 285 */     if (AbstractRailBlock.isRail(blockState)) {
/* 286 */       RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 287 */       y = j;
/* 288 */       if (railShape.isAscending()) {
/* 289 */         y = (j + 1);
/*     */       }
/*     */       
/* 292 */       Pair<Vec3i, Vec3i> pair = AbstractMinecartEntity.getAdjacentRailPositionsByShape(railShape);
/* 293 */       Vec3i vec3i = (Vec3i)pair.getFirst();
/* 294 */       Vec3i vec3i2 = (Vec3i)pair.getSecond();
/* 295 */       double d = (vec3i2.getX() - vec3i.getX());
/* 296 */       double e = (vec3i2.getZ() - vec3i.getZ());
/* 297 */       double f = Math.sqrt(d * d + e * e);
/* 298 */       d /= f;
/* 299 */       e /= f;
/* 300 */       x += d * movement;
/* 301 */       z += e * movement;
/* 302 */       if (vec3i.getY() != 0 && MathHelper.floor(x) - i == vec3i.getX() && MathHelper.floor(z) - k == vec3i.getZ()) {
/* 303 */         y += vec3i.getY();
/* 304 */       } else if (vec3i2.getY() != 0 && MathHelper.floor(x) - i == vec3i2.getX() && MathHelper.floor(z) - k == vec3i2.getZ()) {
/* 305 */         y += vec3i2.getY();
/*     */       } 
/*     */       
/* 308 */       return snapPositionToRail(x, y, z);
/*     */     } 
/* 310 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d snapPositionToRail(double x, double y, double z) {
/* 316 */     int i = MathHelper.floor(x);
/* 317 */     int j = MathHelper.floor(y);
/* 318 */     int k = MathHelper.floor(z);
/* 319 */     if (getWorld().getBlockState(new BlockPos(i, j - 1, k)).isIn(BlockTags.RAILS)) {
/* 320 */       j--;
/*     */     }
/*     */     
/* 323 */     BlockState blockState = getWorld().getBlockState(new BlockPos(i, j, k));
/* 324 */     if (AbstractRailBlock.isRail(blockState)) {
/* 325 */       double p; RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 326 */       Pair<Vec3i, Vec3i> pair = AbstractMinecartEntity.getAdjacentRailPositionsByShape(railShape);
/* 327 */       Vec3i vec3i = (Vec3i)pair.getFirst();
/* 328 */       Vec3i vec3i2 = (Vec3i)pair.getSecond();
/* 329 */       double d = i + 0.5D + vec3i.getX() * 0.5D;
/* 330 */       double e = j + 0.0625D + vec3i.getY() * 0.5D;
/* 331 */       double f = k + 0.5D + vec3i.getZ() * 0.5D;
/* 332 */       double g = i + 0.5D + vec3i2.getX() * 0.5D;
/* 333 */       double h = j + 0.0625D + vec3i2.getY() * 0.5D;
/* 334 */       double l = k + 0.5D + vec3i2.getZ() * 0.5D;
/* 335 */       double m = g - d;
/* 336 */       double n = (h - e) * 2.0D;
/* 337 */       double o = l - f;
/*     */       
/* 339 */       if (m == 0.0D) {
/* 340 */         p = z - k;
/* 341 */       } else if (o == 0.0D) {
/* 342 */         p = x - i;
/*     */       } else {
/* 344 */         double q = x - d;
/* 345 */         double r = z - f;
/* 346 */         p = (q * m + r * o) * 2.0D;
/*     */       } 
/*     */       
/* 349 */       x = d + m * p;
/* 350 */       y = e + n * p;
/* 351 */       z = f + o * p;
/* 352 */       if (n < 0.0D) {
/* 353 */         y++;
/* 354 */       } else if (n > 0.0D) {
/* 355 */         y += 0.5D;
/*     */       } 
/*     */       
/* 358 */       return new Vec3d(x, y, z);
/*     */     } 
/* 360 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double moveAlongTrack(BlockPos blockPos, RailShape railShape, double remainingMovement) {
/* 366 */     return 0.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleCollision() {
/* 371 */     Box box = this.minecart.getBoundingBox().expand(0.20000000298023224D, 0.0D, 0.20000000298023224D);
/* 372 */     if (this.minecart.isRideable() && getVelocity().horizontalLengthSquared() >= 0.01D) {
/* 373 */       List<Entity> list = getWorld().getOtherEntities(this.minecart, box, EntityPredicates.canBePushedBy(this.minecart));
/* 374 */       if (!list.isEmpty())
/* 375 */         for (Entity entity : list) {
/* 376 */           if (entity instanceof net.minecraft.entity.player.PlayerEntity || entity instanceof net.minecraft.entity.passive.IronGolemEntity || entity instanceof AbstractMinecartEntity || this.minecart.hasPassengers() || entity.hasVehicle()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 383 */             entity.pushAwayFrom(this.minecart); continue;
/*     */           } 
/*     */           entity.startRiding(this.minecart);
/*     */         }  
/*     */     } else {
/* 388 */       for (Entity entity2 : getWorld().getOtherEntities(this.minecart, box)) {
/* 389 */         if (!this.minecart.hasPassenger(entity2) && entity2.isPushable() && entity2 instanceof AbstractMinecartEntity) {
/* 390 */           entity2.pushAwayFrom(this.minecart);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 395 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction getHorizontalFacing() {
/* 400 */     return this.minecart.isYawFlipped() ? this.minecart.getHorizontalFacing().getOpposite().rotateYClockwise() : this.minecart.getHorizontalFacing().rotateYClockwise();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d limitSpeed(Vec3d velocity) {
/* 407 */     if (Double.isNaN(velocity.x) || Double.isNaN(velocity.y) || Double.isNaN(velocity.z))
/*     */     {
/* 409 */       return Vec3d.ZERO; } 
/*     */     return new Vec3d(MathHelper.clamp(velocity.x, -0.4D, 0.4D), velocity.y, MathHelper.clamp(velocity.z, -0.4D, 0.4D));
/*     */   }
/*     */   
/*     */   public double getMaxSpeed(ServerWorld world) {
/* 414 */     return this.minecart.isTouchingWater() ? 0.2D : 0.4D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getSpeedRetention() {
/* 419 */     return this.minecart.hasPassengers() ? 0.997D : 0.96D;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\DefaultMinecartController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
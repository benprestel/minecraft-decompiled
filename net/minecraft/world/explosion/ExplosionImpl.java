/*     */ package net.minecraft.world.explosion;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExplosionImpl
/*     */   implements Explosion
/*     */ {
/*     */   private static final ExplosionBehavior DEFAULT_BEHAVIOR = new ExplosionBehavior();
/*     */   private static final int field_52618 = 16;
/*     */   private static final float field_52619 = 2.0F;
/*     */   private final boolean createFire;
/*     */   private final Explosion.DestructionType destructionType;
/*     */   private final ServerWorld world;
/*     */   private final Vec3d pos;
/*     */   @Nullable
/*     */   private final Entity entity;
/*     */   private final float power;
/*     */   private final DamageSource damageSource;
/*     */   private final ExplosionBehavior behavior;
/*     */   private final Map<PlayerEntity, Vec3d> knockbackByPlayer;
/*     */   
/*     */   public ExplosionImpl(ServerWorld world, @Nullable Entity entity, @Nullable DamageSource damageSource, @Nullable ExplosionBehavior behavior, Vec3d pos, float power, boolean createFire, Explosion.DestructionType destructionType) {
/*  63 */     this.knockbackByPlayer = new HashMap<>(); this.world = world;
/*  64 */     this.entity = entity;
/*  65 */     this.power = power;
/*  66 */     this.pos = pos;
/*  67 */     this.createFire = createFire;
/*  68 */     this.destructionType = destructionType;
/*  69 */     this.damageSource = (damageSource == null) ? world.getDamageSources().explosion(this) : damageSource;
/*  70 */     this.behavior = (behavior == null) ? makeBehavior(entity) : behavior;
/*     */   }
/*     */   
/*     */   private ExplosionBehavior makeBehavior(@Nullable Entity entity) {
/*  74 */     return (entity == null) ? DEFAULT_BEHAVIOR : new EntityExplosionBehavior(entity);
/*     */   }
/*     */   
/*     */   public static float calculateReceivedDamage(Vec3d pos, Entity entity) {
/*  78 */     Box box = entity.getBoundingBox();
/*  79 */     double d = 1.0D / ((box.maxX - box.minX) * 2.0D + 1.0D);
/*  80 */     double e = 1.0D / ((box.maxY - box.minY) * 2.0D + 1.0D);
/*  81 */     double f = 1.0D / ((box.maxZ - box.minZ) * 2.0D + 1.0D);
/*  82 */     double g = (1.0D - Math.floor(1.0D / d) * d) / 2.0D;
/*  83 */     double h = (1.0D - Math.floor(1.0D / f) * f) / 2.0D;
/*  84 */     if (d < 0.0D || e < 0.0D || f < 0.0D)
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       return 0.0F; }  int i = 0; int j = 0; double k; for (k = 0.0D; k <= 1.0D; k += d) { double l; for (l = 0.0D; l <= 1.0D; l += e) {
/*     */         double m; for (m = 0.0D; m <= 1.0D; m += f) {
/*     */           double n = MathHelper.lerp(k, box.minX, box.maxX); double o = MathHelper.lerp(l, box.minY, box.maxY); double p = MathHelper.lerp(m, box.minZ, box.maxZ); Vec3d vec3d = new Vec3d(n + g, o, p + h); if (entity.getWorld().raycast(new RaycastContext(vec3d, pos, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, entity)).getType() == HitResult.Type.MISS)
/*     */             i++;  j++;
/*     */         } 
/*     */       }  }
/* 113 */      return i / j; } public float getPower() { return this.power; }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d getPosition() {
/* 118 */     return this.pos;
/*     */   }
/*     */   
/*     */   private List<BlockPos> getBlocksToDestroy() {
/* 122 */     Set<BlockPos> set = new HashSet<>();
/* 123 */     int i = 16;
/*     */     
/* 125 */     for (int j = 0; j < 16; j++) {
/* 126 */       for (int k = 0; k < 16; k++) {
/* 127 */         for (int l = 0; l < 16; l++) {
/* 128 */           if (j == 0 || j == 15 || k == 0 || k == 15 || l == 0 || l == 15) {
/* 129 */             double d = (j / 15.0F * 2.0F - 1.0F);
/* 130 */             double e = (k / 15.0F * 2.0F - 1.0F);
/* 131 */             double f = (l / 15.0F * 2.0F - 1.0F);
/* 132 */             double g = Math.sqrt(d * d + e * e + f * f);
/* 133 */             d /= g;
/* 134 */             e /= g;
/* 135 */             f /= g;
/* 136 */             float h = this.power * (0.7F + this.world.random.nextFloat() * 0.6F);
/* 137 */             double m = this.pos.x;
/* 138 */             double n = this.pos.y;
/* 139 */             double o = this.pos.z;
/*     */             
/* 141 */             for (float p = 0.3F; h > 0.0F; h -= 0.22500001F) {
/* 142 */               BlockPos blockPos = BlockPos.ofFloored(m, n, o);
/* 143 */               BlockState blockState = this.world.getBlockState(blockPos);
/* 144 */               FluidState fluidState = this.world.getFluidState(blockPos);
/* 145 */               if (!this.world.isInBuildLimit(blockPos)) {
/*     */                 break;
/*     */               }
/*     */               
/* 149 */               Optional<Float> optional = this.behavior.getBlastResistance(this, (BlockView)this.world, blockPos, blockState, fluidState);
/* 150 */               if (optional.isPresent()) {
/* 151 */                 h -= (((Float)optional.get()).floatValue() + 0.3F) * 0.3F;
/*     */               }
/*     */               
/* 154 */               if (h > 0.0F && this.behavior.canDestroyBlock(this, (BlockView)this.world, blockPos, blockState, h)) {
/* 155 */                 set.add(blockPos);
/*     */               }
/*     */               
/* 158 */               m += d * 0.30000001192092896D;
/* 159 */               n += e * 0.30000001192092896D;
/* 160 */               o += f * 0.30000001192092896D;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     return (List<BlockPos>)new ObjectArrayList(set);
/*     */   }
/*     */   
/*     */   private void damageEntities() {
/* 171 */     float f = this.power * 2.0F;
/* 172 */     int i = MathHelper.floor(this.pos.x - f - 1.0D);
/* 173 */     int j = MathHelper.floor(this.pos.x + f + 1.0D);
/* 174 */     int k = MathHelper.floor(this.pos.y - f - 1.0D);
/* 175 */     int l = MathHelper.floor(this.pos.y + f + 1.0D);
/* 176 */     int m = MathHelper.floor(this.pos.z - f - 1.0D);
/* 177 */     int n = MathHelper.floor(this.pos.z + f + 1.0D);
/*     */     
/* 179 */     List<Entity> list = this.world.getOtherEntities(this.entity, new Box(i, k, m, j, l, n)); for (Entity entity : list) {
/* 180 */       if (entity.isImmuneToExplosion(this))
/* 181 */         continue;  double d = Math.sqrt(entity.squaredDistanceTo(this.pos)) / f;
/* 182 */       if (d <= 1.0D) {
/* 183 */         double s, e = entity.getX() - this.pos.x;
/* 184 */         double g = ((entity instanceof net.minecraft.entity.TntEntity) ? entity.getY() : entity.getEyeY()) - this.pos.y;
/* 185 */         double h = entity.getZ() - this.pos.z;
/* 186 */         double o = Math.sqrt(e * e + g * g + h * h);
/* 187 */         if (o == 0.0D)
/* 188 */           continue;  e /= o;
/* 189 */         g /= o;
/* 190 */         h /= o;
/* 191 */         boolean bl = this.behavior.shouldDamage(this, entity);
/* 192 */         float p = this.behavior.getKnockbackModifier(entity);
/* 193 */         float q = (bl || p != 0.0F) ? calculateReceivedDamage(this.pos, entity) : 0.0F;
/* 194 */         if (bl) {
/* 195 */           entity.damage(this.world, this.damageSource, this.behavior.calculateDamage(this, entity, q));
/*     */         }
/*     */         
/* 198 */         double r = (1.0D - d) * q * p;
/*     */         
/* 200 */         if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 201 */           s = r * (1.0D - livingEntity.getAttributeValue(EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE)); }
/*     */         else
/* 203 */         { s = r; }
/*     */ 
/*     */         
/* 206 */         e *= s;
/* 207 */         g *= s;
/* 208 */         h *= s;
/* 209 */         Vec3d vec3d = new Vec3d(e, g, h);
/* 210 */         entity.addVelocity(vec3d);
/* 211 */         if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (!playerEntity.isSpectator() && (!playerEntity.isCreative() || !(playerEntity.getAbilities()).flying)) {
/* 212 */             this.knockbackByPlayer.put(playerEntity, vec3d);
/*     */           } }
/*     */         
/* 215 */         entity.onExplodedBy(this.entity);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void destroyBlocks(List<BlockPos> positions) {
/* 223 */     List<DroppedItem> list = new ArrayList<>();
/* 224 */     Util.shuffle(positions, this.world.random);
/*     */     
/* 226 */     for (BlockPos blockPos : positions) {
/* 227 */       this.world.getBlockState(blockPos).onExploded(this.world, blockPos, this, (item, pos) -> addDroppedItem(list, item, pos));
/*     */     }
/*     */     
/* 230 */     for (DroppedItem droppedItem : list) {
/* 231 */       Block.dropStack((World)this.world, droppedItem.pos, droppedItem.item);
/*     */     }
/*     */   }
/*     */   
/*     */   private void createFire(List<BlockPos> positions) {
/* 236 */     for (BlockPos blockPos : positions) {
/* 237 */       if (this.world.random.nextInt(3) == 0 && this.world.getBlockState(blockPos).isAir() && this.world.getBlockState(blockPos.down()).isOpaqueFullCube()) {
/* 238 */         this.world.setBlockState(blockPos, AbstractFireBlock.getState((BlockView)this.world, blockPos));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void explode() {
/* 244 */     this.world.emitGameEvent(this.entity, (RegistryEntry)GameEvent.EXPLODE, this.pos);
/* 245 */     List<BlockPos> list = getBlocksToDestroy();
/* 246 */     damageEntities();
/* 247 */     if (shouldDestroyBlocks()) {
/* 248 */       Profiler profiler = Profilers.get();
/* 249 */       profiler.push("explosion_blocks");
/* 250 */       destroyBlocks(list);
/* 251 */       profiler.pop();
/*     */     } 
/*     */     
/* 254 */     if (this.createFire) {
/* 255 */       createFire(list);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void addDroppedItem(List<DroppedItem> droppedItemsOut, ItemStack item, BlockPos pos) {
/* 260 */     for (DroppedItem droppedItem : droppedItemsOut) {
/* 261 */       droppedItem.merge(item);
/* 262 */       if (item.isEmpty()) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 267 */     droppedItemsOut.add(new DroppedItem(pos, item));
/*     */   }
/*     */   
/*     */   private boolean shouldDestroyBlocks() {
/* 271 */     return (this.destructionType != Explosion.DestructionType.KEEP);
/*     */   }
/*     */   
/*     */   public Map<PlayerEntity, Vec3d> getKnockbackByPlayer() {
/* 275 */     return this.knockbackByPlayer;
/*     */   }
/*     */ 
/*     */   
/*     */   public ServerWorld getWorld() {
/* 280 */     return this.world;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getCausingEntity() {
/* 286 */     return Explosion.getCausingEntity(this.entity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity getEntity() {
/* 292 */     return this.entity;
/*     */   }
/*     */   
/*     */   public DamageSource getDamageSource() {
/* 296 */     return this.damageSource;
/*     */   }
/*     */ 
/*     */   
/*     */   public Explosion.DestructionType getDestructionType() {
/* 301 */     return this.destructionType;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTriggerBlocks() {
/* 306 */     if (this.destructionType != Explosion.DestructionType.TRIGGER_BLOCK) {
/* 307 */       return false;
/*     */     }
/* 309 */     if (this.entity != null && this.entity.getType() == EntityType.BREEZE_WIND_CHARGE)
/* 310 */       return this.world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING); 
/* 311 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean preservesDecorativeEntities() {
/* 317 */     boolean bl = this.world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING);
/* 318 */     boolean bl2 = (this.entity == null || (this.entity.getType() != EntityType.BREEZE_WIND_CHARGE && this.entity.getType() != EntityType.WIND_CHARGE));
/* 319 */     return bl ? bl2 : ((this.destructionType.destroysBlocks() && bl2));
/*     */   }
/*     */ 
/*     */   
/*     */   private static class DroppedItem
/*     */   {
/*     */     final BlockPos pos;
/*     */     
/*     */     ItemStack item;
/*     */ 
/*     */     
/*     */     DroppedItem(BlockPos pos, ItemStack item) {
/* 331 */       this.pos = pos;
/* 332 */       this.item = item;
/*     */     }
/*     */     
/*     */     public void merge(ItemStack other) {
/* 336 */       if (ItemEntity.canMerge(this.item, other))
/* 337 */         this.item = ItemEntity.merge(this.item, other, 16); 
/*     */     } } public boolean isSmall() {
/* 339 */     return (this.power < 2.0F || !shouldDestroyBlocks());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\ExplosionImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
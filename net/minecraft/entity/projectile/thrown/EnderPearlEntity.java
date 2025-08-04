/*     */ package net.minecraft.entity.projectile.thrown;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.EndermiteEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EnderPearlEntity extends ThrownItemEntity {
/*     */   private long chunkTicketExpiryTicks;
/*     */   
/*     */   public EnderPearlEntity(EntityType<? extends EnderPearlEntity> entityType, World world) {
/*  35 */     super((EntityType)entityType, world); this.chunkTicketExpiryTicks = 0L;
/*     */   }
/*     */   
/*     */   public EnderPearlEntity(World world, LivingEntity owner, ItemStack stack) {
/*  39 */     super(EntityType.ENDER_PEARL, owner, world, stack); this.chunkTicketExpiryTicks = 0L;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Item getDefaultItem() {
/*  44 */     return Items.ENDER_PEARL;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setOwner(@Nullable LazyEntityReference<Entity> owner) {
/*  49 */     removeFromOwner();
/*  50 */     super.setOwner(owner);
/*  51 */     addToOwner();
/*     */   }
/*     */   
/*     */   private void removeFromOwner() {
/*  55 */     Entity entity = getOwner(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  56 */       serverPlayerEntity.removeEnderPearl(this); }
/*     */   
/*     */   }
/*     */   
/*     */   private void addToOwner() {
/*  61 */     Entity entity = getOwner(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  62 */       serverPlayerEntity.addEnderPearl(this); }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getOwner() {
/*     */     ServerWorld serverWorld;
/*  69 */     if (this.owner != null) { World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; }
/*     */       else
/*  71 */       { return super.getOwner(); }  } else { return super.getOwner(); }
/*     */     
/*     */     return (Entity)this.owner.resolve(uuid -> resolveOwner(serverWorld, uuid), Entity.class);
/*     */   } @Nullable
/*     */   private static Entity resolveOwner(ServerWorld world, UUID uuid) {
/*  76 */     Entity entity = world.getEntity(uuid);
/*  77 */     if (entity != null) {
/*  78 */       return entity;
/*     */     }
/*  80 */     for (ServerWorld serverWorld : world.getServer().getWorlds()) {
/*  81 */       if (serverWorld == world)
/*  82 */         continue;  entity = serverWorld.getEntity(uuid);
/*  83 */       if (entity != null) {
/*  84 */         return entity;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  89 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/*  95 */     super.onEntityHit(entityHitResult);
/*  96 */     entityHitResult.getEntity().serverDamage(getDamageSources().thrown((Entity)this, getOwner()), 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/* 101 */     super.onCollision(hitResult);
/*     */     
/* 103 */     for (int i = 0; i < 32; i++) {
/* 104 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.PORTAL, getX(), getY() + this.random.nextDouble() * 2.0D, getZ(), this.random.nextGaussian(), 0.0D, this.random.nextGaussian());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isRemoved()) {
/* 111 */         Entity entity = getOwner();
/* 112 */         if (entity == null || !canTeleportEntityTo(entity, (World)serverWorld))
/*     */         
/*     */         { 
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
/* 150 */           discard(); return; }  Vec3d vec3d = getLastRenderPos(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (serverPlayerEntity.networkHandler.isConnectionOpen()) { if (this.random.nextFloat() < 0.05F && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING)) { EndermiteEntity endermiteEntity = (EndermiteEntity)EntityType.ENDERMITE.create((World)serverWorld, SpawnReason.TRIGGERED); if (endermiteEntity != null) { endermiteEntity.refreshPositionAndAngles(entity.getX(), entity.getY(), entity.getZ(), entity.getYaw(), entity.getPitch()); serverWorld.spawnEntity((Entity)endermiteEntity); }  }  if (hasPortalCooldown())
/*     */               entity.resetPortalCooldown();  ServerPlayerEntity serverPlayerEntity2 = serverPlayerEntity.teleportTo(new TeleportTarget(serverWorld, vec3d, Vec3d.ZERO, 0.0F, 0.0F, PositionFlag.combine(new Set[] { PositionFlag.ROT, PositionFlag.DELTA }, ), TeleportTarget.NO_OP)); if (serverPlayerEntity2 != null) { serverPlayerEntity2.onLanding(); serverPlayerEntity2.clearCurrentExplosion(); serverPlayerEntity2.damage(serverPlayerEntity.getWorld(), getDamageSources().enderPearl(), 5.0F); }  playTeleportSound((World)serverWorld, vec3d); }  }
/*     */         else { Entity entity2 = entity.teleportTo(new TeleportTarget(serverWorld, vec3d, entity.getVelocity(), entity.getYaw(), entity.getPitch(), TeleportTarget.NO_OP)); if (entity2 != null)
/*     */             entity2.onLanding();  playTeleportSound((World)serverWorld, vec3d); }
/*     */          discard(); return;
/*     */       }  }
/* 156 */      } private static boolean canTeleportEntityTo(Entity entity, World world) { if (entity.getWorld().getRegistryKey() == world.getRegistryKey()) {
/* 157 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; return (livingEntity.isAlive() && !livingEntity.isSleeping()); }  return entity.isAlive();
/*     */     } 
/* 159 */     return entity.canUsePortals(true); }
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
/*     */   public void tick() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual getPos : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   4: invokevirtual getX : ()D
/*     */     //   7: invokestatic getSectionCoordFloored : (D)I
/*     */     //   10: istore_1
/*     */     //   11: aload_0
/*     */     //   12: invokevirtual getPos : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   15: invokevirtual getZ : ()D
/*     */     //   18: invokestatic getSectionCoordFloored : (D)I
/*     */     //   21: istore_2
/*     */     //   22: aload_0
/*     */     //   23: invokevirtual getOwner : ()Lnet/minecraft/entity/Entity;
/*     */     //   26: astore_3
/*     */     //   27: aload_3
/*     */     //   28: instanceof net/minecraft/server/network/ServerPlayerEntity
/*     */     //   31: ifeq -> 71
/*     */     //   34: aload_3
/*     */     //   35: checkcast net/minecraft/server/network/ServerPlayerEntity
/*     */     //   38: astore #4
/*     */     //   40: aload_3
/*     */     //   41: invokevirtual isAlive : ()Z
/*     */     //   44: ifne -> 71
/*     */     //   47: aload #4
/*     */     //   49: invokevirtual getWorld : ()Lnet/minecraft/server/world/ServerWorld;
/*     */     //   52: invokevirtual getGameRules : ()Lnet/minecraft/world/GameRules;
/*     */     //   55: getstatic net/minecraft/world/GameRules.ENDER_PEARLS_VANISH_ON_DEATH : Lnet/minecraft/world/GameRules$Key;
/*     */     //   58: invokevirtual getBoolean : (Lnet/minecraft/world/GameRules$Key;)Z
/*     */     //   61: ifeq -> 71
/*     */     //   64: aload_0
/*     */     //   65: invokevirtual discard : ()V
/*     */     //   68: goto -> 75
/*     */     //   71: aload_0
/*     */     //   72: invokespecial tick : ()V
/*     */     //   75: aload_0
/*     */     //   76: invokevirtual isAlive : ()Z
/*     */     //   79: ifne -> 83
/*     */     //   82: return
/*     */     //   83: aload_0
/*     */     //   84: invokevirtual getPos : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   87: invokestatic ofFloored : (Lnet/minecraft/util/math/Position;)Lnet/minecraft/util/math/BlockPos;
/*     */     //   90: astore #4
/*     */     //   92: aload_0
/*     */     //   93: dup
/*     */     //   94: getfield chunkTicketExpiryTicks : J
/*     */     //   97: lconst_1
/*     */     //   98: lsub
/*     */     //   99: dup2_x1
/*     */     //   100: putfield chunkTicketExpiryTicks : J
/*     */     //   103: lconst_0
/*     */     //   104: lcmp
/*     */     //   105: ifle -> 132
/*     */     //   108: iload_1
/*     */     //   109: aload #4
/*     */     //   111: invokevirtual getX : ()I
/*     */     //   114: invokestatic getSectionCoord : (I)I
/*     */     //   117: if_icmpne -> 132
/*     */     //   120: iload_2
/*     */     //   121: aload #4
/*     */     //   123: invokevirtual getZ : ()I
/*     */     //   126: invokestatic getSectionCoord : (I)I
/*     */     //   129: if_icmpeq -> 155
/*     */     //   132: aload_3
/*     */     //   133: instanceof net/minecraft/server/network/ServerPlayerEntity
/*     */     //   136: ifeq -> 155
/*     */     //   139: aload_3
/*     */     //   140: checkcast net/minecraft/server/network/ServerPlayerEntity
/*     */     //   143: astore #5
/*     */     //   145: aload_0
/*     */     //   146: aload #5
/*     */     //   148: aload_0
/*     */     //   149: invokevirtual handleThrownEnderPearl : (Lnet/minecraft/entity/projectile/thrown/EnderPearlEntity;)J
/*     */     //   152: putfield chunkTicketExpiryTicks : J
/*     */     //   155: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #165	-> 0
/*     */     //   #166	-> 11
/*     */     //   #167	-> 22
/*     */     //   #168	-> 27
/*     */     //   #171	-> 64
/*     */     //   #173	-> 71
/*     */     //   #176	-> 75
/*     */     //   #183	-> 82
/*     */     //   #177	-> 83
/*     */     //   #178	-> 92
/*     */     //   #178	-> 123
/*     */     //   #179	-> 132
/*     */     //   #180	-> 145
/*     */     //   #183	-> 155
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	156	0	this	Lnet/minecraft/entity/projectile/thrown/EnderPearlEntity;
/*     */     //   11	145	1	i	I
/*     */     //   22	134	2	j	I
/*     */     //   27	129	3	entity	Lnet/minecraft/entity/Entity;
/*     */     //   40	31	4	serverPlayerEntity	Lnet/minecraft/server/network/ServerPlayerEntity;
/*     */     //   92	64	4	blockPos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   145	10	5	serverPlayerEntity2	Lnet/minecraft/server/network/ServerPlayerEntity;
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
/*     */   private void playTeleportSound(World world, Vec3d pos) {
/* 186 */     world.playSound(null, pos.x, pos.y, pos.z, SoundEvents.ENTITY_PLAYER_TELEPORT, SoundCategory.PLAYERS);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 192 */     Entity entity = super.teleportTo(teleportTarget);
/* 193 */     if (entity != null) {
/* 194 */       entity.addPortalChunkTicketAt(BlockPos.ofFloored((Position)entity.getPos()));
/*     */     }
/*     */     
/* 197 */     return entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTeleportBetween(World from, World to) {
/* 202 */     if (from.getRegistryKey() == World.END && to.getRegistryKey() == World.OVERWORLD) { Entity entity = getOwner(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 203 */         return (super.canTeleportBetween(from, to) && serverPlayerEntity.seenCredits); }  }
/* 204 */      return super.canTeleportBetween(from, to);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockCollision(BlockState state) {
/* 209 */     super.onBlockCollision(state);
/* 210 */     if (state.isOf(Blocks.END_GATEWAY)) { Entity entity = getOwner(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 211 */         serverPlayerEntity.onBlockCollision(state); }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   public void onRemove(Entity.RemovalReason reason) {
/* 217 */     if (reason != Entity.RemovalReason.UNLOADED_WITH_PLAYER) {
/* 218 */       removeFromOwner();
/*     */     }
/*     */     
/* 221 */     super.onRemove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/* 226 */     Entity.applyBubbleColumnSurfaceEffects((Entity)this, drag, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnCollision(boolean drag) {
/* 231 */     Entity.applyBubbleColumnEffects((Entity)this, drag);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\EnderPearlEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ProjectileItem;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class OminousItemSpawnerEntity
/*     */   extends Entity {
/*     */   private static final int MIN_SPAWN_ITEM_AFTER_TICKS = 60;
/*     */   private static final int MAX_SPAWN_ITEM_AFTER_TICKS = 120;
/*     */   private static final String SPAWN_ITEM_AFTER_TICKS_NBT_KEY = "spawn_item_after_ticks";
/*     */   
/*     */   public OminousItemSpawnerEntity(EntityType<? extends OminousItemSpawnerEntity> entityType, World world) {
/*  33 */     super(entityType, world);
/*  34 */     this.noClip = true;
/*     */   }
/*     */   private static final String ITEM_NBT_KEY = "item"; private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(OminousItemSpawnerEntity.class, TrackedDataHandlerRegistry.ITEM_STACK); public static final int field_50128 = 36; private long spawnItemAfterTicks;
/*     */   public static OminousItemSpawnerEntity create(World world, ItemStack stack) {
/*  38 */     OminousItemSpawnerEntity ominousItemSpawnerEntity = new OminousItemSpawnerEntity(EntityType.OMINOUS_ITEM_SPAWNER, world);
/*  39 */     ominousItemSpawnerEntity.spawnItemAfterTicks = world.random.nextBetween(60, 120);
/*  40 */     ominousItemSpawnerEntity.setItem(stack);
/*  41 */     return ominousItemSpawnerEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  46 */     super.tick();
/*  47 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  48 */       tickServer(serverWorld); }
/*     */     else
/*  50 */     { tickClient(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void tickServer(ServerWorld world) {
/*  55 */     if (this.age == this.spawnItemAfterTicks - 36L) {
/*  56 */       world.playSound(null, getBlockPos(), SoundEvents.BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM, SoundCategory.NEUTRAL);
/*     */     }
/*     */     
/*  59 */     if (this.age >= this.spawnItemAfterTicks) {
/*  60 */       spawnItem();
/*  61 */       kill(world);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tickClient() {
/*  66 */     if (getWorld().getTime() % 5L == 0L)
/*  67 */       addParticles(); 
/*     */   }
/*     */   private void spawnItem() {
/*     */     ServerWorld serverWorld;
/*     */     Entity entity;
/*  72 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  73 */      ItemStack itemStack = getItem();
/*  74 */     if (itemStack.isEmpty())
/*     */       return; 
/*  76 */     Item item = itemStack.getItem(); if (item instanceof ProjectileItem) { ProjectileItem projectileItem = (ProjectileItem)item;
/*  77 */       entity = spawnProjectile(serverWorld, projectileItem, itemStack); }
/*     */     else
/*  79 */     { entity = new ItemEntity((World)serverWorld, getX(), getY(), getZ(), itemStack);
/*  80 */       serverWorld.spawnEntity(entity); }
/*     */ 
/*     */     
/*  83 */     serverWorld.syncWorldEvent(3021, getBlockPos(), 1);
/*  84 */     serverWorld.emitGameEvent(entity, (RegistryEntry)GameEvent.ENTITY_PLACE, getPos());
/*  85 */     setItem(ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Entity spawnProjectile(ServerWorld world, ProjectileItem item, ItemStack stack) {
/*  91 */     ProjectileItem.Settings settings = item.getProjectileSettings();
/*  92 */     settings.overrideDispenseEvent().ifPresent(dispenseEvent -> serverWorld.syncWorldEvent(dispenseEvent, getBlockPos(), 0));
/*  93 */     Direction direction = Direction.DOWN;
/*  94 */     ProjectileEntity projectileEntity = ProjectileEntity.spawnWithVelocity(item
/*  95 */         .createEntity((World)world, (Position)getPos(), stack, direction), world, stack, direction
/*     */ 
/*     */         
/*  98 */         .getOffsetX(), direction.getOffsetY(), direction.getOffsetZ(), settings
/*     */ 
/*     */         
/* 101 */         .power(), settings.uncertainty());
/*     */ 
/*     */     
/* 104 */     projectileEntity.setOwner(this);
/* 105 */     return (Entity)projectileEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 110 */     builder.add(ITEM, ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 115 */     setItem(view.read("item", ItemStack.CODEC).orElse(ItemStack.EMPTY));
/* 116 */     this.spawnItemAfterTicks = view.getLong("spawn_item_after_ticks", 0L);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 121 */     if (!getItem().isEmpty()) {
/* 122 */       view.put("item", ItemStack.CODEC, getItem());
/*     */     }
/*     */     
/* 125 */     view.putLong("spawn_item_after_ticks", this.spawnItemAfterTicks);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 130 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean couldAcceptPassenger() {
/* 135 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addPassenger(Entity passenger) {
/* 140 */     throw new IllegalStateException("Should never addPassenger without checking couldAcceptPassenger()");
/*     */   }
/*     */ 
/*     */   
/*     */   public PistonBehavior getPistonBehavior() {
/* 145 */     return PistonBehavior.IGNORE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canAvoidTraps() {
/* 150 */     return true;
/*     */   }
/*     */   
/*     */   public void addParticles() {
/* 154 */     Vec3d vec3d = getPos();
/* 155 */     int i = this.random.nextBetween(1, 3);
/*     */     
/* 157 */     for (int j = 0; j < i; j++) {
/* 158 */       double d = 0.4D;
/*     */ 
/*     */ 
/*     */       
/* 162 */       Vec3d vec3d2 = new Vec3d(getX() + 0.4D * (this.random.nextGaussian() - this.random.nextGaussian()), getY() + 0.4D * (this.random.nextGaussian() - this.random.nextGaussian()), getZ() + 0.4D * (this.random.nextGaussian() - this.random.nextGaussian()));
/*     */       
/* 164 */       Vec3d vec3d3 = vec3d.relativize(vec3d2);
/* 165 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.OMINOUS_SPAWNING, vec3d.getX(), vec3d.getY(), vec3d.getZ(), vec3d3.getX(), vec3d3.getY(), vec3d3.getZ());
/*     */     } 
/*     */   }
/*     */   
/*     */   public ItemStack getItem() {
/* 170 */     return (ItemStack)getDataTracker().get(ITEM);
/*     */   }
/*     */   
/*     */   private void setItem(ItemStack stack) {
/* 174 */     getDataTracker().set(ITEM, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 179 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\OminousItemSpawnerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
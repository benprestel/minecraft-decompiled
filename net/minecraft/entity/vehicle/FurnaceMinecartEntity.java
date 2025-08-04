/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FurnaceBlock;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class FurnaceMinecartEntity extends AbstractMinecartEntity {
/*     */   private static final TrackedData<Boolean> LIT = DataTracker.registerData(FurnaceMinecartEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int FUEL_PER_ITEM = 3600;
/*     */   private static final int MAX_FUEL = 32000;
/*     */   
/*     */   public FurnaceMinecartEntity(EntityType<? extends FurnaceMinecartEntity> entityType, World world) {
/*  35 */     super(entityType, world); this.fuel = 0; this.pushVec = DEFAULT_PUSH_VEC;
/*     */   }
/*     */   private static final short DEFAULT_FUEL = 0; private static final Vec3d DEFAULT_PUSH_VEC = Vec3d.ZERO; private int fuel; public Vec3d pushVec;
/*     */   
/*     */   public boolean isSelfPropelling() {
/*  40 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  45 */     super.initDataTracker(builder);
/*  46 */     builder.add(LIT, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  51 */     super.tick();
/*  52 */     if (!getWorld().isClient()) {
/*  53 */       if (this.fuel > 0) {
/*  54 */         this.fuel--;
/*     */       }
/*     */       
/*  57 */       if (this.fuel <= 0) {
/*  58 */         this.pushVec = Vec3d.ZERO;
/*     */       }
/*     */       
/*  61 */       setLit((this.fuel > 0));
/*     */     } 
/*     */     
/*  64 */     if (isLit() && this.random.nextInt(4) == 0) {
/*  65 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, getX(), getY() + 0.8D, getZ(), 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getMaxSpeed(ServerWorld world) {
/*  71 */     return isTouchingWater() ? (super.getMaxSpeed(world) * 0.75D) : (super.getMaxSpeed(world) * 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Item asItem() {
/*  76 */     return Items.FURNACE_MINECART;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/*  81 */     return new ItemStack((ItemConvertible)Items.FURNACE_MINECART);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d applySlowdown(Vec3d velocity) {
/*     */     Vec3d vec3d;
/*  87 */     if (this.pushVec.lengthSquared() > 1.0E-7D) {
/*  88 */       this.pushVec = method_64276(velocity);
/*  89 */       vec3d = velocity.multiply(0.8D, 0.0D, 0.8D).add(this.pushVec);
/*  90 */       if (isTouchingWater()) {
/*  91 */         vec3d = vec3d.multiply(0.1D);
/*     */       }
/*     */     } else {
/*  94 */       vec3d = velocity.multiply(0.98D, 0.0D, 0.98D);
/*     */     } 
/*     */     
/*  97 */     return super.applySlowdown(vec3d);
/*     */   }
/*     */   
/*     */   private Vec3d method_64276(Vec3d velocity) {
/* 101 */     double d = 1.0E-4D;
/* 102 */     double e = 0.001D;
/* 103 */     if (this.pushVec.horizontalLengthSquared() > 1.0E-4D && velocity.horizontalLengthSquared() > 0.001D)
/* 104 */       return this.pushVec.projectOnto(velocity).normalize().multiply(this.pushVec.length()); 
/* 105 */     return this.pushVec;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 110 */     ItemStack itemStack = player.getStackInHand(hand);
/* 111 */     if (itemStack.isIn(ItemTags.FURNACE_MINECART_FUEL) && this.fuel + 3600 <= 32000) {
/* 112 */       itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 113 */       this.fuel += 3600;
/*     */     } 
/*     */     
/* 116 */     if (this.fuel > 0) {
/* 117 */       this.pushVec = getPos().subtract(player.getPos()).getHorizontal();
/*     */     }
/*     */     
/* 120 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 125 */     super.writeCustomData(view);
/* 126 */     view.putDouble("PushX", this.pushVec.x);
/* 127 */     view.putDouble("PushZ", this.pushVec.z);
/* 128 */     view.putShort("Fuel", (short)this.fuel);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 133 */     super.readCustomData(view);
/* 134 */     double d = view.getDouble("PushX", DEFAULT_PUSH_VEC.x);
/* 135 */     double e = view.getDouble("PushZ", DEFAULT_PUSH_VEC.z);
/* 136 */     this.pushVec = new Vec3d(d, 0.0D, e);
/* 137 */     this.fuel = view.getShort("Fuel", (short)0);
/*     */   }
/*     */   
/*     */   protected boolean isLit() {
/* 141 */     return ((Boolean)this.dataTracker.get(LIT)).booleanValue();
/*     */   }
/*     */   
/*     */   protected void setLit(boolean lit) {
/* 145 */     this.dataTracker.set(LIT, Boolean.valueOf(lit));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getDefaultContainedBlock() {
/* 150 */     return (BlockState)((BlockState)Blocks.FURNACE.getDefaultState().with((Property)FurnaceBlock.FACING, (Comparable)Direction.NORTH)).with((Property)FurnaceBlock.LIT, Boolean.valueOf(isLit()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\FurnaceMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
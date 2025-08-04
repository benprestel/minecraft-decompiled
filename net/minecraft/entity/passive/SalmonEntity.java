/*     */ package net.minecraft.entity.passive;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Bucketable;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SalmonEntity extends SchoolingFishEntity {
/*     */   private static final String TYPE_KEY = "type";
/*     */   
/*     */   public SalmonEntity(EntityType<? extends SalmonEntity> entityType, World world) {
/*  39 */     super((EntityType)entityType, world);
/*  40 */     calculateDimensions();
/*     */   }
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(SalmonEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   
/*     */   public int getMaxGroupSize() {
/*  45 */     return 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getBucketItem() {
/*  50 */     return new ItemStack((ItemConvertible)Items.SALMON_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  55 */     return SoundEvents.ENTITY_SALMON_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  60 */     return SoundEvents.ENTITY_SALMON_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  65 */     return SoundEvents.ENTITY_SALMON_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getFlopSound() {
/*  70 */     return SoundEvents.ENTITY_SALMON_FLOP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  75 */     super.initDataTracker(builder);
/*  76 */     builder.add(VARIANT, Integer.valueOf(Variant.DEFAULT.getIndex()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  81 */     super.onTrackedDataSet(data);
/*  82 */     if (VARIANT.equals(data)) {
/*  83 */       calculateDimensions();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  89 */     super.writeCustomData(view);
/*  90 */     view.put("type", (Codec)Variant.CODEC, getVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  95 */     super.readCustomData(view);
/*  96 */     setVariant(view.read("type", (Codec)Variant.CODEC).orElse(Variant.DEFAULT));
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataToStack(ItemStack stack) {
/* 101 */     Bucketable.copyDataToStack((MobEntity)this, stack);
/* 102 */     stack.copy(DataComponentTypes.SALMON_SIZE, (ComponentsAccess)this);
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 106 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.index));
/*     */   }
/*     */   
/*     */   public Variant getVariant() {
/* 110 */     return Variant.FROM_INDEX.apply(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 116 */     return (T)((type == DataComponentTypes.SALMON_SIZE) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 121 */     copyComponentFrom(from, DataComponentTypes.SALMON_SIZE);
/* 122 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 127 */     if (type == DataComponentTypes.SALMON_SIZE) {
/* 128 */       setVariant((Variant)castComponentValue(DataComponentTypes.SALMON_SIZE, value));
/* 129 */       return true;
/*     */     } 
/* 131 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 138 */     Pool.Builder<Variant> builder = Pool.builder();
/* 139 */     builder.add(Variant.SMALL, 30);
/* 140 */     builder.add(Variant.MEDIUM, 50);
/* 141 */     builder.add(Variant.LARGE, 15);
/* 142 */     builder.build().getOrEmpty(this.random).ifPresent(this::setVariant);
/* 143 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public float getVariantScale() {
/* 147 */     return (getVariant()).scale;
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityDimensions getBaseDimensions(EntityPose pose) {
/* 152 */     return super.getBaseDimensions(pose).scaled(getVariantScale());
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Variant
/*     */     implements StringIdentifiable
/*     */   {
/*     */     SMALL("small", 0, 0.5F),
/*     */     MEDIUM("medium", 1, 1.0F),
/*     */     LARGE("large", 2, 1.5F);
/*     */     public static final Variant DEFAULT = MEDIUM;
/*     */     public static final StringIdentifiable.EnumCodec<Variant> CODEC = StringIdentifiable.createCodec(Variant::values);
/*     */     static final IntFunction<Variant> FROM_INDEX = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.CLAMP);
/*     */     public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(FROM_INDEX, Variant::getIndex);
/*     */     private final String id;
/*     */     final int index;
/*     */     final float scale;
/*     */     
/*     */     Variant(String id, int index, float scale) {
/* 171 */       this.id = id;
/* 172 */       this.index = index;
/* 173 */       this.scale = scale;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 178 */       return this.id;
/*     */     }
/*     */     
/*     */     int getIndex() {
/* 182 */       return this.index;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SalmonEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
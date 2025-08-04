/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.EntityData;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.Variants;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.entity.data.TrackedData;
/*    */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*    */ import net.minecraft.entity.spawn.SpawnContext;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.world.LocalDifficulty;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CowEntity extends AbstractCowEntity {
/*    */   private static final TrackedData<RegistryEntry<CowVariant>> VARIANT = DataTracker.registerData(CowEntity.class, TrackedDataHandlerRegistry.COW_VARIANT);
/*    */   
/*    */   public CowEntity(EntityType<? extends CowEntity> entityType, World world) {
/* 28 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void initDataTracker(DataTracker.Builder builder) {
/* 33 */     super.initDataTracker(builder);
/* 34 */     builder.add(VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), CowVariants.TEMPERATE));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 39 */     super.writeCustomData(view);
/* 40 */     Variants.writeVariantToNbt(view, getVariant());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 45 */     super.readCustomData(view);
/* 46 */     Variants.readVariantFromNbt(view, RegistryKeys.COW_VARIANT).ifPresent(this::setVariant);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public CowEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 51 */     CowEntity cowEntity = (CowEntity)EntityType.COW.create((World)serverWorld, SpawnReason.BREEDING);
/* 52 */     if (cowEntity != null && passiveEntity instanceof CowEntity) { CowEntity cowEntity2 = (CowEntity)passiveEntity;
/* 53 */       cowEntity.setVariant(this.random.nextBoolean() ? getVariant() : cowEntity2.getVariant()); }
/*    */ 
/*    */     
/* 56 */     return cowEntity;
/*    */   }
/*    */ 
/*    */   
/*    */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 61 */     Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.COW_VARIANT).ifPresent(this::setVariant);
/* 62 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*    */   }
/*    */   
/*    */   public void setVariant(RegistryEntry<CowVariant> variant) {
/* 66 */     this.dataTracker.set(VARIANT, variant);
/*    */   }
/*    */   
/*    */   public RegistryEntry<CowVariant> getVariant() {
/* 70 */     return (RegistryEntry<CowVariant>)this.dataTracker.get(VARIANT);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T> T get(ComponentType<? extends T> type) {
/* 76 */     return (T)((type == DataComponentTypes.COW_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 81 */     copyComponentFrom(from, DataComponentTypes.COW_VARIANT);
/* 82 */     super.copyComponentsFrom(from);
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 87 */     if (type == DataComponentTypes.COW_VARIANT) {
/* 88 */       setVariant((RegistryEntry<CowVariant>)castComponentValue(DataComponentTypes.COW_VARIANT, value));
/* 89 */       return true;
/*    */     } 
/* 91 */     return super.setApplicableComponent(type, value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CowEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
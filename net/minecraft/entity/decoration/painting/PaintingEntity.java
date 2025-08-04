/*     */ package net.minecraft.entity.decoration.painting;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.decoration.AbstractDecorationEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.PaintingVariantTags;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PaintingEntity extends AbstractDecorationEntity {
/*     */   private static final TrackedData<RegistryEntry<PaintingVariant>> VARIANT = DataTracker.registerData(PaintingEntity.class, TrackedDataHandlerRegistry.PAINTING_VARIANT);
/*     */   public static final float field_51595 = 0.0625F;
/*     */   
/*     */   public PaintingEntity(EntityType<? extends PaintingEntity> entityType, World world) {
/*  46 */     super(entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  51 */     super.initDataTracker(builder);
/*  52 */     builder.add(VARIANT, Variants.getDefaultOrThrow(getRegistryManager(), RegistryKeys.PAINTING_VARIANT));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  57 */     super.onTrackedDataSet(data);
/*  58 */     if (VARIANT.equals(data)) {
/*  59 */       updateAttachmentPosition();
/*     */     }
/*     */   }
/*     */   
/*     */   private void setVariant(RegistryEntry<PaintingVariant> variant) {
/*  64 */     this.dataTracker.set(VARIANT, variant);
/*     */   }
/*     */   
/*     */   public RegistryEntry<PaintingVariant> getVariant() {
/*  68 */     return (RegistryEntry<PaintingVariant>)this.dataTracker.get(VARIANT);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/*  74 */     return (T)((type == DataComponentTypes.PAINTING_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/*  79 */     copyComponentFrom(from, DataComponentTypes.PAINTING_VARIANT);
/*  80 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/*  85 */     if (type == DataComponentTypes.PAINTING_VARIANT) {
/*  86 */       setVariant((RegistryEntry<PaintingVariant>)castComponentValue(DataComponentTypes.PAINTING_VARIANT, value));
/*  87 */       return true;
/*     */     } 
/*  89 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Optional<PaintingEntity> placePainting(World world, BlockPos pos, Direction facing) {
/*  94 */     PaintingEntity paintingEntity = new PaintingEntity(world, pos);
/*  95 */     List<RegistryEntry<PaintingVariant>> list = new ArrayList<>();
/*  96 */     Objects.requireNonNull(list); world.getRegistryManager().getOrThrow(RegistryKeys.PAINTING_VARIANT).iterateEntries(PaintingVariantTags.PLACEABLE).forEach(list::add);
/*  97 */     if (list.isEmpty()) {
/*  98 */       return Optional.empty();
/*     */     }
/* 100 */     paintingEntity.setFacing(facing);
/* 101 */     list.removeIf(variant -> {
/*     */           paintingEntity.setVariant(variant);
/*     */           return !paintingEntity.canStayAttached();
/*     */         });
/* 105 */     if (list.isEmpty()) {
/* 106 */       return Optional.empty();
/*     */     }
/* 108 */     int i = list.stream().mapToInt(PaintingEntity::getSize).max().orElse(0);
/* 109 */     list.removeIf(variant -> (getSize(variant) < i));
/* 110 */     Optional<RegistryEntry<PaintingVariant>> optional = Util.getRandomOrEmpty(list, paintingEntity.random);
/* 111 */     if (optional.isEmpty()) {
/* 112 */       return Optional.empty();
/*     */     }
/* 114 */     paintingEntity.setVariant(optional.get());
/* 115 */     paintingEntity.setFacing(facing);
/* 116 */     return Optional.of(paintingEntity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getSize(RegistryEntry<PaintingVariant> variant) {
/* 123 */     return ((PaintingVariant)variant.value()).getArea();
/*     */   }
/*     */   
/*     */   private PaintingEntity(World world, BlockPos pos) {
/* 127 */     super(EntityType.PAINTING, world, pos);
/*     */   }
/*     */   
/*     */   public PaintingEntity(World world, BlockPos pos, Direction direction, RegistryEntry<PaintingVariant> variant) {
/* 131 */     this(world, pos);
/* 132 */     setVariant(variant);
/* 133 */     setFacing(direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 138 */     view.put("facing", Direction.HORIZONTAL_QUARTER_TURNS_CODEC, getHorizontalFacing());
/* 139 */     super.writeCustomData(view);
/* 140 */     Variants.writeVariantToNbt(view, getVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 145 */     Direction direction = view.read("facing", Direction.HORIZONTAL_QUARTER_TURNS_CODEC).orElse(Direction.SOUTH);
/* 146 */     super.readCustomData(view);
/* 147 */     setFacing(direction);
/* 148 */     Variants.readVariantFromNbt(view, RegistryKeys.PAINTING_VARIANT).ifPresent(this::setVariant);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box calculateBoundingBox(BlockPos pos, Direction side) {
/* 153 */     float f = 0.46875F;
/* 154 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos).offset(side, -0.46875D);
/* 155 */     PaintingVariant paintingVariant = (PaintingVariant)getVariant().value();
/* 156 */     double d = getOffset(paintingVariant.width());
/* 157 */     double e = getOffset(paintingVariant.height());
/* 158 */     Direction direction = side.rotateYCounterclockwise();
/* 159 */     Vec3d vec3d2 = vec3d.offset(direction, d).offset(Direction.UP, e);
/* 160 */     Direction.Axis axis = side.getAxis();
/* 161 */     double g = (axis == Direction.Axis.X) ? 0.0625D : paintingVariant.width();
/* 162 */     double h = paintingVariant.height();
/* 163 */     double i = (axis == Direction.Axis.Z) ? 0.0625D : paintingVariant.width();
/* 164 */     return Box.of(vec3d2, g, h, i);
/*     */   }
/*     */   
/*     */   private double getOffset(int length) {
/* 168 */     return (length % 2 == 0) ? 0.5D : 0.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBreak(ServerWorld world, @Nullable Entity breaker) {
/* 173 */     if (!world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS))
/* 174 */       return;  playSound(SoundEvents.ENTITY_PAINTING_BREAK, 1.0F, 1.0F);
/* 175 */     if (breaker instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)breaker; if (playerEntity.isInCreativeMode())
/* 176 */         return;  }  dropItem(world, (ItemConvertible)Items.PAINTING);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPlace() {
/* 183 */     playSound(SoundEvents.ENTITY_PAINTING_PLACE, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void refreshPositionAndAngles(double x, double y, double z, float yaw, float pitch) {
/* 188 */     setPosition(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getSyncedPos() {
/* 193 */     return Vec3d.of((Vec3i)this.attachedBlockPos);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 198 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket((Entity)this, getHorizontalFacing().getIndex(), getAttachedBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 203 */     super.onSpawnPacket(packet);
/* 204 */     setFacing(Direction.byIndex(packet.getEntityData()));
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 209 */     return new ItemStack((ItemConvertible)Items.PAINTING);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\painting\PaintingEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
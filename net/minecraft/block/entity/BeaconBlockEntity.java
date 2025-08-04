/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.Stainable;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.ContainerLock;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.screen.BeaconScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandlerContext;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class BeaconBlockEntity
/*     */   extends BlockEntity
/*     */   implements NamedScreenHandlerFactory, Nameable, BeamEmitter
/*     */ {
/*     */   private static final int field_31304 = 4;
/*     */   public static final List<List<RegistryEntry<StatusEffect>>> EFFECTS_BY_LEVEL = List.of(List.of(StatusEffects.SPEED, StatusEffects.HASTE), List.of(StatusEffects.RESISTANCE, StatusEffects.JUMP_BOOST), List.of(StatusEffects.STRENGTH), List.of(StatusEffects.REGENERATION));
/*     */   private static final Set<RegistryEntry<StatusEffect>> EFFECTS = (Set<RegistryEntry<StatusEffect>>)EFFECTS_BY_LEVEL.stream().flatMap(Collection::stream).collect(Collectors.toSet());
/*     */   public static final int LEVEL_PROPERTY_INDEX = 0;
/*     */   public static final int PRIMARY_PROPERTY_INDEX = 1;
/*     */   public static final int SECONDARY_PROPERTY_INDEX = 2;
/*     */   public static final int PROPERTY_COUNT = 3;
/*     */   private static final int field_31305 = 10;
/*     */   private static final Text CONTAINER_NAME_TEXT = (Text)Text.translatable("container.beacon");
/*     */   private static final String PRIMARY_EFFECT_NBT_KEY = "primary_effect";
/*     */   private static final String SECONDARY_EFFECT_NBT_KEY = "secondary_effect";
/*     */   List<BeamEmitter.BeamSegment> beamSegments;
/*     */   private List<BeamEmitter.BeamSegment> field_19178;
/*     */   int level;
/*     */   private int minY;
/*     */   @Nullable
/*     */   RegistryEntry<StatusEffect> primary;
/*     */   @Nullable
/*     */   RegistryEntry<StatusEffect> secondary;
/*     */   @Nullable
/*     */   private Text customName;
/*     */   private ContainerLock lock;
/*     */   private final PropertyDelegate propertyDelegate;
/*     */   
/*     */   @Nullable
/*     */   static RegistryEntry<StatusEffect> getEffectOrNull(@Nullable RegistryEntry<StatusEffect> effect) {
/* 118 */     return EFFECTS.contains(effect) ? effect : null;
/*     */   }
/*     */   
/*     */   public BeaconBlockEntity(BlockPos pos, BlockState state) {
/* 122 */     super(BlockEntityType.BEACON, pos, state); this.beamSegments = new ArrayList<>(); this.field_19178 = new ArrayList<>(); this.lock = ContainerLock.EMPTY; this.propertyDelegate = new PropertyDelegate(this) {
/*     */         public int get(int index) { switch (index) { case 0: case 1: case 2:  }  return 0; } public void set(int index, int value) { switch (index) { case 0: this.field_17379.level = value; break;case 1: if (!this.field_17379.world.isClient && !this.field_17379.beamSegments.isEmpty())
/*     */                 BeaconBlockEntity.playSound(this.field_17379.world, this.field_17379.pos, SoundEvents.BLOCK_BEACON_POWER_SELECT);  this.field_17379.primary = BeaconBlockEntity.getEffectOrNull(BeaconScreenHandler.getStatusEffectForRawId(value)); break;case 2: this.field_17379.secondary = BeaconBlockEntity.getEffectOrNull(BeaconScreenHandler.getStatusEffectForRawId(value)); break; }  } public int size() { return 3; }
/*     */       };
/* 126 */   } public static void tick(World world, BlockPos pos, BlockState state, BeaconBlockEntity blockEntity) { BlockPos blockPos; int i = pos.getX();
/* 127 */     int j = pos.getY();
/* 128 */     int k = pos.getZ();
/*     */     
/* 130 */     if (blockEntity.minY < j) {
/* 131 */       blockPos = pos;
/* 132 */       blockEntity.field_19178 = Lists.newArrayList();
/* 133 */       blockEntity.minY = blockPos.getY() - 1;
/*     */     } else {
/* 135 */       blockPos = new BlockPos(i, blockEntity.minY + 1, k);
/*     */     } 
/*     */     
/* 138 */     BeamEmitter.BeamSegment beamSegment = blockEntity.field_19178.isEmpty() ? null : blockEntity.field_19178.get(blockEntity.field_19178.size() - 1);
/*     */ 
/*     */     
/* 141 */     int l = world.getTopY(Heightmap.Type.WORLD_SURFACE, i, k);
/*     */     int m;
/* 143 */     for (m = 0; m < 10 && blockPos.getY() <= l; m++) {
/* 144 */       BlockState blockState = world.getBlockState(blockPos);
/* 145 */       Block block = blockState.getBlock(); if (block instanceof Stainable) { Stainable stainable = (Stainable)block;
/* 146 */         int n = stainable.getColor().getEntityColor();
/* 147 */         if (blockEntity.field_19178.size() <= 1) {
/* 148 */           beamSegment = new BeamEmitter.BeamSegment(n);
/* 149 */           blockEntity.field_19178.add(beamSegment);
/* 150 */         } else if (beamSegment != null) {
/* 151 */           if (n == beamSegment.getColor()) {
/* 152 */             beamSegment.increaseHeight();
/*     */           } else {
/* 154 */             beamSegment = new BeamEmitter.BeamSegment(ColorHelper.average(beamSegment.getColor(), n));
/* 155 */             blockEntity.field_19178.add(beamSegment);
/*     */           }
/*     */         
/*     */         }  }
/* 159 */       else if (beamSegment != null && (blockState.getOpacity() < 15 || blockState.isOf(Blocks.BEDROCK)))
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */         
/* 165 */         beamSegment.increaseHeight(); }
/*     */       else
/*     */       { blockEntity.field_19178.clear(); blockEntity.minY = l; break; }
/* 168 */        blockPos = blockPos.up();
/* 169 */       blockEntity.minY++;
/*     */     } 
/*     */     
/* 172 */     m = blockEntity.level;
/* 173 */     if (world.getTime() % 80L == 0L) {
/* 174 */       if (!blockEntity.beamSegments.isEmpty()) {
/* 175 */         blockEntity.level = updateLevel(world, i, j, k);
/*     */       }
/*     */       
/* 178 */       if (blockEntity.level > 0 && !blockEntity.beamSegments.isEmpty()) {
/* 179 */         applyPlayerEffects(world, pos, blockEntity.level, blockEntity.primary, blockEntity.secondary);
/* 180 */         playSound(world, pos, SoundEvents.BLOCK_BEACON_AMBIENT);
/*     */       } 
/*     */     } 
/*     */     
/* 184 */     if (blockEntity.minY >= l) {
/* 185 */       blockEntity.minY = world.getBottomY() - 1;
/* 186 */       boolean bl = (m > 0);
/* 187 */       blockEntity.beamSegments = blockEntity.field_19178;
/* 188 */       if (!world.isClient) {
/* 189 */         boolean bl2 = (blockEntity.level > 0);
/* 190 */         if (!bl && bl2) {
/* 191 */           playSound(world, pos, SoundEvents.BLOCK_BEACON_ACTIVATE);
/*     */           
/* 193 */           for (ServerPlayerEntity serverPlayerEntity : world.getNonSpectatingEntities(ServerPlayerEntity.class, (new Box(i, j, k, i, (j - 4), k)).expand(10.0D, 5.0D, 10.0D)))
/*     */           {
/*     */             
/* 196 */             Criteria.CONSTRUCT_BEACON.trigger(serverPlayerEntity, blockEntity.level);
/*     */           }
/* 198 */         } else if (bl && !bl2) {
/* 199 */           playSound(world, pos, SoundEvents.BLOCK_BEACON_DEACTIVATE);
/*     */         } 
/*     */       } 
/*     */     }  }
/*     */ 
/*     */   
/*     */   private static int updateLevel(World world, int x, int y, int z) {
/* 206 */     int i = 0;
/*     */     
/* 208 */     for (int j = 1; j <= 4; ) {
/* 209 */       int k = y - j;
/* 210 */       if (k < world.getBottomY()) {
/*     */         break;
/*     */       }
/*     */       
/* 214 */       boolean bl = true;
/*     */       
/* 216 */       for (int l = x - j; l <= x + j && bl; l++) {
/* 217 */         for (int m = z - j; m <= z + j; m++) {
/* 218 */           if (!world.getBlockState(new BlockPos(l, k, m)).isIn(BlockTags.BEACON_BASE_BLOCKS)) {
/* 219 */             bl = false;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 225 */       if (bl) {
/*     */         i = j;
/*     */         j++;
/*     */       } 
/*     */     } 
/* 230 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public void markRemoved() {
/* 235 */     playSound(this.world, this.pos, SoundEvents.BLOCK_BEACON_DEACTIVATE);
/* 236 */     super.markRemoved();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void applyPlayerEffects(World world, BlockPos pos, int beaconLevel, @Nullable RegistryEntry<StatusEffect> primaryEffect, @Nullable RegistryEntry<StatusEffect> secondaryEffect) {
/* 242 */     if (world.isClient || primaryEffect == null)
/* 243 */       return;  double d = (beaconLevel * 10 + 10);
/* 244 */     int i = 0;
/* 245 */     if (beaconLevel >= 4 && Objects.equals(primaryEffect, secondaryEffect)) {
/* 246 */       i = 1;
/*     */     }
/*     */     
/* 249 */     int j = (9 + beaconLevel * 2) * 20;
/* 250 */     Box box = (new Box(pos)).expand(d).stretch(0.0D, world.getHeight(), 0.0D);
/* 251 */     List<PlayerEntity> list = world.getNonSpectatingEntities(PlayerEntity.class, box);
/*     */     
/* 253 */     for (PlayerEntity playerEntity : list) {
/* 254 */       playerEntity.addStatusEffect(new StatusEffectInstance(primaryEffect, j, i, true, true));
/*     */     }
/*     */     
/* 257 */     if (beaconLevel >= 4 && !Objects.equals(primaryEffect, secondaryEffect) && secondaryEffect != null) {
/* 258 */       for (PlayerEntity playerEntity : list) {
/* 259 */         playerEntity.addStatusEffect(new StatusEffectInstance(secondaryEffect, j, 0, true, true));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static void playSound(World world, BlockPos pos, SoundEvent sound) {
/* 266 */     world.playSound(null, pos, sound, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BeamEmitter.BeamSegment> getBeamSegments() {
/* 271 */     return (this.level == 0) ? (List<BeamEmitter.BeamSegment>)ImmutableList.of() : this.beamSegments;
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 275 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 280 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   private static void writeStatusEffect(WriteView view, String key, @Nullable RegistryEntry<StatusEffect> effect) {
/* 284 */     if (effect != null) {
/* 285 */       effect.getKey().ifPresent(entryKey -> writeView.putString(string, entryKey.getValue().toString()));
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static RegistryEntry<StatusEffect> readStatusEffect(ReadView view, String key) {
/* 291 */     Objects.requireNonNull(EFFECTS); return view.read(key, Registries.STATUS_EFFECT.getEntryCodec()).filter(EFFECTS::contains).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 296 */     super.readData(view);
/* 297 */     this.primary = readStatusEffect(view, "primary_effect");
/* 298 */     this.secondary = readStatusEffect(view, "secondary_effect");
/* 299 */     this.customName = tryParseCustomName(view, "CustomName");
/* 300 */     this.lock = ContainerLock.read(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 305 */     super.writeData(view);
/* 306 */     writeStatusEffect(view, "primary_effect", this.primary);
/* 307 */     writeStatusEffect(view, "secondary_effect", this.secondary);
/* 308 */     view.putInt("Levels", this.level);
/* 309 */     view.putNullable("CustomName", TextCodecs.CODEC, this.customName);
/* 310 */     this.lock.write(view);
/*     */   }
/*     */   
/*     */   public void setCustomName(@Nullable Text customName) {
/* 314 */     this.customName = customName;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getCustomName() {
/* 320 */     return this.customName;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 326 */     if (LockableContainerBlockEntity.checkUnlocked(playerEntity, this.lock, getDisplayName()))
/* 327 */       return (ScreenHandler)new BeaconScreenHandler(i, (Inventory)playerInventory, this.propertyDelegate, ScreenHandlerContext.create(this.world, getPos())); 
/* 328 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getDisplayName() {
/* 333 */     return getName();
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getName() {
/* 338 */     return (this.customName != null) ? this.customName : CONTAINER_NAME_TEXT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 343 */     super.readComponents(components);
/* 344 */     this.customName = (Text)components.get(DataComponentTypes.CUSTOM_NAME);
/* 345 */     this.lock = (ContainerLock)components.getOrDefault(DataComponentTypes.LOCK, ContainerLock.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 350 */     super.addComponents(builder);
/* 351 */     builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
/* 352 */     if (!this.lock.equals(ContainerLock.EMPTY)) {
/* 353 */       builder.add(DataComponentTypes.LOCK, this.lock);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 359 */     view.remove("CustomName");
/* 360 */     view.remove("lock");
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWorld(World world) {
/* 365 */     super.setWorld(world);
/* 366 */     this.minY = world.getBottomY() - 1;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BeaconBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
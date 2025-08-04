/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.WaterCreatureEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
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
/*     */ public class TropicalFishEntity
/*     */   extends SchoolingFishEntity
/*     */ {
/*     */   public static final Variant DEFAULT_VARIANT = new Variant(Pattern.KOB, DyeColor.WHITE, DyeColor.WHITE);
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(TropicalFishEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   public static final List<Variant> COMMON_VARIANTS = List.of(new Variant[] { 
/*     */         new Variant(Pattern.STRIPEY, DyeColor.ORANGE, DyeColor.GRAY), new Variant(Pattern.FLOPPER, DyeColor.GRAY, DyeColor.GRAY), new Variant(Pattern.FLOPPER, DyeColor.GRAY, DyeColor.BLUE), new Variant(Pattern.CLAYFISH, DyeColor.WHITE, DyeColor.GRAY), new Variant(Pattern.SUNSTREAK, DyeColor.BLUE, DyeColor.GRAY), new Variant(Pattern.KOB, DyeColor.ORANGE, DyeColor.WHITE), new Variant(Pattern.SPOTTY, DyeColor.PINK, DyeColor.LIGHT_BLUE), new Variant(Pattern.BLOCKFISH, DyeColor.PURPLE, DyeColor.YELLOW), new Variant(Pattern.CLAYFISH, DyeColor.WHITE, DyeColor.RED), new Variant(Pattern.SPOTTY, DyeColor.WHITE, DyeColor.YELLOW), 
/*     */         new Variant(Pattern.GLITTER, DyeColor.WHITE, DyeColor.GRAY), new Variant(Pattern.CLAYFISH, DyeColor.WHITE, DyeColor.ORANGE), new Variant(Pattern.DASHER, DyeColor.CYAN, DyeColor.PINK), new Variant(Pattern.BRINELY, DyeColor.LIME, DyeColor.LIGHT_BLUE), new Variant(Pattern.BETTY, DyeColor.RED, DyeColor.WHITE), new Variant(Pattern.SNOOPER, DyeColor.GRAY, DyeColor.RED), new Variant(Pattern.BLOCKFISH, DyeColor.RED, DyeColor.WHITE), new Variant(Pattern.FLOPPER, DyeColor.WHITE, DyeColor.YELLOW), new Variant(Pattern.KOB, DyeColor.RED, DyeColor.WHITE), new Variant(Pattern.SUNSTREAK, DyeColor.GRAY, DyeColor.WHITE), 
/*     */         new Variant(Pattern.DASHER, DyeColor.CYAN, DyeColor.YELLOW), new Variant(Pattern.FLOPPER, DyeColor.YELLOW, DyeColor.YELLOW) });
/*     */   private boolean commonSpawn;
/*     */   
/*     */   public TropicalFishEntity(EntityType<? extends TropicalFishEntity> entityType, World world) {
/*  78 */     super((EntityType)entityType, world); this.commonSpawn = true;
/*     */   }
/*     */   
/*     */   public static String getToolTipForVariant(int variant) {
/*  82 */     return "entity.minecraft.tropical_fish.predefined." + variant;
/*     */   }
/*     */   
/*     */   static int getVariantId(Pattern variety, DyeColor baseColor, DyeColor patternColor) {
/*  86 */     return variety.getIndex() & 0xFFFF | (baseColor.getIndex() & 0xFF) << 16 | (patternColor.getIndex() & 0xFF) << 24;
/*     */   }
/*     */   
/*     */   public static DyeColor getBaseColor(int variant) {
/*  90 */     return DyeColor.byIndex(variant >> 16 & 0xFF);
/*     */   }
/*     */   
/*     */   public static DyeColor getPatternColor(int variant) {
/*  94 */     return DyeColor.byIndex(variant >> 24 & 0xFF);
/*     */   }
/*     */   
/*     */   public static Pattern getVariety(int variant) {
/*  98 */     return Pattern.byIndex(variant & 0xFFFF);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 103 */     super.initDataTracker(builder);
/* 104 */     builder.add(VARIANT, Integer.valueOf(DEFAULT_VARIANT.getId()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 109 */     super.writeCustomData(view);
/* 110 */     view.put("Variant", Variant.CODEC, new Variant(getTropicalFishVariant()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 115 */     super.readCustomData(view);
/* 116 */     Variant variant = view.read("Variant", Variant.CODEC).orElse(DEFAULT_VARIANT);
/* 117 */     setTropicalFishVariant(variant.getId());
/*     */   }
/*     */   
/*     */   private void setTropicalFishVariant(int variant) {
/* 121 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean spawnsTooManyForEachTry(int count) {
/* 126 */     return !this.commonSpawn;
/*     */   }
/*     */   
/*     */   private int getTropicalFishVariant() {
/* 130 */     return ((Integer)this.dataTracker.get(VARIANT)).intValue();
/*     */   }
/*     */   
/*     */   public DyeColor getBaseColor() {
/* 134 */     return getBaseColor(getTropicalFishVariant());
/*     */   }
/*     */   
/*     */   public DyeColor getPatternColor() {
/* 138 */     return getPatternColor(getTropicalFishVariant());
/*     */   }
/*     */   
/*     */   public Pattern getVariety() {
/* 142 */     return getVariety(getTropicalFishVariant());
/*     */   }
/*     */   
/*     */   private void setVariety(Pattern variety) {
/* 146 */     int i = getTropicalFishVariant();
/* 147 */     DyeColor dyeColor = getBaseColor(i);
/* 148 */     DyeColor dyeColor2 = getPatternColor(i);
/* 149 */     setTropicalFishVariant(getVariantId(variety, dyeColor, dyeColor2));
/*     */   }
/*     */   
/*     */   private void setBaseColor(DyeColor baseColor) {
/* 153 */     int i = getTropicalFishVariant();
/* 154 */     Pattern pattern = getVariety(i);
/* 155 */     DyeColor dyeColor = getPatternColor(i);
/* 156 */     setTropicalFishVariant(getVariantId(pattern, baseColor, dyeColor));
/*     */   }
/*     */   
/*     */   private void setPatternColor(DyeColor patternColor) {
/* 160 */     int i = getTropicalFishVariant();
/* 161 */     Pattern pattern = getVariety(i);
/* 162 */     DyeColor dyeColor = getBaseColor(i);
/* 163 */     setTropicalFishVariant(getVariantId(pattern, dyeColor, patternColor));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 169 */     if (type == DataComponentTypes.TROPICAL_FISH_PATTERN)
/* 170 */       return (T)castComponentValue(type, getVariety()); 
/* 171 */     if (type == DataComponentTypes.TROPICAL_FISH_BASE_COLOR) {
/* 172 */       return (T)castComponentValue(type, getBaseColor());
/*     */     }
/* 174 */     return (T)((type == DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR) ? castComponentValue(type, getPatternColor()) : super.get(type));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 180 */     copyComponentFrom(from, DataComponentTypes.TROPICAL_FISH_PATTERN);
/* 181 */     copyComponentFrom(from, DataComponentTypes.TROPICAL_FISH_BASE_COLOR);
/* 182 */     copyComponentFrom(from, DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR);
/* 183 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 188 */     if (type == DataComponentTypes.TROPICAL_FISH_PATTERN) {
/* 189 */       setVariety((Pattern)castComponentValue(DataComponentTypes.TROPICAL_FISH_PATTERN, value));
/* 190 */       return true;
/* 191 */     }  if (type == DataComponentTypes.TROPICAL_FISH_BASE_COLOR) {
/* 192 */       setBaseColor((DyeColor)castComponentValue(DataComponentTypes.TROPICAL_FISH_BASE_COLOR, value));
/* 193 */       return true;
/* 194 */     }  if (type == DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR) {
/* 195 */       setPatternColor((DyeColor)castComponentValue(DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR, value));
/* 196 */       return true;
/*     */     } 
/* 198 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyDataToStack(ItemStack stack) {
/* 204 */     super.copyDataToStack(stack);
/* 205 */     stack.copy(DataComponentTypes.TROPICAL_FISH_PATTERN, (ComponentsAccess)this);
/* 206 */     stack.copy(DataComponentTypes.TROPICAL_FISH_BASE_COLOR, (ComponentsAccess)this);
/* 207 */     stack.copy(DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR, (ComponentsAccess)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getBucketItem() {
/* 212 */     return new ItemStack((ItemConvertible)Items.TROPICAL_FISH_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 217 */     return SoundEvents.ENTITY_TROPICAL_FISH_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 222 */     return SoundEvents.ENTITY_TROPICAL_FISH_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 227 */     return SoundEvents.ENTITY_TROPICAL_FISH_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getFlopSound() {
/* 232 */     return SoundEvents.ENTITY_TROPICAL_FISH_FLOP;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*     */     Variant variant;
/* 238 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/* 239 */     Random random = world.getRandom();
/*     */     
/* 241 */     if (entityData instanceof TropicalFishData) { TropicalFishData tropicalFishData = (TropicalFishData)entityData;
/* 242 */       variant = tropicalFishData.variant; }
/* 243 */     else if (random.nextFloat() < 0.9D)
/* 244 */     { variant = (Variant)Util.getRandom(COMMON_VARIANTS, random);
/* 245 */       entityData = new TropicalFishData(this, variant); }
/*     */     else
/* 247 */     { this.commonSpawn = false;
/* 248 */       Pattern[] patterns = Pattern.values();
/* 249 */       DyeColor[] dyeColors = DyeColor.values();
/* 250 */       Pattern pattern = (Pattern)Util.getRandom((Object[])patterns, random);
/* 251 */       DyeColor dyeColor = (DyeColor)Util.getRandom((Object[])dyeColors, random);
/* 252 */       DyeColor dyeColor2 = (DyeColor)Util.getRandom((Object[])dyeColors, random);
/* 253 */       variant = new Variant(pattern, dyeColor, dyeColor2); }
/*     */ 
/*     */     
/* 256 */     setTropicalFishVariant(variant.getId());
/* 257 */     return entityData;
/*     */   }
/*     */   
/*     */   public static boolean canTropicalFishSpawn(EntityType<TropicalFishEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 261 */     return (world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world
/* 262 */       .getBlockState(pos.up()).isOf(Blocks.WATER) && (world
/* 263 */       .getBiome(pos).isIn(BiomeTags.ALLOWS_TROPICAL_FISH_SPAWNS_AT_ANY_HEIGHT) || WaterCreatureEntity.canSpawn(type, world, reason, pos, random)));
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Pattern
/*     */     implements StringIdentifiable, TooltipAppender
/*     */   {
/*     */     KOB("kob", TropicalFishEntity.Size.SMALL, 0),
/*     */     SUNSTREAK("sunstreak", TropicalFishEntity.Size.SMALL, 1),
/*     */     SNOOPER("snooper", TropicalFishEntity.Size.SMALL, 2),
/*     */     DASHER("dasher", TropicalFishEntity.Size.SMALL, 3),
/*     */     BRINELY("brinely", TropicalFishEntity.Size.SMALL, 4),
/*     */     SPOTTY("spotty", TropicalFishEntity.Size.SMALL, 5),
/*     */     FLOPPER("flopper", TropicalFishEntity.Size.LARGE, 0),
/*     */     STRIPEY("stripey", TropicalFishEntity.Size.LARGE, 1),
/*     */     GLITTER("glitter", TropicalFishEntity.Size.LARGE, 2),
/*     */     BLOCKFISH("blockfish", TropicalFishEntity.Size.LARGE, 3),
/*     */     BETTY("betty", TropicalFishEntity.Size.LARGE, 4),
/*     */     CLAYFISH("clayfish", TropicalFishEntity.Size.LARGE, 5);
/*     */     public static final Codec<Pattern> CODEC = (Codec<Pattern>)StringIdentifiable.createCodec(Pattern::values);
/*     */     private static final IntFunction<Pattern> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Pattern::getIndex, (Object[])values(), KOB);
/*     */     public static final PacketCodec<ByteBuf, Pattern> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Pattern::getIndex);
/*     */     private final String id;
/*     */     private final Text text;
/*     */     private final TropicalFishEntity.Size size;
/*     */     private final int index;
/*     */     
/*     */     Pattern(String id, TropicalFishEntity.Size size, int index) {
/* 291 */       this.id = id;
/* 292 */       this.size = size;
/* 293 */       this.index = size.index | index << 8;
/* 294 */       this.text = (Text)Text.translatable("entity.minecraft.tropical_fish.type." + this.id);
/*     */     }
/*     */     
/*     */     public static Pattern byIndex(int index) {
/* 298 */       return INDEX_MAPPER.apply(index);
/*     */     }
/*     */     
/*     */     public TropicalFishEntity.Size getSize() {
/* 302 */       return this.size;
/*     */     }
/*     */     
/*     */     public int getIndex() {
/* 306 */       return this.index;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 311 */       return this.id;
/*     */     }
/*     */     
/*     */     public Text getText() {
/* 315 */       return this.text;
/*     */     }
/*     */ 
/*     */     
/*     */     public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 320 */       DyeColor dyeColor = (DyeColor)components.getOrDefault(DataComponentTypes.TROPICAL_FISH_BASE_COLOR, TropicalFishEntity.DEFAULT_VARIANT.baseColor());
/* 321 */       DyeColor dyeColor2 = (DyeColor)components.getOrDefault(DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR, TropicalFishEntity.DEFAULT_VARIANT.patternColor());
/* 322 */       Formatting[] formattings = { Formatting.ITALIC, Formatting.GRAY };
/* 323 */       int i = TropicalFishEntity.COMMON_VARIANTS.indexOf(new TropicalFishEntity.Variant(this, dyeColor, dyeColor2));
/* 324 */       if (i != -1) {
/* 325 */         textConsumer.accept(Text.translatable(TropicalFishEntity.getToolTipForVariant(i)).formatted(formattings)); return;
/*     */       } 
/* 327 */       textConsumer.accept(this.text.copyContentOnly().formatted(formattings));
/* 328 */       MutableText mutableText = Text.translatable("color.minecraft." + dyeColor.getId());
/* 329 */       if (dyeColor != dyeColor2) {
/* 330 */         mutableText.append(", ").append((Text)Text.translatable("color.minecraft." + dyeColor2.getId()));
/*     */       }
/*     */       
/* 333 */       mutableText.formatted(formattings);
/* 334 */       textConsumer.accept(mutableText);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   public enum Size { SMALL(0),
/*     */     LARGE(1);
/*     */     final int index;
/*     */     
/*     */     Size(int index) {
/* 346 */       this.index = index;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class TropicalFishData extends SchoolingFishEntity.FishData {
/*     */     final TropicalFishEntity.Variant variant;
/*     */     
/*     */     TropicalFishData(TropicalFishEntity leader, TropicalFishEntity.Variant variant) {
/* 354 */       super(leader);
/* 355 */       this.variant = variant;
/*     */     } }
/*     */   
/*     */   public static final class Variant extends Record {
/*     */     private final TropicalFishEntity.Pattern pattern;
/*     */     private final DyeColor baseColor;
/*     */     
/*     */     public Variant(int id) {
/* 363 */       this(TropicalFishEntity.getVariety(id), TropicalFishEntity.getBaseColor(id), TropicalFishEntity.getPatternColor(id));
/*     */     }
/*     */     private final DyeColor patternColor; public static final Codec<Variant> CODEC = Codec.INT.xmap(Variant::new, Variant::getId);
/*     */     public int getId() {
/* 367 */       return TropicalFishEntity.getVariantId(this.pattern, this.baseColor, this.patternColor);
/*     */     }
/*     */     
/*     */     public Variant(TropicalFishEntity.Pattern pattern, DyeColor dyeColor, DyeColor dyeColor2) {
/*     */       this.pattern = pattern;
/*     */       this.baseColor = dyeColor;
/*     */       this.patternColor = dyeColor2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/passive/TropicalFishEntity$Variant;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public TropicalFishEntity.Pattern pattern() {
/*     */       return this.pattern;
/*     */     }
/*     */     
/*     */     public DyeColor baseColor() {
/*     */       return this.baseColor;
/*     */     }
/*     */     
/*     */     public DyeColor patternColor() {
/*     */       return this.patternColor;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TropicalFishEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
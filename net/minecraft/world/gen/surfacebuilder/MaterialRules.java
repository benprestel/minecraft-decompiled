/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.VerticalSurfaceType;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSplitter;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.HeightContext;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MaterialRules {
/*     */   public static final MaterialCondition STONE_DEPTH_FLOOR = stoneDepth(0, false, VerticalSurfaceType.FLOOR);
/*     */   public static final MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH = stoneDepth(0, true, VerticalSurfaceType.FLOOR);
/*     */   public static final MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_6 = stoneDepth(0, true, 6, VerticalSurfaceType.FLOOR);
/*     */   public static final MaterialCondition STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_30 = stoneDepth(0, true, 30, VerticalSurfaceType.FLOOR);
/*     */   public static final MaterialCondition STONE_DEPTH_CEILING = stoneDepth(0, false, VerticalSurfaceType.CEILING);
/*     */   public static final MaterialCondition STONE_DEPTH_CEILING_WITH_SURFACE_DEPTH = stoneDepth(0, true, VerticalSurfaceType.CEILING);
/*     */   
/*     */   public static MaterialCondition stoneDepth(int offset, boolean addSurfaceDepth, VerticalSurfaceType verticalSurfaceType) {
/*  48 */     return new StoneDepthMaterialCondition(offset, addSurfaceDepth, 0, verticalSurfaceType);
/*     */   }
/*     */   
/*     */   public static MaterialCondition stoneDepth(int offset, boolean addSurfaceDepth, int secondaryDepthRange, VerticalSurfaceType verticalSurfaceType) {
/*  52 */     return new StoneDepthMaterialCondition(offset, addSurfaceDepth, secondaryDepthRange, verticalSurfaceType);
/*     */   }
/*     */   
/*     */   public static MaterialCondition not(MaterialCondition target) {
/*  56 */     return new NotMaterialCondition(target);
/*     */   }
/*     */   
/*     */   public static MaterialCondition aboveY(YOffset anchor, int runDepthMultiplier) {
/*  60 */     return new AboveYMaterialCondition(anchor, runDepthMultiplier, false);
/*     */   }
/*     */   
/*     */   public static MaterialCondition aboveYWithStoneDepth(YOffset anchor, int runDepthMultiplier) {
/*  64 */     return new AboveYMaterialCondition(anchor, runDepthMultiplier, true);
/*     */   }
/*     */   
/*     */   public static MaterialCondition water(int offset, int runDepthMultiplier) {
/*  68 */     return new WaterMaterialCondition(offset, runDepthMultiplier, false);
/*     */   }
/*     */   
/*     */   public static MaterialCondition waterWithStoneDepth(int offset, int runDepthMultiplier) {
/*  72 */     return new WaterMaterialCondition(offset, runDepthMultiplier, true);
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   public static MaterialCondition biome(RegistryKey<Biome>... biomes) {
/*  77 */     return biome(List.of(biomes));
/*     */   }
/*     */   
/*     */   private static BiomeMaterialCondition biome(List<RegistryKey<Biome>> biomes) {
/*  81 */     return new BiomeMaterialCondition(biomes);
/*     */   }
/*     */   
/*     */   public static MaterialCondition noiseThreshold(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise, double min) {
/*  85 */     return noiseThreshold(noise, min, Double.MAX_VALUE);
/*     */   }
/*     */   
/*     */   public static MaterialCondition noiseThreshold(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise, double min, double max) {
/*  89 */     return new NoiseThresholdMaterialCondition(noise, min, max);
/*     */   }
/*     */   
/*     */   public static MaterialCondition verticalGradient(String id, YOffset trueAtAndBelow, YOffset falseAtAndAbove) {
/*  93 */     return new VerticalGradientMaterialCondition(Identifier.of(id), trueAtAndBelow, falseAtAndAbove);
/*     */   }
/*     */   
/*     */   public static MaterialCondition steepSlope() {
/*  97 */     return SteepMaterialCondition.INSTANCE;
/*     */   }
/*     */   
/*     */   public static MaterialCondition hole() {
/* 101 */     return HoleMaterialCondition.INSTANCE;
/*     */   }
/*     */   
/*     */   public static MaterialCondition surface() {
/* 105 */     return SurfaceMaterialCondition.INSTANCE;
/*     */   }
/*     */   
/*     */   public static MaterialCondition temperature() {
/* 109 */     return TemperatureMaterialCondition.INSTANCE;
/*     */   }
/*     */   
/*     */   public static MaterialRule condition(MaterialCondition condition, MaterialRule rule) {
/* 113 */     return new ConditionMaterialRule(condition, rule);
/*     */   }
/*     */   
/*     */   public static MaterialRule sequence(MaterialRule... rules) {
/* 117 */     if (rules.length == 0) {
/* 118 */       throw new IllegalArgumentException("Need at least 1 rule for a sequence");
/*     */     }
/* 120 */     return new SequenceMaterialRule(Arrays.asList(rules));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MaterialRule block(BlockState state) {
/* 125 */     return new BlockMaterialRule(state);
/*     */   }
/*     */   
/*     */   public static MaterialRule terracottaBands() {
/* 129 */     return TerracottaBandsMaterialRule.INSTANCE;
/*     */   }
/*     */   
/*     */   static <A> MapCodec<? extends A> register(Registry<MapCodec<? extends A>> registry, String id, CodecHolder<? extends A> codecHolder) {
/* 133 */     return (MapCodec<? extends A>)Registry.register(registry, id, codecHolder.codec());
/*     */   }
/*     */   private static final class AboveYMaterialCondition extends Record implements MaterialCondition { final YOffset anchor; final int surfaceDepthMultiplier; final boolean addStoneDepth;
/*     */     static final CodecHolder<AboveYMaterialCondition> CODEC;
/*     */     
/*     */     static {
/* 139 */       CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("anchor").forGetter(AboveYMaterialCondition::anchor), (App)Codec.intRange(-20, 20).fieldOf("surface_depth_multiplier").forGetter(AboveYMaterialCondition::surfaceDepthMultiplier), (App)Codec.BOOL.fieldOf("add_stone_depth").forGetter(AboveYMaterialCondition::addStoneDepth)).apply((Applicative)instance, AboveYMaterialCondition::new)));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 150 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     class AboveYPredicate
/*     */       extends MaterialRules.FullLazyAbstractPredicate {
/*     */       AboveYPredicate(MaterialRules.AboveYMaterialCondition aboveYMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/* 156 */         super(materialRuleContext);
/*     */       }
/*     */ 
/*     */       
/*     */       protected boolean test() {
/* 161 */         return (this.context.blockY + (this.field_35268.addStoneDepth ? this.context.stoneDepthAbove : 0) >= this.field_35268.anchor.getY(this.context.heightContext) + this.context.runDepth * this.field_35268.surfaceDepthMultiplier);
/*     */       }
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 166 */       return new AboveYPredicate(this, materialRuleContext);
/*     */     } AboveYMaterialCondition(YOffset yOffset, int i, boolean bl) { this.anchor = yOffset; this.surfaceDepthMultiplier = i; this.addStoneDepth = bl; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public YOffset anchor() { return this.anchor; } public int surfaceDepthMultiplier() { return this.surfaceDepthMultiplier; }
/*     */     public boolean addStoneDepth() { return this.addStoneDepth; } }
/*     */   class AboveYPredicate extends FullLazyAbstractPredicate { AboveYPredicate(MaterialRules.AboveYMaterialCondition aboveYMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) { super(materialRuleContext); }
/*     */     protected boolean test() { return (this.context.blockY + (this.field_35268.addStoneDepth ? this.context.stoneDepthAbove : 0) >= this.field_35268.anchor.getY(this.context.heightContext) + this.context.runDepth * this.field_35268.surfaceDepthMultiplier); } }
/*     */   private static final class BiomeMaterialCondition implements MaterialCondition { static final CodecHolder<BiomeMaterialCondition> CODEC; private final List<RegistryKey<Biome>> biomes; final Predicate<RegistryKey<Biome>> predicate;
/* 172 */     static { CODEC = CodecHolder.of(RegistryKey.createCodec(RegistryKeys.BIOME).listOf().fieldOf("biome_is").xmap(MaterialRules::biome, biomeMaterialCondition -> biomeMaterialCondition.biomes)); }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     BiomeMaterialCondition(List<RegistryKey<Biome>> biomes) {
/* 178 */       this.biomes = biomes;
/* 179 */       Objects.requireNonNull(Set.copyOf(biomes)); this.predicate = Set.copyOf(biomes)::contains;
/*     */     }
/*     */ 
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 184 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     class BiomePredicate
/*     */       extends MaterialRules.FullLazyAbstractPredicate {
/*     */       BiomePredicate(MaterialRules.BiomeMaterialCondition biomeMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/* 190 */         super(materialRuleContext);
/*     */       }
/*     */ 
/*     */       
/*     */       protected boolean test() {
/* 195 */         return ((RegistryEntry)this.context.biomeSupplier.get()).matches(this.field_35230.predicate);
/*     */       } }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 199 */       return new BiomePredicate(this, materialRuleContext);
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 203 */       if (this == o) {
/* 204 */         return true;
/*     */       }
/* 206 */       if (o instanceof BiomeMaterialCondition) { BiomeMaterialCondition biomeMaterialCondition = (BiomeMaterialCondition)o; return this.biomes.equals(biomeMaterialCondition.biomes); }  return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 211 */       return this.biomes.hashCode();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 215 */       return "BiomeConditionSource[biomes=" + String.valueOf(this.biomes) + "]";
/*     */     } }
/*     */   class BiomePredicate extends FullLazyAbstractPredicate { BiomePredicate(MaterialRules.BiomeMaterialCondition biomeMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/*     */       super(materialRuleContext);
/*     */     }
/*     */     protected boolean test() {
/*     */       return ((RegistryEntry)this.context.biomeSupplier.get()).matches(this.field_35230.predicate);
/*     */     } }
/*     */   private static final class BlockMaterialRule extends Record implements MaterialRule { private final BlockState resultState; private final MaterialRules.SimpleBlockStateRule rule;
/*     */     static final CodecHolder<BlockMaterialRule> CODEC = CodecHolder.of(BlockState.CODEC.xmap(BlockMaterialRule::new, BlockMaterialRule::resultState).fieldOf("result_state"));
/*     */     
/*     */     BlockMaterialRule(BlockState resultState) {
/* 227 */       this(resultState, new MaterialRules.SimpleBlockStateRule(resultState));
/*     */     } private BlockMaterialRule(BlockState blockState, MaterialRules.SimpleBlockStateRule simpleBlockStateRule) {
/*     */       this.resultState = blockState;
/*     */       this.rule = simpleBlockStateRule;
/*     */     } public CodecHolder<? extends MaterialRules.MaterialRule> codec() {
/* 232 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 236 */       return this.rule;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$BlockMaterialRule;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public BlockState resultState() {
/*     */       return this.resultState;
/*     */     }
/*     */     public MaterialRules.SimpleBlockStateRule rule() {
/*     */       return this.rule;
/*     */     } }
/*     */   private static final class ConditionMaterialRule extends Record implements MaterialRule { private final MaterialRules.MaterialCondition ifTrue; private final MaterialRules.MaterialRule thenRun; static final CodecHolder<ConditionMaterialRule> CODEC;
/*     */     static {
/* 255 */       CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)MaterialRules.MaterialCondition.CODEC.fieldOf("if_true").forGetter(ConditionMaterialRule::ifTrue), (App)MaterialRules.MaterialRule.CODEC.fieldOf("then_run").forGetter(ConditionMaterialRule::thenRun)).apply((Applicative)instance, ConditionMaterialRule::new)));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialRule> codec() {
/* 265 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext)
/*     */     {
/* 270 */       return new MaterialRules.ConditionalBlockStateRule(this.ifTrue.apply(materialRuleContext), this.thenRun.apply(materialRuleContext));
/*     */     } ConditionMaterialRule(MaterialRules.MaterialCondition materialCondition, MaterialRules.MaterialRule materialRule) { this.ifTrue = materialCondition;
/*     */       this.thenRun = materialRule; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionMaterialRule;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public MaterialRules.MaterialCondition ifTrue() { return this.ifTrue; }
/*     */     public MaterialRules.MaterialRule thenRun() {
/*     */       return this.thenRun;
/*     */     } }
/*     */   private static final class ConditionalBlockStateRule extends Record implements BlockStateRule { private final MaterialRules.BooleanSupplier condition; private final MaterialRules.BlockStateRule followup;
/*     */     ConditionalBlockStateRule(MaterialRules.BooleanSupplier booleanSupplier, MaterialRules.BlockStateRule blockStateRule) {
/*     */       this.condition = booleanSupplier;
/*     */       this.followup = blockStateRule;
/*     */     }
/*     */     @Nullable
/* 283 */     public BlockState tryApply(int i, int j, int k) { return !this.condition.get() ? null : this.followup.tryApply(i, j, k); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$ConditionalBlockStateRule;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public MaterialRules.BooleanSupplier condition() { return this.condition; }
/*     */     public MaterialRules.BlockStateRule followup() { return this.followup; } }
/*     */   private static abstract class FullLazyAbstractPredicate extends LazyAbstractPredicate { protected FullLazyAbstractPredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 289 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected long getCurrentUniqueValue() {
/* 294 */       return this.context.uniquePosValue;
/*     */     } }
/*     */ 
/*     */   
/*     */   private enum HoleMaterialCondition
/*     */     implements MaterialCondition
/*     */   {
/*     */     INSTANCE;
/*     */     static final CodecHolder<HoleMaterialCondition> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 305 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 309 */       return materialRuleContext.negativeRunDepthPredicate;
/*     */     }
/*     */     static {
/*     */     
/*     */     } }
/*     */   private static abstract class HorizontalLazyAbstractPredicate extends LazyAbstractPredicate { protected HorizontalLazyAbstractPredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 315 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected long getCurrentUniqueValue() {
/* 320 */       return this.context.uniqueHorizontalPosValue;
/*     */     } }
/*     */   private static final class InvertedBooleanSupplier extends Record implements BooleanSupplier { private final MaterialRules.BooleanSupplier target;
/*     */     InvertedBooleanSupplier(MaterialRules.BooleanSupplier booleanSupplier) {
/*     */       this.target = booleanSupplier;
/*     */     }
/*     */     public boolean get() {
/* 327 */       return !this.target.get();
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$InvertedBooleanSupplier;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public MaterialRules.BooleanSupplier target() {
/*     */       return this.target;
/*     */     } } private static abstract class LazyAbstractPredicate implements BooleanSupplier { protected final MaterialRules.MaterialRuleContext context; private long uniqueValue; @Nullable
/*     */     Boolean result; protected LazyAbstractPredicate(MaterialRules.MaterialRuleContext context) {
/* 338 */       this.context = context;
/* 339 */       this.uniqueValue = getCurrentUniqueValue() - 1L;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean get() {
/* 344 */       long l = getCurrentUniqueValue();
/* 345 */       if (l == this.uniqueValue) {
/* 346 */         if (this.result == null) {
/* 347 */           throw new IllegalStateException("Update triggered but the result is null");
/*     */         }
/* 349 */         return this.result.booleanValue();
/*     */       } 
/*     */       
/* 352 */       this.uniqueValue = l;
/* 353 */       this.result = Boolean.valueOf(test());
/* 354 */       return this.result.booleanValue();
/*     */     }
/*     */ 
/*     */     
/*     */     protected abstract long getCurrentUniqueValue();
/*     */ 
/*     */     
/*     */     protected abstract boolean test(); }
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface MaterialCondition
/*     */     extends Function<MaterialRuleContext, BooleanSupplier>
/*     */   {
/*     */     public static final Codec<MaterialCondition> CODEC;
/*     */ 
/*     */     
/*     */     static {
/* 372 */       CODEC = Registries.MATERIAL_CONDITION.getCodec().dispatch(materialCondition -> materialCondition.codec().codec(), Function.identity());
/*     */     } CodecHolder<? extends MaterialCondition> codec();
/*     */     static MapCodec<? extends MaterialCondition> registerAndGetDefault(Registry<MapCodec<? extends MaterialCondition>> registry) {
/* 375 */       MaterialRules.register(registry, "biome", (CodecHolder)MaterialRules.BiomeMaterialCondition.CODEC);
/* 376 */       MaterialRules.register(registry, "noise_threshold", (CodecHolder)MaterialRules.NoiseThresholdMaterialCondition.CODEC);
/* 377 */       MaterialRules.register(registry, "vertical_gradient", (CodecHolder)MaterialRules.VerticalGradientMaterialCondition.CODEC);
/* 378 */       MaterialRules.register(registry, "y_above", (CodecHolder)MaterialRules.AboveYMaterialCondition.CODEC);
/* 379 */       MaterialRules.register(registry, "water", (CodecHolder)MaterialRules.WaterMaterialCondition.CODEC);
/* 380 */       MaterialRules.register(registry, "temperature", (CodecHolder)MaterialRules.TemperatureMaterialCondition.CODEC);
/* 381 */       MaterialRules.register(registry, "steep", (CodecHolder)MaterialRules.SteepMaterialCondition.CODEC);
/* 382 */       MaterialRules.register(registry, "not", (CodecHolder)MaterialRules.NotMaterialCondition.CODEC);
/* 383 */       MaterialRules.register(registry, "hole", (CodecHolder)MaterialRules.HoleMaterialCondition.CODEC);
/* 384 */       MaterialRules.register(registry, "above_preliminary_surface", (CodecHolder)MaterialRules.SurfaceMaterialCondition.CODEC);
/* 385 */       return MaterialRules.register(registry, "stone_depth", (CodecHolder)MaterialRules.StoneDepthMaterialCondition.CODEC);
/*     */     } }
/*     */   
/*     */   public static interface MaterialRule extends Function<MaterialRuleContext, BlockStateRule> {
/*     */     public static final Codec<MaterialRule> CODEC;
/*     */     
/*     */     static {
/* 392 */       CODEC = Registries.MATERIAL_RULE.getCodec().dispatch(materialRule -> materialRule.codec().codec(), Function.identity());
/*     */     } CodecHolder<? extends MaterialRule> codec();
/*     */     static MapCodec<? extends MaterialRule> registerAndGetDefault(Registry<MapCodec<? extends MaterialRule>> registry) {
/* 395 */       MaterialRules.register(registry, "bandlands", (CodecHolder)MaterialRules.TerracottaBandsMaterialRule.CODEC);
/* 396 */       MaterialRules.register(registry, "block", (CodecHolder)MaterialRules.BlockMaterialRule.CODEC);
/* 397 */       MaterialRules.register(registry, "sequence", (CodecHolder)MaterialRules.SequenceMaterialRule.CODEC);
/* 398 */       return MaterialRules.register(registry, "condition", (CodecHolder)MaterialRules.ConditionMaterialRule.CODEC);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected static final class MaterialRuleContext
/*     */   {
/*     */     private static final int field_36274 = 8;
/*     */     
/*     */     private static final int field_36275 = 4;
/*     */     
/*     */     private static final int field_36276 = 16;
/*     */     
/*     */     private static final int field_36277 = 15;
/*     */     
/*     */     final SurfaceBuilder surfaceBuilder;
/*     */     
/*     */     final MaterialRules.BooleanSupplier biomeTemperaturePredicate;
/*     */     
/*     */     final MaterialRules.BooleanSupplier steepSlopePredicate;
/*     */     
/*     */     final MaterialRules.BooleanSupplier negativeRunDepthPredicate;
/*     */     
/*     */     final MaterialRules.BooleanSupplier surfacePredicate;
/*     */     final NoiseConfig noiseConfig;
/*     */     final Chunk chunk;
/*     */     private final ChunkNoiseSampler chunkNoiseSampler;
/*     */     private final Function<BlockPos, RegistryEntry<Biome>> posToBiome;
/*     */     final HeightContext heightContext;
/*     */     private long packedChunkPos;
/*     */     private final int[] estimatedSurfaceHeights;
/*     */     long uniqueHorizontalPosValue;
/*     */     int blockX;
/*     */     int blockZ;
/*     */     int runDepth;
/*     */     private long field_35677;
/*     */     private double secondaryDepth;
/*     */     private long field_35679;
/*     */     private int surfaceMinY;
/*     */     long uniquePosValue;
/*     */     final BlockPos.Mutable pos;
/*     */     Supplier<RegistryEntry<Biome>> biomeSupplier;
/*     */     int blockY;
/*     */     int fluidHeight;
/*     */     int stoneDepthBelow;
/*     */     int stoneDepthAbove;
/*     */     
/*     */     protected MaterialRuleContext(SurfaceBuilder surfaceBuilder, NoiseConfig noiseConfig, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Registry<Biome> biomeRegistry, HeightContext heightContext) {
/* 446 */       this.biomeTemperaturePredicate = new BiomeTemperaturePredicate(this); this.steepSlopePredicate = new SteepSlopePredicate(this); this.negativeRunDepthPredicate = new NegativeRunDepthPredicate(this); this.surfacePredicate = new SurfacePredicate(this); this.packedChunkPos = Long.MAX_VALUE; this.estimatedSurfaceHeights = new int[4]; this.uniqueHorizontalPosValue = -9223372036854775807L; this.field_35677 = this.uniqueHorizontalPosValue - 1L; this.field_35679 = this.uniqueHorizontalPosValue - 1L; this.uniquePosValue = -9223372036854775807L; this.pos = new BlockPos.Mutable(); this.surfaceBuilder = surfaceBuilder;
/* 447 */       this.noiseConfig = noiseConfig;
/* 448 */       this.chunk = chunk;
/* 449 */       this.chunkNoiseSampler = chunkNoiseSampler;
/* 450 */       this.posToBiome = posToBiome;
/* 451 */       this.heightContext = heightContext;
/*     */     }
/*     */     
/*     */     protected void initHorizontalContext(int blockX, int blockZ) {
/* 455 */       this.uniqueHorizontalPosValue++;
/* 456 */       this.uniquePosValue++;
/* 457 */       this.blockX = blockX;
/* 458 */       this.blockZ = blockZ;
/* 459 */       this.runDepth = this.surfaceBuilder.sampleRunDepth(blockX, blockZ);
/*     */     }
/*     */     
/*     */     protected void initVerticalContext(int stoneDepthAbove, int stoneDepthBelow, int fluidHeight, int blockX, int blockY, int blockZ) {
/* 463 */       this.uniquePosValue++;
/* 464 */       this.biomeSupplier = (Supplier<RegistryEntry<Biome>>)Suppliers.memoize(() -> (RegistryEntry)this.posToBiome.apply(this.pos.set(i, j, k)));
/* 465 */       this.blockY = blockY;
/* 466 */       this.fluidHeight = fluidHeight;
/* 467 */       this.stoneDepthBelow = stoneDepthBelow;
/* 468 */       this.stoneDepthAbove = stoneDepthAbove;
/*     */     }
/*     */     
/*     */     protected double getSecondaryDepth() {
/* 472 */       if (this.field_35677 != this.uniqueHorizontalPosValue) {
/* 473 */         this.field_35677 = this.uniqueHorizontalPosValue;
/* 474 */         this.secondaryDepth = this.surfaceBuilder.sampleSecondaryDepth(this.blockX, this.blockZ);
/*     */       } 
/*     */       
/* 477 */       return this.secondaryDepth;
/*     */     }
/*     */     
/*     */     public int getSeaLevel() {
/* 481 */       return this.surfaceBuilder.getSeaLevel();
/*     */     }
/*     */     
/*     */     private static int blockToChunkCoord(int blockCoord) {
/* 485 */       return blockCoord >> 4;
/*     */     }
/*     */     
/*     */     private static int chunkToBlockCoord(int chunkCoord) {
/* 489 */       return chunkCoord << 4;
/*     */     }
/*     */     
/*     */     protected int estimateSurfaceHeight() {
/* 493 */       if (this.field_35679 != this.uniqueHorizontalPosValue) {
/* 494 */         this.field_35679 = this.uniqueHorizontalPosValue;
/* 495 */         int i = blockToChunkCoord(this.blockX);
/* 496 */         int j = blockToChunkCoord(this.blockZ);
/* 497 */         long l = ChunkPos.toLong(i, j);
/* 498 */         if (this.packedChunkPos != l) {
/* 499 */           this.packedChunkPos = l;
/* 500 */           this.estimatedSurfaceHeights[0] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i), chunkToBlockCoord(j));
/* 501 */           this.estimatedSurfaceHeights[1] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i + 1), chunkToBlockCoord(j));
/* 502 */           this.estimatedSurfaceHeights[2] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i), chunkToBlockCoord(j + 1));
/* 503 */           this.estimatedSurfaceHeights[3] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i + 1), chunkToBlockCoord(j + 1));
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 508 */         int k = MathHelper.floor(MathHelper.lerp2(((this.blockX & 0xF) / 16.0F), ((this.blockZ & 0xF) / 16.0F), this.estimatedSurfaceHeights[0], this.estimatedSurfaceHeights[1], this.estimatedSurfaceHeights[2], this.estimatedSurfaceHeights[3]));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 516 */         this.surfaceMinY = k + this.runDepth - 8;
/*     */       } 
/*     */       
/* 519 */       return this.surfaceMinY;
/*     */     }
/*     */     
/*     */     private static class BiomeTemperaturePredicate extends MaterialRules.FullLazyAbstractPredicate {
/*     */       BiomeTemperaturePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 524 */         super(materialRuleContext);
/*     */       }
/*     */ 
/*     */       
/*     */       protected boolean test() {
/* 529 */         return ((Biome)((RegistryEntry)this.context.biomeSupplier.get()).value()).isCold((BlockPos)this.context.pos.set(this.context.blockX, this.context.blockY, this.context.blockZ), this.context.getSeaLevel());
/*     */       }
/*     */     }
/*     */     
/*     */     private static final class NegativeRunDepthPredicate
/*     */       extends MaterialRules.HorizontalLazyAbstractPredicate {
/*     */       NegativeRunDepthPredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 536 */         super(materialRuleContext);
/*     */       }
/*     */ 
/*     */       
/*     */       protected boolean test() {
/* 541 */         return (this.context.runDepth <= 0);
/*     */       }
/*     */     }
/*     */     
/*     */     private static class SteepSlopePredicate extends MaterialRules.HorizontalLazyAbstractPredicate {
/*     */       SteepSlopePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 547 */         super(materialRuleContext);
/*     */       }
/*     */ 
/*     */       
/*     */       protected boolean test() {
/* 552 */         int i = this.context.blockX & 0xF;
/* 553 */         int j = this.context.blockZ & 0xF;
/* 554 */         int k = Math.max(j - 1, 0);
/* 555 */         int l = Math.min(j + 1, 15);
/* 556 */         Chunk chunk = this.context.chunk;
/* 557 */         int m = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, k);
/* 558 */         int n = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, l);
/* 559 */         if (n >= m + 4) {
/* 560 */           return true;
/*     */         }
/* 562 */         int o = Math.max(i - 1, 0);
/* 563 */         int p = Math.min(i + 1, 15);
/* 564 */         int q = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, o, j);
/* 565 */         int r = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, p, j);
/* 566 */         return (q >= r + 4);
/*     */       }
/*     */     }
/*     */     
/*     */     private final class SurfacePredicate implements MaterialRules.BooleanSupplier
/*     */     {
/*     */       SurfacePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {}
/*     */       
/* 574 */       public boolean get() { return (this.field_35621.blockY >= this.field_35621.estimateSurfaceHeight()); } } } private static class BiomeTemperaturePredicate extends FullLazyAbstractPredicate { BiomeTemperaturePredicate(MaterialRules.MaterialRuleContext materialRuleContext) { super(materialRuleContext); } protected boolean test() { return ((Biome)((RegistryEntry)this.context.biomeSupplier.get()).value()).isCold((BlockPos)this.context.pos.set(this.context.blockX, this.context.blockY, this.context.blockZ), this.context.getSeaLevel()); } } private static final class NegativeRunDepthPredicate extends HorizontalLazyAbstractPredicate { NegativeRunDepthPredicate(MaterialRules.MaterialRuleContext materialRuleContext) { super(materialRuleContext); } protected boolean test() { return (this.context.runDepth <= 0); } } private static class SteepSlopePredicate extends HorizontalLazyAbstractPredicate { SteepSlopePredicate(MaterialRules.MaterialRuleContext materialRuleContext) { super(materialRuleContext); } protected boolean test() { int i = this.context.blockX & 0xF; int j = this.context.blockZ & 0xF; int k = Math.max(j - 1, 0); int l = Math.min(j + 1, 15); Chunk chunk = this.context.chunk; int m = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, k); int n = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, l); if (n >= m + 4) return true;  int o = Math.max(i - 1, 0); int p = Math.min(i + 1, 15); int q = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, o, j); int r = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, p, j); return (q >= r + 4); } } private final class SurfacePredicate implements BooleanSupplier { SurfacePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {} public boolean get() { return (this.field_35621.blockY >= this.field_35621.estimateSurfaceHeight()); }
/*     */      }
/*     */   
/*     */   private static final class NoiseThresholdMaterialCondition extends Record implements MaterialCondition { private final RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise;
/*     */     final double minThreshold;
/*     */     final double maxThreshold;
/*     */     static final CodecHolder<NoiseThresholdMaterialCondition> CODEC;
/*     */     
/*     */     static {
/* 583 */       CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.NOISE_PARAMETERS).fieldOf("noise").forGetter(NoiseThresholdMaterialCondition::noise), (App)Codec.DOUBLE.fieldOf("min_threshold").forGetter(NoiseThresholdMaterialCondition::minThreshold), (App)Codec.DOUBLE.fieldOf("max_threshold").forGetter(NoiseThresholdMaterialCondition::maxThreshold)).apply((Applicative)instance, NoiseThresholdMaterialCondition::new)));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 594 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 598 */       DoublePerlinNoiseSampler doublePerlinNoiseSampler = materialRuleContext.noiseConfig.getOrCreateSampler(this.noise);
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
/* 612 */       return new NoiseThresholdPredicate(this, materialRuleContext, doublePerlinNoiseSampler);
/*     */     } NoiseThresholdMaterialCondition(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> registryKey, double d, double e) { this.noise = registryKey; this.minThreshold = d; this.maxThreshold = e; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NoiseThresholdMaterialCondition;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noise() { return this.noise; }
/*     */     public double minThreshold() { return this.minThreshold; }
/*     */     public double maxThreshold() { return this.maxThreshold; }
/*     */     class NoiseThresholdPredicate extends MaterialRules.HorizontalLazyAbstractPredicate {
/*     */       NoiseThresholdPredicate(MaterialRules.NoiseThresholdMaterialCondition noiseThresholdMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, DoublePerlinNoiseSampler doublePerlinNoiseSampler) { super(materialRuleContext); }
/*     */       protected boolean test() { double d = this.field_35249.sample(this.context.blockX, 0.0D, this.context.blockZ); return (d >= this.field_35250.minThreshold && d <= this.field_35250.maxThreshold); } } }
/*     */   class NoiseThresholdPredicate extends HorizontalLazyAbstractPredicate { NoiseThresholdPredicate(MaterialRules.NoiseThresholdMaterialCondition noiseThresholdMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, DoublePerlinNoiseSampler doublePerlinNoiseSampler) { super(materialRuleContext); }
/*     */     protected boolean test() { double d = this.field_35249.sample(this.context.blockX, 0.0D, this.context.blockZ); return (d >= this.field_35250.minThreshold && d <= this.field_35250.maxThreshold); } }
/*     */   private static final class NotMaterialCondition extends Record implements MaterialCondition { private final MaterialRules.MaterialCondition target; static final CodecHolder<NotMaterialCondition> CODEC = CodecHolder.of(MaterialRules.MaterialCondition.CODEC.xmap(NotMaterialCondition::new, NotMaterialCondition::target).fieldOf("invert"));
/*     */     NotMaterialCondition(MaterialRules.MaterialCondition materialCondition) { this.target = materialCondition; }
/* 625 */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { return (CodecHolder)CODEC; }
/*     */ 
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 629 */       return new MaterialRules.InvertedBooleanSupplier(this.target.apply(materialRuleContext)); } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$NotMaterialCondition;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public MaterialRules.MaterialCondition target() {
/*     */       return this.target;
/*     */     } } private static final class SequenceBlockStateRule extends Record implements BlockStateRule { private final List<MaterialRules.BlockStateRule> rules; SequenceBlockStateRule(List<MaterialRules.BlockStateRule> list) {
/*     */       this.rules = list;
/*     */     } @Nullable
/*     */     public BlockState tryApply(int i, int j, int k) {
/* 641 */       for (MaterialRules.BlockStateRule blockStateRule : this.rules) {
/* 642 */         BlockState blockState = blockStateRule.tryApply(i, j, k);
/* 643 */         if (blockState != null) {
/* 644 */           return blockState;
/*     */         }
/*     */       } 
/*     */       
/* 648 */       return null;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceBlockStateRule;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public List<MaterialRules.BlockStateRule> rules() {
/*     */       return this.rules;
/*     */     } } private static final class SequenceMaterialRule extends Record implements MaterialRule { private final List<MaterialRules.MaterialRule> sequence; static final CodecHolder<SequenceMaterialRule> CODEC = CodecHolder.of(MaterialRules.MaterialRule.CODEC.listOf().xmap(SequenceMaterialRule::new, SequenceMaterialRule::sequence).fieldOf("sequence"));
/*     */     SequenceMaterialRule(List<MaterialRules.MaterialRule> list) {
/*     */       this.sequence = list;
/*     */     }
/*     */     public CodecHolder<? extends MaterialRules.MaterialRule> codec() {
/* 662 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 666 */       if (this.sequence.size() == 1) {
/* 667 */         return ((MaterialRules.MaterialRule)this.sequence.get(0)).apply(materialRuleContext);
/*     */       }
/* 669 */       ImmutableList.Builder<MaterialRules.BlockStateRule> builder = ImmutableList.builder();
/*     */       
/* 671 */       for (MaterialRules.MaterialRule materialRule : this.sequence) {
/* 672 */         builder.add(materialRule.apply(materialRuleContext));
/*     */       }
/*     */       
/* 675 */       return new MaterialRules.SequenceBlockStateRule((List<MaterialRules.BlockStateRule>)builder.build()); } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SequenceMaterialRule;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public List<MaterialRules.MaterialRule> sequence() {
/*     */       return this.sequence;
/*     */     } } private static final class SimpleBlockStateRule extends Record implements BlockStateRule { private final BlockState state; SimpleBlockStateRule(BlockState blockState) {
/*     */       this.state = blockState;
/*     */     } public BlockState tryApply(int i, int j, int k) {
/* 686 */       return this.state;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$SimpleBlockStateRule;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public BlockState state() {
/*     */       return this.state;
/*     */     } } private enum SteepMaterialCondition implements MaterialCondition { INSTANCE; static final CodecHolder<SteepMaterialCondition> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 697 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 701 */       return materialRuleContext.steepSlopePredicate;
/*     */     }
/*     */     static {
/*     */     
/*     */     } }
/*     */   private static final class StoneDepthMaterialCondition extends Record implements MaterialCondition { final int offset; final boolean addSurfaceDepth; final int secondaryDepthRange; private final VerticalSurfaceType surfaceType; static final CodecHolder<StoneDepthMaterialCondition> CODEC;
/*     */     
/*     */     static {
/* 709 */       CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("offset").forGetter(StoneDepthMaterialCondition::offset), (App)Codec.BOOL.fieldOf("add_surface_depth").forGetter(StoneDepthMaterialCondition::addSurfaceDepth), (App)Codec.INT.fieldOf("secondary_depth_range").forGetter(StoneDepthMaterialCondition::secondaryDepthRange), (App)VerticalSurfaceType.CODEC.fieldOf("surface_type").forGetter(StoneDepthMaterialCondition::surfaceType)).apply((Applicative)instance, StoneDepthMaterialCondition::new)));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 721 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 725 */       boolean bl = (this.surfaceType == VerticalSurfaceType.CEILING);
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
/* 743 */       return new StoneDepthPredicate(this, materialRuleContext, bl);
/*     */     } StoneDepthMaterialCondition(int i, boolean bl, int j, VerticalSurfaceType verticalSurfaceType) { this.offset = i; this.addSurfaceDepth = bl; this.secondaryDepthRange = j; this.surfaceType = verticalSurfaceType; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$StoneDepthMaterialCondition;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public int offset() { return this.offset; }
/*     */     public boolean addSurfaceDepth() { return this.addSurfaceDepth; }
/*     */     public int secondaryDepthRange() { return this.secondaryDepthRange; }
/*     */     public VerticalSurfaceType surfaceType() { return this.surfaceType; }
/*     */     class StoneDepthPredicate extends MaterialRules.FullLazyAbstractPredicate {
/*     */       StoneDepthPredicate(MaterialRules.StoneDepthMaterialCondition stoneDepthMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, boolean bl) { super(materialRuleContext); }
/*     */       protected boolean test() { int i = this.field_35258 ? this.context.stoneDepthBelow : this.context.stoneDepthAbove; int j = this.field_35259.addSurfaceDepth ? this.context.runDepth : 0; int k = (this.field_35259.secondaryDepthRange == 0) ? 0 : (int)MathHelper.map(this.context.getSecondaryDepth(), -1.0D, 1.0D, 0.0D, this.field_35259.secondaryDepthRange); return (i <= 1 + this.field_35259.offset + j + k); } } }
/*     */   class StoneDepthPredicate extends FullLazyAbstractPredicate { StoneDepthPredicate(MaterialRules.StoneDepthMaterialCondition stoneDepthMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, boolean bl) { super(materialRuleContext); }
/*     */     protected boolean test() { int i = this.field_35258 ? this.context.stoneDepthBelow : this.context.stoneDepthAbove; int j = this.field_35259.addSurfaceDepth ? this.context.runDepth : 0; int k = (this.field_35259.secondaryDepthRange == 0) ? 0 : (int)MathHelper.map(this.context.getSecondaryDepth(), -1.0D, 1.0D, 0.0D, this.field_35259.secondaryDepthRange); return (i <= 1 + this.field_35259.offset + j + k); } }
/*     */   private enum SurfaceMaterialCondition implements MaterialCondition { INSTANCE; static final CodecHolder<SurfaceMaterialCondition> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/* 754 */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { return (CodecHolder)CODEC; }
/*     */ 
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 758 */       return materialRuleContext.surfacePredicate;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   private enum TemperatureMaterialCondition implements MaterialCondition { INSTANCE;
/*     */     static final CodecHolder<TemperatureMaterialCondition> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 769 */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 773 */       return materialRuleContext.biomeTemperaturePredicate;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   private enum TerracottaBandsMaterialRule implements MaterialRule { INSTANCE;
/*     */     static final CodecHolder<TerracottaBandsMaterialRule> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialRule> codec() {
/* 784 */       return (CodecHolder)CODEC;
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static {
/*     */     
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MaterialRules.BlockStateRule apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 869 */       Objects.requireNonNull(materialRuleContext.surfaceBuilder); return materialRuleContext.surfaceBuilder::getTerracottaBlock; } } private static final class VerticalGradientMaterialCondition extends Record implements MaterialCondition { private final Identifier randomName; private final YOffset trueAtAndBelow; private final YOffset falseAtAndAbove; static final CodecHolder<VerticalGradientMaterialCondition> CODEC; static { CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("random_name").forGetter(VerticalGradientMaterialCondition::randomName), (App)YOffset.OFFSET_CODEC.fieldOf("true_at_and_below").forGetter(VerticalGradientMaterialCondition::trueAtAndBelow), (App)YOffset.OFFSET_CODEC.fieldOf("false_at_and_above").forGetter(VerticalGradientMaterialCondition::falseAtAndAbove)).apply((Applicative)instance, VerticalGradientMaterialCondition::new))); } public CodecHolder<? extends MaterialRules.MaterialCondition> codec() { return (CodecHolder)CODEC; } public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { int i = trueAtAndBelow().getY(materialRuleContext.heightContext); int j = falseAtAndAbove().getY(materialRuleContext.heightContext); RandomSplitter randomSplitter = materialRuleContext.noiseConfig.getOrCreateRandomDeriver(randomName()); return new VerticalGradientPredicate(this, materialRuleContext, i, j, randomSplitter); } VerticalGradientMaterialCondition(Identifier identifier, YOffset yOffset, YOffset yOffset2) { this.randomName = identifier; this.trueAtAndBelow = yOffset; this.falseAtAndAbove = yOffset2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$VerticalGradientMaterialCondition;
/* 869 */       //   0	8	1	object	Ljava/lang/Object; } public Identifier randomName() { return this.randomName; } public YOffset trueAtAndBelow() { return this.trueAtAndBelow; } public YOffset falseAtAndAbove() { return this.falseAtAndAbove; } class VerticalGradientPredicate extends MaterialRules.FullLazyAbstractPredicate { VerticalGradientPredicate(MaterialRules.VerticalGradientMaterialCondition verticalGradientMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, int i, int j, RandomSplitter randomSplitter) { super(materialRuleContext); } protected boolean test() { int i = this.context.blockY; if (i <= this.field_35628) return true;  if (i >= this.field_35629) return false;  double d = MathHelper.map(i, this.field_35628, this.field_35629, 1.0D, 0.0D); Random random = this.field_35630.split(this.context.blockX, i, this.context.blockZ); return (random.nextFloat() < d); } } } class VerticalGradientPredicate extends FullLazyAbstractPredicate { VerticalGradientPredicate(MaterialRules.VerticalGradientMaterialCondition verticalGradientMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext, int i, int j, RandomSplitter randomSplitter) { super(materialRuleContext); } protected boolean test() { int i = this.context.blockY; if (i <= this.field_35628) return true;  if (i >= this.field_35629) return false;  double d = MathHelper.map(i, this.field_35628, this.field_35629, 1.0D, 0.0D); Random random = this.field_35630.split(this.context.blockX, i, this.context.blockZ); return (random.nextFloat() < d); } } private static final class WaterMaterialCondition extends Record implements MaterialCondition { public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) { return new WaterPredicate(this, materialRuleContext); }
/*     */ 
/*     */     
/*     */     final int offset;
/*     */     final int surfaceDepthMultiplier;
/*     */     final boolean addStoneDepth;
/*     */     static final CodecHolder<WaterMaterialCondition> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("offset").forGetter(WaterMaterialCondition::offset), (App)Codec.intRange(-20, 20).fieldOf("surface_depth_multiplier").forGetter(WaterMaterialCondition::surfaceDepthMultiplier), (App)Codec.BOOL.fieldOf("add_stone_depth").forGetter(WaterMaterialCondition::addStoneDepth)).apply((Applicative)instance, WaterMaterialCondition::new)));
/*     */     }
/*     */     
/*     */     public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/*     */       return (CodecHolder)CODEC;
/*     */     }
/*     */     
/*     */     class WaterPredicate extends MaterialRules.FullLazyAbstractPredicate {
/*     */       WaterPredicate(MaterialRules.WaterMaterialCondition waterMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/*     */         super(materialRuleContext);
/*     */       }
/*     */       
/*     */       protected boolean test() {
/*     */         return (this.context.fluidHeight == Integer.MIN_VALUE || this.context.blockY + (this.field_35265.addStoneDepth ? this.context.stoneDepthAbove : 0) >= this.context.fluidHeight + this.field_35265.offset + this.context.runDepth * this.field_35265.surfaceDepthMultiplier);
/*     */       }
/*     */     }
/*     */     
/*     */     WaterMaterialCondition(int i, int j, boolean bl) {
/*     */       this.offset = i;
/*     */       this.surfaceDepthMultiplier = j;
/*     */       this.addStoneDepth = bl;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$WaterMaterialCondition;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int offset() {
/*     */       return this.offset;
/*     */     }
/*     */     
/*     */     public int surfaceDepthMultiplier() {
/*     */       return this.surfaceDepthMultiplier;
/*     */     }
/*     */     
/*     */     public boolean addStoneDepth() {
/*     */       return this.addStoneDepth;
/*     */     } }
/*     */ 
/*     */   
/*     */   class WaterPredicate extends FullLazyAbstractPredicate {
/*     */     WaterPredicate(MaterialRules.WaterMaterialCondition waterMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/*     */       super(materialRuleContext);
/*     */     }
/*     */     
/*     */     protected boolean test() {
/*     */       return (this.context.fluidHeight == Integer.MIN_VALUE || this.context.blockY + (this.field_35265.addStoneDepth ? this.context.stoneDepthAbove : 0) >= this.context.fluidHeight + this.field_35265.offset + this.context.runDepth * this.field_35265.surfaceDepthMultiplier);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static interface BlockStateRule {
/*     */     @Nullable
/*     */     BlockState tryApply(int param1Int1, int param1Int2, int param1Int3);
/*     */   }
/*     */   
/*     */   private static interface BooleanSupplier {
/*     */     boolean get();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\MaterialRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
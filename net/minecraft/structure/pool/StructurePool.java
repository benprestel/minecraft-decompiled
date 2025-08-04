/*     */ package net.minecraft.structure.pool;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.structure.processor.GravityStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ public class StructurePool {
/*     */   private static final int DEFAULT_Y = -2147483648;
/*  30 */   private static final MutableObject<Codec<RegistryEntry<StructurePool>>> FALLBACK = new MutableObject(); public static final Codec<StructurePool> CODEC; public static final Codec<RegistryEntry<StructurePool>> REGISTRY_CODEC = (Codec<RegistryEntry<StructurePool>>)Util.make(RegistryElementCodec.of(RegistryKeys.TEMPLATE_POOL, CODEC), FALLBACK::setValue); private final List<Pair<StructurePoolElement, Integer>> elementWeights; static { CODEC = RecordCodecBuilder.create(instance -> { Objects.requireNonNull(FALLBACK); return (Function)instance.group((App)Codec.lazyInitialized(FALLBACK::getValue).fieldOf("fallback").forGetter(StructurePool::getFallback), (App)Codec.mapPair(StructurePoolElement.CODEC.fieldOf("element"), Codec.intRange(1, 150).fieldOf("weight")).codec().listOf().fieldOf("elements").forGetter(())).apply((Applicative)instance, StructurePool::new); }); Objects.requireNonNull(FALLBACK); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final ObjectArrayList<StructurePoolElement> elements;
/*     */ 
/*     */ 
/*     */   
/*     */   private final RegistryEntry<StructurePool> fallback;
/*     */ 
/*     */ 
/*     */   
/*     */   private int highestY;
/*     */ 
/*     */ 
/*     */   
/*     */   public StructurePool(RegistryEntry<StructurePool> fallback, List<Pair<StructurePoolElement, Integer>> elementWeights) {
/*  49 */     this.highestY = Integer.MIN_VALUE; this.elementWeights = elementWeights;
/*  50 */     this.elements = new ObjectArrayList();
/*     */     
/*  52 */     for (Pair<StructurePoolElement, Integer> pair : elementWeights) {
/*  53 */       StructurePoolElement structurePoolElement = (StructurePoolElement)pair.getFirst();
/*     */       
/*  55 */       for (int i = 0; i < ((Integer)pair.getSecond()).intValue(); i++) {
/*  56 */         this.elements.add(structurePoolElement);
/*     */       }
/*     */     } 
/*     */     
/*  60 */     this.fallback = fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StructurePool(RegistryEntry<StructurePool> fallback, List<Pair<Function<Projection, ? extends StructurePoolElement>, Integer>> elementWeightsByGetters, Projection projection) {
/*  68 */     this.highestY = Integer.MIN_VALUE; this.elementWeights = Lists.newArrayList();
/*  69 */     this.elements = new ObjectArrayList();
/*     */     
/*  71 */     for (Pair<Function<Projection, ? extends StructurePoolElement>, Integer> pair : elementWeightsByGetters) {
/*  72 */       StructurePoolElement structurePoolElement = ((Function<Projection, StructurePoolElement>)pair.getFirst()).apply(projection);
/*  73 */       this.elementWeights.add(Pair.of(structurePoolElement, pair.getSecond()));
/*     */       
/*  75 */       for (int i = 0; i < ((Integer)pair.getSecond()).intValue(); i++) {
/*  76 */         this.elements.add(structurePoolElement);
/*     */       }
/*     */     } 
/*     */     
/*  80 */     this.fallback = fallback;
/*     */   }
/*     */   
/*     */   public int getHighestY(StructureTemplateManager structureTemplateManager) {
/*  84 */     if (this.highestY == Integer.MIN_VALUE) {
/*  85 */       this
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  90 */         .highestY = this.elements.stream().filter(element -> (element != EmptyPoolElement.INSTANCE)).mapToInt(element -> element.getBoundingBox(structureTemplateManager, BlockPos.ORIGIN, BlockRotation.NONE).getBlockCountY()).max().orElse(0);
/*     */     }
/*     */     
/*  93 */     return this.highestY;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public List<Pair<StructurePoolElement, Integer>> getElementWeights() {
/*  98 */     return this.elementWeights;
/*     */   }
/*     */   
/*     */   public RegistryEntry<StructurePool> getFallback() {
/* 102 */     return this.fallback;
/*     */   }
/*     */   
/*     */   public StructurePoolElement getRandomElement(Random random) {
/* 106 */     return this.elements.isEmpty() ? EmptyPoolElement.INSTANCE : (StructurePoolElement)this.elements.get(random.nextInt(this.elements.size()));
/*     */   }
/*     */   
/*     */   public List<StructurePoolElement> getElementIndicesInRandomOrder(Random random) {
/* 110 */     return Util.copyShuffled(this.elements, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Projection
/*     */     implements StringIdentifiable
/*     */   {
/*     */     TERRAIN_MATCHING("terrain_matching", ImmutableList.of(new GravityStructureProcessor(Heightmap.Type.WORLD_SURFACE_WG, -1))),
/*     */     RIGID("rigid", ImmutableList.of());
/*     */     
/*     */     public static final StringIdentifiable.EnumCodec<Projection> CODEC = StringIdentifiable.createCodec(Projection::values);
/*     */     
/*     */     private final String id;
/*     */     private final ImmutableList<StructureProcessor> processors;
/*     */     
/*     */     Projection(String id, ImmutableList<StructureProcessor> processors) {
/* 126 */       this.id = id;
/* 127 */       this.processors = processors;
/*     */     }
/*     */     
/*     */     public String getId() {
/* 131 */       return this.id;
/*     */     }
/*     */     
/*     */     public static Projection getById(String id) {
/* 135 */       return (Projection)CODEC.byId(id);
/*     */     }
/*     */     
/*     */     public ImmutableList<StructureProcessor> getProcessors() {
/* 139 */       return this.processors;
/*     */     }
/*     */     static {
/*     */     
/*     */     }
/* 144 */     public String asString() { return this.id; } } public int getElementCount() { return this.elements.size(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
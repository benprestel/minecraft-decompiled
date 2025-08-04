/*     */ package net.minecraft.util.math.random;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ 
/*     */ public class RandomSequencesState extends PersistentState {
/*     */   public static final PersistentStateType<RandomSequencesState> STATE_TYPE;
/*     */   private final long seed;
/*     */   private int salt;
/*     */   private boolean includeWorldSeed;
/*     */   private boolean includeSequenceId;
/*     */   private final Map<Identifier, RandomSequence> sequences;
/*     */   
/*     */   public RandomSequencesState(long seed) {
/*  25 */     this.includeWorldSeed = true; this.includeSequenceId = true; this.sequences = (Map<Identifier, RandomSequence>)new Object2ObjectOpenHashMap(); this.seed = seed;
/*     */   }
/*     */   
/*     */   private RandomSequencesState(long seed, int salt, boolean includeWorldSeed, boolean includeSequenceId, Map<Identifier, RandomSequence> sequences) {
/*  29 */     this.includeWorldSeed = true; this.includeSequenceId = true; this.sequences = (Map<Identifier, RandomSequence>)new Object2ObjectOpenHashMap(); this.seed = seed;
/*  30 */     this.salt = salt;
/*  31 */     this.includeWorldSeed = includeWorldSeed;
/*  32 */     this.includeSequenceId = includeSequenceId;
/*  33 */     this.sequences.putAll(sequences);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Codec<RandomSequencesState> createCodec(long seed) {
/*  38 */     return RecordCodecBuilder.create(instance -> instance.group((App)RecordCodecBuilder.point(Long.valueOf(l)), (App)Codec.INT.fieldOf("salt").forGetter(()), (App)Codec.BOOL.optionalFieldOf("include_world_seed", Boolean.valueOf(true)).forGetter(()), (App)Codec.BOOL.optionalFieldOf("include_sequence_id", Boolean.valueOf(true)).forGetter(()), (App)Codec.unboundedMap(Identifier.CODEC, RandomSequence.CODEC).fieldOf("sequences").forGetter(())).apply((Applicative)instance, RandomSequencesState::new));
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
/*     */   public Random getOrCreate(Identifier id) {
/*  50 */     Random random = ((RandomSequence)this.sequences.computeIfAbsent(id, this::createSequence)).getSource();
/*  51 */     return new WrappedRandom(this, random);
/*     */   }
/*     */   
/*     */   private RandomSequence createSequence(Identifier id) {
/*  55 */     return createSequence(id, this.salt, this.includeWorldSeed, this.includeSequenceId);
/*     */   }
/*     */   
/*     */   private RandomSequence createSequence(Identifier id, int salt, boolean includeWorldSeed, boolean includeSequenceId) {
/*  59 */     long l = (includeWorldSeed ? this.seed : 0L) ^ salt;
/*  60 */     return new RandomSequence(l, includeSequenceId ? Optional.<Identifier>of(id) : Optional.<Identifier>empty());
/*     */   }
/*     */   
/*     */   public void forEachSequence(BiConsumer<Identifier, RandomSequence> consumer) {
/*  64 */     this.sequences.forEach(consumer);
/*     */   }
/*     */   
/*     */   public void setDefaultParameters(int salt, boolean includeWorldSeed, boolean includeSequenceId) {
/*  68 */     this.salt = salt;
/*  69 */     this.includeWorldSeed = includeWorldSeed;
/*  70 */     this.includeSequenceId = includeSequenceId;
/*     */   }
/*     */   
/*     */   public int resetAll() {
/*  74 */     int i = this.sequences.size();
/*  75 */     this.sequences.clear();
/*  76 */     return i;
/*     */   }
/*     */   
/*     */   public void reset(Identifier id) {
/*  80 */     this.sequences.put(id, createSequence(id));
/*     */   } static {
/*     */     STATE_TYPE = new PersistentStateType("random_sequences", state -> new RandomSequencesState(state.worldSeed()), state -> createCodec(state.worldSeed()), DataFixTypes.SAVED_DATA_RANDOM_SEQUENCES);
/*     */   } public void reset(Identifier id, int salt, boolean includeWorldSeed, boolean includeSequenceId) {
/*  84 */     this.sequences.put(id, createSequence(id, salt, includeWorldSeed, includeSequenceId));
/*     */   }
/*     */   
/*     */   private class WrappedRandom
/*     */     implements Random
/*     */   {
/*     */     WrappedRandom(RandomSequencesState randomSequencesState, Random random) {
/*  91 */       this.random = random;
/*     */     }
/*     */     private final Random random;
/*     */     
/*     */     public Random split() {
/*  96 */       this.field_44865.markDirty();
/*  97 */       return this.random.split();
/*     */     }
/*     */ 
/*     */     
/*     */     public RandomSplitter nextSplitter() {
/* 102 */       this.field_44865.markDirty();
/* 103 */       return this.random.nextSplitter();
/*     */     }
/*     */ 
/*     */     
/*     */     public void setSeed(long seed) {
/* 108 */       this.field_44865.markDirty();
/* 109 */       this.random.setSeed(seed);
/*     */     }
/*     */ 
/*     */     
/*     */     public int nextInt() {
/* 114 */       this.field_44865.markDirty();
/* 115 */       return this.random.nextInt();
/*     */     }
/*     */ 
/*     */     
/*     */     public int nextInt(int bound) {
/* 120 */       this.field_44865.markDirty();
/* 121 */       return this.random.nextInt(bound);
/*     */     }
/*     */ 
/*     */     
/*     */     public long nextLong() {
/* 126 */       this.field_44865.markDirty();
/* 127 */       return this.random.nextLong();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean nextBoolean() {
/* 132 */       this.field_44865.markDirty();
/* 133 */       return this.random.nextBoolean();
/*     */     }
/*     */ 
/*     */     
/*     */     public float nextFloat() {
/* 138 */       this.field_44865.markDirty();
/* 139 */       return this.random.nextFloat();
/*     */     }
/*     */ 
/*     */     
/*     */     public double nextDouble() {
/* 144 */       this.field_44865.markDirty();
/* 145 */       return this.random.nextDouble();
/*     */     }
/*     */ 
/*     */     
/*     */     public double nextGaussian() {
/* 150 */       this.field_44865.markDirty();
/* 151 */       return this.random.nextGaussian();
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 155 */       if (this == o) {
/* 156 */         return true;
/*     */       }
/* 158 */       if (o instanceof WrappedRandom) { WrappedRandom wrappedRandom = (WrappedRandom)o; return this.random.equals(wrappedRandom.random); }  return false;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSequencesState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
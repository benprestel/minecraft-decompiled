/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.buffer.ByteBufAllocator;
/*     */ import it.unimi.dsi.fastutil.ints.Int2DoubleMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.DoubleSupplier;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Sampler {
/*     */   private final String name;
/*     */   private final SampleType type;
/*     */   private final DoubleSupplier retriever;
/*     */   private final ByteBuf ticksBuffer;
/*     */   private final ByteBuf valueBuffer;
/*     */   private volatile boolean active;
/*     */   @Nullable
/*     */   private final Runnable startAction;
/*     */   @Nullable
/*     */   final DeviationChecker deviationChecker;
/*     */   private double currentSample;
/*     */   
/*     */   protected Sampler(String name, SampleType type, DoubleSupplier retriever, @Nullable Runnable startAction, @Nullable DeviationChecker deviationChecker) {
/*  27 */     this.name = name;
/*  28 */     this.type = type;
/*  29 */     this.startAction = startAction;
/*  30 */     this.retriever = retriever;
/*  31 */     this.deviationChecker = deviationChecker;
/*  32 */     this.valueBuffer = ByteBufAllocator.DEFAULT.buffer();
/*  33 */     this.ticksBuffer = ByteBufAllocator.DEFAULT.buffer();
/*  34 */     this.active = true;
/*     */   }
/*     */   
/*     */   public static Sampler create(String name, SampleType type, DoubleSupplier retriever) {
/*  38 */     return new Sampler(name, type, retriever, null, null);
/*     */   }
/*     */   
/*     */   public static <T> Sampler create(String name, SampleType type, T context, ToDoubleFunction<T> retriever) {
/*  42 */     return builder(name, type, retriever, context).build();
/*     */   }
/*     */   
/*     */   public static <T> Builder<T> builder(String name, SampleType type, ToDoubleFunction<T> retriever, T context) {
/*  46 */     return new Builder<>(name, type, retriever, context);
/*     */   }
/*     */   
/*     */   public void start() {
/*  50 */     if (!this.active) {
/*  51 */       throw new IllegalStateException("Not running");
/*     */     }
/*  53 */     if (this.startAction != null) {
/*  54 */       this.startAction.run();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void sample(int tick) {
/*  60 */     ensureActive();
/*  61 */     this.currentSample = this.retriever.getAsDouble();
/*  62 */     this.valueBuffer.writeDouble(this.currentSample);
/*  63 */     this.ticksBuffer.writeInt(tick);
/*     */   }
/*     */   
/*     */   public void stop() {
/*  67 */     ensureActive();
/*  68 */     this.valueBuffer.release();
/*  69 */     this.ticksBuffer.release();
/*  70 */     this.active = false;
/*     */   }
/*     */   
/*     */   private void ensureActive() {
/*  74 */     if (!this.active) {
/*  75 */       throw new IllegalStateException(String.format(Locale.ROOT, "Sampler for metric %s not started!", new Object[] { this.name }));
/*     */     }
/*     */   }
/*     */   
/*     */   DoubleSupplier getRetriever() {
/*  80 */     return this.retriever;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  84 */     return this.name;
/*     */   }
/*     */   
/*     */   public SampleType getType() {
/*  88 */     return this.type;
/*     */   }
/*     */   
/*     */   public Data collectData() {
/*  92 */     Int2DoubleOpenHashMap int2DoubleOpenHashMap = new Int2DoubleOpenHashMap();
/*  93 */     int i = Integer.MIN_VALUE;
/*  94 */     int j = Integer.MIN_VALUE;
/*     */     
/*  96 */     while (this.valueBuffer.isReadable(8)) {
/*  97 */       int k = this.ticksBuffer.readInt();
/*  98 */       if (i == Integer.MIN_VALUE) {
/*  99 */         i = k;
/*     */       }
/*     */       
/* 102 */       int2DoubleOpenHashMap.put(k, this.valueBuffer.readDouble());
/* 103 */       j = k;
/*     */     } 
/*     */     
/* 106 */     return new Data(i, j, (Int2DoubleMap)int2DoubleOpenHashMap);
/*     */   }
/*     */   
/*     */   public boolean hasDeviated() {
/* 110 */     return (this.deviationChecker != null && this.deviationChecker.check(this.currentSample));
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 114 */     if (this == o)
/* 115 */       return true; 
/* 116 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/* 120 */       return false; } 
/*     */     Sampler sampler = (Sampler)o;
/*     */     return (this.name.equals(sampler.name) && this.type.equals(sampler.type));
/*     */   }
/*     */   public int hashCode() {
/* 125 */     return this.name.hashCode();
/*     */   }
/*     */   public static interface DeviationChecker {
/*     */     boolean check(double param1Double); }
/*     */   public static class Builder<T> { private final String name;
/*     */     private final SampleType type;
/*     */     private final DoubleSupplier timeGetter;
/*     */     private final T context;
/*     */     @Nullable
/*     */     private Runnable startAction;
/*     */     @Nullable
/*     */     private Sampler.DeviationChecker deviationChecker;
/*     */     
/*     */     public Builder(String name, SampleType type, ToDoubleFunction<T> timeFunction, T context) {
/* 139 */       this.name = name;
/* 140 */       this.type = type;
/* 141 */       this.timeGetter = (() -> toDoubleFunction.applyAsDouble(object));
/* 142 */       this.context = context;
/*     */     }
/*     */     
/*     */     public Builder<T> startAction(Consumer<T> action) {
/* 146 */       this.startAction = (() -> consumer.accept(this.context));
/* 147 */       return this;
/*     */     }
/*     */     
/*     */     public Builder<T> deviationChecker(Sampler.DeviationChecker deviationChecker) {
/* 151 */       this.deviationChecker = deviationChecker;
/* 152 */       return this;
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
/*     */     public Sampler build()
/*     */     {
/* 206 */       return new Sampler(this.name, this.type, this.timeGetter, this.startAction, this.deviationChecker); } } public static class Data { private final Int2DoubleMap values; private final int startTick; private final int endTick; public Data(int startTick, int endTick, Int2DoubleMap values) { this.startTick = startTick; this.endTick = endTick; this.values = values; } public double getValue(int tick) { return this.values.get(tick); } public int getStartTick() { return this.startTick; } public int getEndTick() { return this.endTick; } } public static class RatioDeviationChecker implements DeviationChecker { public boolean check(double value) { boolean bl; if (this.lastValue == Double.MIN_VALUE || value <= this.lastValue) { bl = false; } else { bl = ((value - this.lastValue) / this.lastValue >= this.threshold); }  this.lastValue = value; return bl; }
/*     */ 
/*     */     
/*     */     private final float threshold;
/*     */     private double lastValue = Double.MIN_VALUE;
/*     */     
/*     */     public RatioDeviationChecker(float threshold) {
/*     */       this.threshold = threshold;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\Sampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
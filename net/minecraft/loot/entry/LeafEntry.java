/*     */ package net.minecraft.loot.entry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.Products;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootChoice;
/*     */ import net.minecraft.loot.LootTableReporter;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*     */ import net.minecraft.loot.function.LootFunctionTypes;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class LeafEntry
/*     */   extends LootPoolEntry
/*     */ {
/*     */   public static final int DEFAULT_WEIGHT = 1;
/*     */   public static final int DEFAULT_QUALITY = 0;
/*     */   protected final int weight;
/*     */   protected final int quality;
/*     */   protected final List<LootFunction> functions;
/*     */   final BiFunction<ItemStack, LootContext, ItemStack> compiledFunctions;
/*     */   private final LootChoice choice;
/*     */   
/*     */   protected LeafEntry(int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/*  37 */     super(conditions); this.choice = new Choice(this) { public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { this.field_1002.generateLoot(LootFunction.apply(this.field_1002.compiledFunctions, lootConsumer, context), context); } }
/*  38 */       ; this.weight = weight;
/*  39 */     this.quality = quality;
/*  40 */     this.functions = functions;
/*  41 */     this.compiledFunctions = LootFunctionTypes.join(functions);
/*     */   }
/*     */   
/*     */   protected static <T extends LeafEntry> Products.P4<RecordCodecBuilder.Mu<T>, Integer, Integer, List<LootCondition>, List<LootFunction>> addLeafFields(RecordCodecBuilder.Instance<T> instance) {
/*  45 */     return instance.group((App)Codec.INT
/*  46 */         .optionalFieldOf("weight", Integer.valueOf(1)).forGetter(entry -> Integer.valueOf(entry.weight)), (App)Codec.INT.optionalFieldOf("quality", Integer.valueOf(0)).forGetter(entry -> Integer.valueOf(entry.quality)))
/*     */       
/*  48 */       .and(addConditionsField((RecordCodecBuilder.Instance)instance).t1())
/*  49 */       .and((App)LootFunctionTypes.CODEC.listOf().optionalFieldOf("functions", List.of()).forGetter(entry -> entry.functions));
/*     */   }
/*     */ 
/*     */   
/*     */   public void validate(LootTableReporter reporter) {
/*  54 */     super.validate(reporter);
/*     */     
/*  56 */     for (int i = 0; i < this.functions.size(); i++) {
/*  57 */       ((LootFunction)this.functions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("functions", i)));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) {
/*  65 */     if (test(lootContext)) {
/*  66 */       consumer.accept(this.choice);
/*  67 */       return true;
/*     */     } 
/*  69 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class BasicBuilder
/*     */     extends Builder<BasicBuilder>
/*     */   {
/*     */     private final LeafEntry.Factory factory;
/*     */ 
/*     */     
/*     */     public BasicBuilder(LeafEntry.Factory factory) {
/*  81 */       this.factory = factory;
/*     */     }
/*     */     
/*     */     protected BasicBuilder getThisBuilder() {
/*  85 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LootPoolEntry build() {
/*  90 */       return this.factory.build(this.weight, this.quality, getConditions(), getFunctions());
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   protected static interface Factory { LeafEntry build(int param1Int1, int param1Int2, List<LootCondition> param1List, List<LootFunction> param1List1); }
/*     */   
/*     */   public static abstract class Builder<T extends Builder<T>> extends LootPoolEntry.Builder<T> implements LootFunctionConsumingBuilder<T> { protected int weight = 1;
/*     */     
/*     */     public T apply(LootFunction.Builder builder) {
/* 100 */       this.functions.add(builder.build());
/* 101 */       return getThisBuilder();
/*     */     }
/*     */     protected int quality = 0; private final ImmutableList.Builder<LootFunction> functions = ImmutableList.builder();
/*     */     protected List<LootFunction> getFunctions() {
/* 105 */       return (List<LootFunction>)this.functions.build();
/*     */     }
/*     */     
/*     */     public T weight(int weight) {
/* 109 */       this.weight = weight;
/* 110 */       return getThisBuilder();
/*     */     }
/*     */     
/*     */     public T quality(int quality) {
/* 114 */       this.quality = quality;
/* 115 */       return getThisBuilder();
/*     */     } }
/*     */ 
/*     */   
/*     */   protected abstract void generateLoot(Consumer<ItemStack> paramConsumer, LootContext paramLootContext);
/*     */   
/*     */   public static Builder<?> builder(Factory factory) {
/* 122 */     return new BasicBuilder(factory); } protected abstract class Choice implements LootChoice { public int getWeight(float luck) { return Math.max(MathHelper.floor(this.field_1004.weight + this.field_1004.quality * luck), 0); }
/*     */ 
/*     */     
/*     */     protected Choice(LeafEntry leafEntry) {} }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LeafEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
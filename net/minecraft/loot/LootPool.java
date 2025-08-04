/*     */ package net.minecraft.loot;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.fabricmc.fabric.api.loot.v3.FabricLootPoolBuilder;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntryTypes;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*     */ import net.minecraft.loot.function.LootFunctionTypes;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ public class LootPool {
/*     */   static {
/*  32 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LootPoolEntryTypes.CODEC.listOf().fieldOf("entries").forGetter(()), (App)LootCondition.CODEC.listOf().optionalFieldOf("conditions", List.of()).forGetter(()), (App)LootFunctionTypes.CODEC.listOf().optionalFieldOf("functions", List.of()).forGetter(()), (App)LootNumberProviderTypes.CODEC.fieldOf("rolls").forGetter(()), (App)LootNumberProviderTypes.CODEC.fieldOf("bonus_rolls").orElse(ConstantLootNumberProvider.create(0.0F)).forGetter(())).apply((Applicative)instance, LootPool::new));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final Codec<LootPool> CODEC;
/*     */   
/*     */   public final List<LootPoolEntry> entries;
/*     */   
/*     */   public final List<LootCondition> conditions;
/*     */   
/*     */   private final Predicate<LootContext> predicate;
/*     */   
/*     */   public final List<LootFunction> functions;
/*     */   private final BiFunction<ItemStack, LootContext, ItemStack> javaFunctions;
/*     */   public final LootNumberProvider rolls;
/*     */   public final LootNumberProvider bonusRolls;
/*     */   
/*     */   LootPool(List<LootPoolEntry> entries, List<LootCondition> conditions, List<LootFunction> functions, LootNumberProvider rolls, LootNumberProvider bonusRolls) {
/*  50 */     this.entries = entries;
/*  51 */     this.conditions = conditions;
/*  52 */     this.predicate = Util.allOf(conditions);
/*  53 */     this.functions = functions;
/*  54 */     this.javaFunctions = LootFunctionTypes.join(functions);
/*  55 */     this.rolls = rolls;
/*  56 */     this.bonusRolls = bonusRolls;
/*     */   }
/*     */   
/*     */   private void supplyOnce(Consumer<ItemStack> lootConsumer, LootContext context) {
/*  60 */     Random random = context.getRandom();
/*  61 */     List<LootChoice> list = Lists.newArrayList();
/*  62 */     MutableInt mutableInt = new MutableInt();
/*     */     
/*  64 */     for (LootPoolEntry lootPoolEntry : this.entries) {
/*  65 */       lootPoolEntry.expand(context, choice -> {
/*     */             int i = choice.getWeight(lootContext.getLuck());
/*     */             
/*     */             if (i > 0) {
/*     */               list.add(choice);
/*     */               mutableInt.add(i);
/*     */             } 
/*     */           });
/*     */     } 
/*  74 */     int i = list.size();
/*  75 */     if (mutableInt.intValue() == 0 || i == 0)
/*  76 */       return;  if (i == 1) {
/*  77 */       ((LootChoice)list.get(0)).generateLoot(lootConsumer, context); return;
/*     */     } 
/*  79 */     int j = random.nextInt(mutableInt.intValue());
/*     */     
/*  81 */     for (LootChoice lootChoice : list) {
/*  82 */       j -= lootChoice.getWeight(context.getLuck());
/*  83 */       if (j < 0) {
/*  84 */         lootChoice.generateLoot(lootConsumer, context);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addGeneratedLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/*  93 */     if (!this.predicate.test(context))
/*  94 */       return;  Consumer<ItemStack> consumer = LootFunction.apply(this.javaFunctions, lootConsumer, context);
/*  95 */     int i = this.rolls.nextInt(context) + MathHelper.floor(this.bonusRolls.nextFloat(context) * context.getLuck());
/*     */     
/*  97 */     for (int j = 0; j < i; j++) {
/*  98 */       supplyOnce(consumer, context);
/*     */     }
/*     */   }
/*     */   
/*     */   public void validate(LootTableReporter reporter) {
/*     */     int i;
/* 104 */     for (i = 0; i < this.conditions.size(); i++) {
/* 105 */       ((LootCondition)this.conditions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("conditions", i)));
/*     */     }
/*     */     
/* 108 */     for (i = 0; i < this.functions.size(); i++) {
/* 109 */       ((LootFunction)this.functions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("functions", i)));
/*     */     }
/*     */     
/* 112 */     for (i = 0; i < this.entries.size(); i++) {
/* 113 */       ((LootPoolEntry)this.entries.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("entries", i)));
/*     */     }
/*     */     
/* 116 */     this.rolls.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext("rolls")));
/* 117 */     this.bonusRolls.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext("bonus_rolls")));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     implements LootFunctionConsumingBuilder<Builder>, LootConditionConsumingBuilder<Builder>, FabricLootPoolBuilder
/*     */   {
/*     */     private final ImmutableList.Builder<LootPoolEntry> entries = ImmutableList.builder();
/*     */     
/*     */     private final ImmutableList.Builder<LootCondition> conditions = ImmutableList.builder();
/*     */     private final ImmutableList.Builder<LootFunction> functions = ImmutableList.builder();
/*     */     private LootNumberProvider rolls = (LootNumberProvider)ConstantLootNumberProvider.create(1.0F);
/*     */     private LootNumberProvider bonusRollsRange = (LootNumberProvider)ConstantLootNumberProvider.create(0.0F);
/*     */     
/*     */     public Builder rolls(LootNumberProvider rolls) {
/* 132 */       this.rolls = rolls;
/* 133 */       return this;
/*     */     }
/*     */     
/*     */     public Builder getThisFunctionConsumingBuilder() {
/* 137 */       return this;
/*     */     }
/*     */     
/*     */     public Builder bonusRolls(LootNumberProvider bonusRolls) {
/* 141 */       this.bonusRollsRange = bonusRolls;
/* 142 */       return this;
/*     */     }
/*     */     
/*     */     public Builder with(LootPoolEntry.Builder<?> entry) {
/* 146 */       this.entries.add(entry.build());
/* 147 */       return this;
/*     */     }
/*     */     
/*     */     public Builder conditionally(LootCondition.Builder builder) {
/* 151 */       this.conditions.add(builder.build());
/* 152 */       return this;
/*     */     }
/*     */     
/*     */     public Builder apply(LootFunction.Builder builder) {
/* 156 */       this.functions.add(builder.build());
/* 157 */       return this;
/*     */     }
/*     */     
/*     */     public LootPool build() {
/* 161 */       return new LootPool((List<LootPoolEntry>)this.entries.build(), (List<LootCondition>)this.conditions.build(), (List<LootFunction>)this.functions.build(), this.rolls, this.bonusRollsRange); } } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\LootPool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
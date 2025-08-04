/*     */ package net.minecraft.loot;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*     */ import net.minecraft.loot.function.LootFunctionTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextType;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class LootTable
/*     */ {
/*  43 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final Codec<RegistryKey<LootTable>> TABLE_KEY = RegistryKey.createCodec(RegistryKeys.LOOT_TABLE); public static final ContextType GENERIC = LootContextTypes.GENERIC; public static final long DEFAULT_SEED = 0L; public static final Codec<LootTable> CODEC = Codec.lazyInitialized(() -> RecordCodecBuilder.create(())); public static final Codec<RegistryEntry<LootTable>> ENTRY_CODEC = (Codec<RegistryEntry<LootTable>>)RegistryElementCodec.of(RegistryKeys.LOOT_TABLE, CODEC); public static final LootTable EMPTY = new LootTable(LootContextTypes.EMPTY, Optional.empty(), List.of(), List.of());
/*     */ 
/*     */   
/*     */   private final ContextType type;
/*     */ 
/*     */   
/*     */   private final Optional<Identifier> randomSequenceId;
/*     */ 
/*     */   
/*     */   private final List<LootPool> pools;
/*     */ 
/*     */   
/*     */   private final List<LootFunction> functions;
/*     */   
/*     */   private final BiFunction<ItemStack, LootContext, ItemStack> combinedFunction;
/*     */ 
/*     */   
/*     */   LootTable(ContextType type, Optional<Identifier> randomSequenceId, List<LootPool> pools, List<LootFunction> functions) {
/*  61 */     this.type = type;
/*  62 */     this.randomSequenceId = randomSequenceId;
/*  63 */     this.pools = pools;
/*  64 */     this.functions = functions;
/*  65 */     this.combinedFunction = LootFunctionTypes.join(functions);
/*     */   }
/*     */   
/*     */   public static Consumer<ItemStack> processStacks(ServerWorld world, Consumer<ItemStack> consumer) {
/*  69 */     return stack -> {
/*     */         if (!stack.isItemEnabled(serverWorld.getEnabledFeatures())) {
/*     */           return;
/*     */         }
/*     */         if (stack.getCount() < stack.getMaxCount()) {
/*     */           consumer.accept(stack);
/*     */         } else {
/*     */           int i = stack.getCount();
/*     */           while (i > 0) {
/*     */             ItemStack itemStack = stack.copyWithCount(Math.min(stack.getMaxCount(), i));
/*     */             i -= itemStack.getCount();
/*     */             consumer.accept(itemStack);
/*     */           } 
/*     */         } 
/*     */       };
/*     */   }
/*     */   
/*     */   public void generateUnprocessedLoot(LootWorldContext parameters, Consumer<ItemStack> lootConsumer) {
/*  87 */     generateUnprocessedLoot((new LootContext.Builder(parameters)).build(this.randomSequenceId), lootConsumer);
/*     */   }
/*     */   
/*     */   public void generateUnprocessedLoot(LootContext context, Consumer<ItemStack> lootConsumer) {
/*  91 */     LootContext.Entry<?> entry = LootContext.table(this);
/*  92 */     if (context.markActive(entry)) {
/*  93 */       Consumer<ItemStack> consumer = LootFunction.apply(this.combinedFunction, lootConsumer, context);
/*     */       
/*  95 */       for (LootPool lootPool : this.pools) {
/*  96 */         lootPool.addGeneratedLoot(consumer, context);
/*     */       }
/*     */       
/*  99 */       context.markInactive(entry);
/*     */     } else {
/* 101 */       LOGGER.warn("Detected infinite loop in loot tables");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void generateLoot(LootWorldContext parameters, long seed, Consumer<ItemStack> lootConsumer) {
/* 106 */     generateUnprocessedLoot((new LootContext.Builder(parameters)).random(seed).build(this.randomSequenceId), processStacks(parameters.getWorld(), lootConsumer));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void generateLoot(LootWorldContext parameters, Consumer<ItemStack> lootConsumer) {
/* 112 */     generateUnprocessedLoot(parameters, processStacks(parameters.getWorld(), lootConsumer));
/*     */   }
/*     */   
/*     */   public void generateLoot(LootContext context, Consumer<ItemStack> lootConsumer) {
/* 116 */     generateUnprocessedLoot(context, processStacks(context.getWorld(), lootConsumer));
/*     */   }
/*     */   
/*     */   public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters, Random random) {
/* 120 */     return generateLoot((new LootContext.Builder(parameters)).random(random).build(this.randomSequenceId));
/*     */   }
/*     */   
/*     */   public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters, long seed) {
/* 124 */     return generateLoot((new LootContext.Builder(parameters)).random(seed).build(this.randomSequenceId));
/*     */   }
/*     */   
/*     */   public ObjectArrayList<ItemStack> generateLoot(LootWorldContext parameters) {
/* 128 */     return generateLoot((new LootContext.Builder(parameters)).build(this.randomSequenceId));
/*     */   }
/*     */   
/*     */   private ObjectArrayList<ItemStack> generateLoot(LootContext context) {
/* 132 */     ObjectArrayList<ItemStack> objectArrayList = new ObjectArrayList();
/* 133 */     Objects.requireNonNull(objectArrayList); generateLoot(context, objectArrayList::add);
/* 134 */     return objectArrayList;
/*     */   }
/*     */   
/*     */   public ContextType getType() {
/* 138 */     return this.type;
/*     */   }
/*     */   public void validate(LootTableReporter reporter) {
/*     */     int i;
/* 142 */     for (i = 0; i < this.pools.size(); i++) {
/* 143 */       ((LootPool)this.pools.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("pools", i)));
/*     */     }
/*     */     
/* 146 */     for (i = 0; i < this.functions.size(); i++) {
/* 147 */       ((LootFunction)this.functions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("functions", i)));
/*     */     }
/*     */   }
/*     */   
/*     */   public void supplyInventory(Inventory inventory, LootWorldContext parameters, long seed) {
/* 152 */     LootContext lootContext = (new LootContext.Builder(parameters)).random(seed).build(this.randomSequenceId);
/* 153 */     ObjectArrayList<ItemStack> objectArrayList = generateLoot(lootContext);
/* 154 */     Random random = lootContext.getRandom();
/* 155 */     List<Integer> list = getFreeSlots(inventory, random);
/* 156 */     spreadStacks(objectArrayList, list.size(), random);
/*     */     
/* 158 */     for (ObjectListIterator<ItemStack> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { ItemStack itemStack = objectListIterator.next();
/* 159 */       if (list.isEmpty()) {
/* 160 */         LOGGER.warn("Tried to over-fill a container");
/*     */         
/*     */         return;
/*     */       } 
/* 164 */       if (itemStack.isEmpty()) {
/* 165 */         inventory.setStack(((Integer)list.remove(list.size() - 1)).intValue(), ItemStack.EMPTY); continue;
/*     */       } 
/* 167 */       inventory.setStack(((Integer)list.remove(list.size() - 1)).intValue(), itemStack); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private void spreadStacks(ObjectArrayList<ItemStack> stacks, int freeSlots, Random random) {
/* 173 */     List<ItemStack> list = Lists.newArrayList();
/* 174 */     for (ObjectListIterator<ItemStack> objectListIterator = stacks.iterator(); objectListIterator.hasNext(); ) {
/*     */ 
/*     */       
/* 177 */       ItemStack itemStack = objectListIterator.next();
/* 178 */       if (itemStack.isEmpty()) {
/* 179 */         objectListIterator.remove(); continue;
/* 180 */       }  if (itemStack.getCount() > 1) {
/* 181 */         list.add(itemStack);
/* 182 */         objectListIterator.remove();
/*     */       } 
/*     */     } 
/*     */     
/* 186 */     while (freeSlots - stacks.size() - list.size() > 0 && !list.isEmpty()) {
/* 187 */       ItemStack itemStack2 = list.remove(MathHelper.nextInt(random, 0, list.size() - 1));
/* 188 */       int i = MathHelper.nextInt(random, 1, itemStack2.getCount() / 2);
/* 189 */       ItemStack itemStack3 = itemStack2.split(i);
/* 190 */       if (itemStack2.getCount() > 1 && random.nextBoolean()) {
/* 191 */         list.add(itemStack2);
/*     */       } else {
/* 193 */         stacks.add(itemStack2);
/*     */       } 
/*     */       
/* 196 */       if (itemStack3.getCount() > 1 && random.nextBoolean()) {
/* 197 */         list.add(itemStack3); continue;
/*     */       } 
/* 199 */       stacks.add(itemStack3);
/*     */     } 
/*     */ 
/*     */     
/* 203 */     stacks.addAll(list);
/* 204 */     Util.shuffle((List)stacks, random);
/*     */   }
/*     */   
/*     */   private List<Integer> getFreeSlots(Inventory inventory, Random random) {
/* 208 */     ObjectArrayList<Integer> objectArrayList = new ObjectArrayList();
/*     */     
/* 210 */     for (int i = 0; i < inventory.size(); i++) {
/* 211 */       if (inventory.getStack(i).isEmpty()) {
/* 212 */         objectArrayList.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 216 */     Util.shuffle((List)objectArrayList, random);
/* 217 */     return (List<Integer>)objectArrayList;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     implements LootFunctionConsumingBuilder<Builder>, FabricLootTableBuilder
/*     */   {
/*     */     private final ImmutableList.Builder<LootPool> pools = ImmutableList.builder();
/*     */     
/*     */     private final ImmutableList.Builder<LootFunction> functions = ImmutableList.builder();
/*     */     private ContextType type = LootTable.GENERIC;
/*     */     private Optional<Identifier> randomSequenceId = Optional.empty();
/*     */     
/*     */     public Builder pool(LootPool.Builder poolBuilder) {
/* 231 */       this.pools.add(poolBuilder.build());
/* 232 */       return this;
/*     */     }
/*     */     
/*     */     public Builder type(ContextType type) {
/* 236 */       this.type = type;
/* 237 */       return this;
/*     */     }
/*     */     
/*     */     public Builder randomSequenceId(Identifier randomSequenceId) {
/* 241 */       this.randomSequenceId = Optional.of(randomSequenceId);
/* 242 */       return this;
/*     */     }
/*     */     
/*     */     public Builder apply(LootFunction.Builder builder) {
/* 246 */       this.functions.add(builder.build());
/* 247 */       return this;
/*     */     }
/*     */     
/*     */     public Builder getThisFunctionConsumingBuilder() {
/* 251 */       return this;
/*     */     }
/*     */     
/*     */     public LootTable build() {
/* 255 */       return new LootTable(this.type, this.randomSequenceId, (List<LootPool>)this.pools.build(), (List<LootFunction>)this.functions.build()); } } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\LootTable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
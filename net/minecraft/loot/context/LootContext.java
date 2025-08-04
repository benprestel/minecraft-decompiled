/*     */ package net.minecraft.loot.context;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootDataType;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LootContext {
/*     */   private final LootWorldContext worldContext;
/*     */   private final Random random;
/*     */   private final RegistryEntryLookup.RegistryLookup lookup;
/*     */   private final Set<Entry<?>> activeEntries;
/*     */   
/*     */   LootContext(LootWorldContext worldContext, Random random, RegistryEntryLookup.RegistryLookup lookup) {
/*  29 */     this.activeEntries = Sets.newLinkedHashSet(); this.worldContext = worldContext;
/*  30 */     this.random = random;
/*  31 */     this.lookup = lookup;
/*     */   }
/*     */   
/*     */   public boolean hasParameter(ContextParameter<?> parameter) {
/*  35 */     return this.worldContext.getParameters().contains(parameter);
/*     */   }
/*     */   
/*     */   public <T> T getOrThrow(ContextParameter<T> parameter) {
/*  39 */     return (T)this.worldContext.getParameters().getOrThrow(parameter);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ContextParameter<T> parameter) {
/*  44 */     return (T)this.worldContext.getParameters().getNullable(parameter);
/*     */   }
/*     */   
/*     */   public void drop(Identifier id, Consumer<ItemStack> lootConsumer) {
/*  48 */     this.worldContext.addDynamicDrops(id, lootConsumer);
/*     */   }
/*     */   
/*     */   public boolean isActive(Entry<?> entry) {
/*  52 */     return this.activeEntries.contains(entry);
/*     */   }
/*     */   
/*     */   public boolean markActive(Entry<?> entry) {
/*  56 */     return this.activeEntries.add(entry);
/*     */   }
/*     */   
/*     */   public void markInactive(Entry<?> entry) {
/*  60 */     this.activeEntries.remove(entry);
/*     */   }
/*     */   
/*     */   public RegistryEntryLookup.RegistryLookup getLookup() {
/*  64 */     return this.lookup;
/*     */   }
/*     */   
/*     */   public Random getRandom() {
/*  68 */     return this.random;
/*     */   }
/*     */   
/*     */   public float getLuck() {
/*  72 */     return this.worldContext.getLuck();
/*     */   }
/*     */   
/*     */   public ServerWorld getWorld() {
/*  76 */     return this.worldContext.getWorld();
/*     */   }
/*     */   
/*     */   public static Entry<LootTable> table(LootTable table) {
/*  80 */     return new Entry<>(LootDataType.LOOT_TABLES, table);
/*     */   }
/*     */   
/*     */   public static Entry<LootCondition> predicate(LootCondition predicate) {
/*  84 */     return new Entry<>(LootDataType.PREDICATES, predicate);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final LootWorldContext worldContext;
/*     */     
/*     */     @Nullable
/*     */     private Random random;
/*     */ 
/*     */     
/*     */     public Builder(LootWorldContext worldContext) {
/*  97 */       this.worldContext = worldContext;
/*     */     }
/*     */     
/*     */     public Builder random(long seed) {
/* 101 */       if (seed != 0L) {
/* 102 */         this.random = Random.create(seed);
/*     */       }
/*     */       
/* 105 */       return this;
/*     */     }
/*     */     
/*     */     public Builder random(Random random) {
/* 109 */       this.random = random;
/* 110 */       return this;
/*     */     }
/*     */     
/*     */     public ServerWorld getWorld() {
/* 114 */       return this.worldContext.getWorld();
/*     */     }
/*     */     
/*     */     public LootContext build(Optional<Identifier> randomId) {
/* 118 */       ServerWorld serverWorld = getWorld();
/* 119 */       MinecraftServer minecraftServer = serverWorld.getServer();
/* 120 */       Objects.requireNonNull(serverWorld); Random random = Optional.<Random>ofNullable(this.random).or(() -> { Objects.requireNonNull(serverWorld); return optional.map(serverWorld::getOrCreateRandom); }).orElseGet(serverWorld::getRandom);
/* 121 */       return new LootContext(this.worldContext, random, (RegistryEntryLookup.RegistryLookup)minecraftServer.getReloadableRegistries().createRegistryLookup());
/*     */     }
/*     */   }
/*     */   
/*     */   public enum EntityTarget
/*     */     implements StringIdentifiable {
/*     */     THIS("this", LootContextParameters.THIS_ENTITY),
/*     */     ATTACKER("attacker", LootContextParameters.ATTACKING_ENTITY),
/*     */     DIRECT_ATTACKER("direct_attacker", LootContextParameters.DIRECT_ATTACKING_ENTITY),
/*     */     ATTACKING_PLAYER("attacking_player", LootContextParameters.LAST_DAMAGE_PLAYER);
/*     */     public static final StringIdentifiable.EnumCodec<EntityTarget> CODEC = StringIdentifiable.createCodec(EntityTarget::values);
/*     */     private final String type;
/*     */     private final ContextParameter<? extends Entity> parameter;
/*     */     
/*     */     EntityTarget(String type, ContextParameter<? extends Entity> parameter) {
/* 136 */       this.type = type;
/* 137 */       this.parameter = parameter;
/*     */     }
/*     */     
/*     */     public ContextParameter<? extends Entity> getParameter() {
/* 141 */       return this.parameter;
/*     */     }
/*     */     
/*     */     public static EntityTarget fromString(String type) {
/* 145 */       EntityTarget entityTarget = (EntityTarget)CODEC.byId(type);
/* 146 */       if (entityTarget != null) {
/* 147 */         return entityTarget;
/*     */       }
/* 149 */       throw new IllegalArgumentException("Invalid entity target " + type);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString()
/*     */     {
/* 155 */       return this.type; } static {  } } public static Entry<LootFunction> itemModifier(LootFunction itemModifier) { return new Entry<>(LootDataType.ITEM_MODIFIERS, itemModifier); } public static final class Entry<T> extends Record { private final LootDataType<T> type; private final T value; public Entry(LootDataType<T> lootDataType, T object) { this.type = lootDataType; this.value = object; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/context/LootContext$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #155	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/context/LootContext$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 155 */       //   0	7	0	this	Lnet/minecraft/loot/context/LootContext$Entry<TT;>; } public LootDataType<T> type() { return this.type; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/context/LootContext$Entry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #155	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/context/LootContext$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/loot/context/LootContext$Entry<TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/context/LootContext$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #155	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/context/LootContext$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 155 */       //   0	8	0	this	Lnet/minecraft/loot/context/LootContext$Entry<TT;>; } public T value() { return this.value; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\context\LootContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
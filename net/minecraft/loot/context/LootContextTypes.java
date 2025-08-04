/*     */ package net.minecraft.loot.context;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import com.google.common.collect.HashBiMap;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.context.ContextType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LootContextTypes
/*     */ {
/*  22 */   private static final BiMap<Identifier, ContextType> MAP = (BiMap<Identifier, ContextType>)HashBiMap.create(); public static final Codec<ContextType> CODEC; public static final ContextType CHEST; public static final ContextType COMMAND; public static final ContextType SELECTOR; public static final ContextType FISHING; public static final ContextType ENTITY; public static final ContextType EQUIPMENT; public static final ContextType ARCHAEOLOGY; public static final ContextType GIFT; public static final ContextType BARTER; public static final ContextType VAULT; public static final ContextType ADVANCEMENT_REWARD; public static final ContextType EMPTY = register("empty", builder -> {  }); public static final ContextType ADVANCEMENT_ENTITY; public static final ContextType ADVANCEMENT_LOCATION; public static final ContextType BLOCK_USE; public static final ContextType GENERIC; public static final ContextType BLOCK; public static final ContextType SHEARING; public static final ContextType ENCHANTED_DAMAGE; public static final ContextType ENCHANTED_ITEM; public static final ContextType ENCHANTED_LOCATION; public static final ContextType ENCHANTED_ENTITY; public static final ContextType HIT_BLOCK; static { CHEST = register("chest", builder -> builder.require(LootContextParameters.ORIGIN).allow(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */     
/*  25 */     COMMAND = register("command", builder -> builder.require(LootContextParameters.ORIGIN).allow(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */     
/*  28 */     SELECTOR = register("selector", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */     
/*  31 */     FISHING = register("fishing", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.TOOL).allow(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  40 */     ENTITY = register("entity", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ORIGIN).require(LootContextParameters.DAMAGE_SOURCE).allow(LootContextParameters.ATTACKING_ENTITY).allow(LootContextParameters.DIRECT_ATTACKING_ENTITY).allow(LootContextParameters.LAST_DAMAGE_PLAYER));
/*     */ 
/*     */     
/*  43 */     EQUIPMENT = register("equipment", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */     
/*  46 */     ARCHAEOLOGY = register("archaeology", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.TOOL));
/*  47 */     GIFT = register("gift", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.THIS_ENTITY));
/*  48 */     BARTER = register("barter", builder -> builder.require(LootContextParameters.THIS_ENTITY));
/*     */ 
/*     */     
/*  51 */     VAULT = register("vault", builder -> builder.require(LootContextParameters.ORIGIN).allow(LootContextParameters.THIS_ENTITY).allow(LootContextParameters.TOOL));
/*     */ 
/*     */     
/*  54 */     ADVANCEMENT_REWARD = register("advancement_reward", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ORIGIN));
/*     */ 
/*     */     
/*  57 */     ADVANCEMENT_ENTITY = register("advancement_entity", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ORIGIN));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     ADVANCEMENT_LOCATION = register("advancement_location", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ORIGIN).require(LootContextParameters.TOOL).require(LootContextParameters.BLOCK_STATE));
/*     */ 
/*     */     
/*  67 */     BLOCK_USE = register("block_use", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ORIGIN).require(LootContextParameters.BLOCK_STATE));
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
/*  80 */     GENERIC = register("generic", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.LAST_DAMAGE_PLAYER).require(LootContextParameters.DAMAGE_SOURCE).require(LootContextParameters.ATTACKING_ENTITY).require(LootContextParameters.DIRECT_ATTACKING_ENTITY).require(LootContextParameters.ORIGIN).require(LootContextParameters.BLOCK_STATE).require(LootContextParameters.BLOCK_ENTITY).require(LootContextParameters.TOOL).require(LootContextParameters.EXPLOSION_RADIUS));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     BLOCK = register("block", builder -> builder.require(LootContextParameters.BLOCK_STATE).require(LootContextParameters.ORIGIN).require(LootContextParameters.TOOL).allow(LootContextParameters.THIS_ENTITY).allow(LootContextParameters.BLOCK_ENTITY).allow(LootContextParameters.EXPLOSION_RADIUS));
/*     */ 
/*     */     
/*  92 */     SHEARING = register("shearing", builder -> builder.require(LootContextParameters.ORIGIN).require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.TOOL));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     ENCHANTED_DAMAGE = register("enchanted_damage", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ENCHANTMENT_LEVEL).require(LootContextParameters.ORIGIN).require(LootContextParameters.DAMAGE_SOURCE).allow(LootContextParameters.DIRECT_ATTACKING_ENTITY).allow(LootContextParameters.ATTACKING_ENTITY));
/*     */ 
/*     */     
/* 104 */     ENCHANTED_ITEM = register("enchanted_item", builder -> builder.require(LootContextParameters.TOOL).require(LootContextParameters.ENCHANTMENT_LEVEL));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     ENCHANTED_LOCATION = register("enchanted_location", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ENCHANTMENT_LEVEL).require(LootContextParameters.ORIGIN).require(LootContextParameters.ENCHANTMENT_ACTIVE));
/*     */ 
/*     */ 
/*     */     
/* 115 */     ENCHANTED_ENTITY = register("enchanted_entity", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ENCHANTMENT_LEVEL).require(LootContextParameters.ORIGIN));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 122 */     HIT_BLOCK = register("hit_block", builder -> builder.require(LootContextParameters.THIS_ENTITY).require(LootContextParameters.ENCHANTMENT_LEVEL).require(LootContextParameters.ORIGIN).require(LootContextParameters.BLOCK_STATE)); } static { Objects.requireNonNull(MAP.inverse());
/*     */     CODEC = Identifier.CODEC.comapFlatMap(id -> (DataResult)Optional.<ContextType>ofNullable((ContextType)MAP.get(id)).map(DataResult::success).orElseGet(()), MAP.inverse()::get); }
/*     */   private static ContextType register(String name, Consumer<ContextType.Builder> type) {
/* 125 */     ContextType.Builder builder = new ContextType.Builder();
/* 126 */     type.accept(builder);
/* 127 */     ContextType contextType = builder.build();
/* 128 */     Identifier identifier = Identifier.ofVanilla(name);
/* 129 */     ContextType contextType2 = (ContextType)MAP.put(identifier, contextType);
/* 130 */     if (contextType2 != null) {
/* 131 */       throw new IllegalStateException("Loot table parameter set " + String.valueOf(identifier) + " is already registered");
/*     */     }
/* 133 */     return contextType;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\context\LootContextTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
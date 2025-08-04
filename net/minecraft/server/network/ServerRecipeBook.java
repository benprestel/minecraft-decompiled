/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookAddS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookRemoveS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookSettingsS2CPacket;
/*     */ import net.minecraft.recipe.NetworkRecipeId;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.RecipeDisplayEntry;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.book.RecipeBook;
/*     */ import net.minecraft.recipe.book.RecipeBookOptions;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerRecipeBook
/*     */   extends RecipeBook
/*     */ {
/*     */   public static final String RECIPE_BOOK_KEY = "recipeBook";
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public ServerRecipeBook(DisplayCollector collector) {
/*  43 */     this.unlocked = Sets.newIdentityHashSet(); this.highlighted = Sets.newIdentityHashSet(); this.collector = collector;
/*     */   } private final DisplayCollector collector; @VisibleForTesting
/*     */   protected final Set<RegistryKey<Recipe<?>>> unlocked; @VisibleForTesting
/*     */   protected final Set<RegistryKey<Recipe<?>>> highlighted; public void unlock(RegistryKey<Recipe<?>> recipeKey) {
/*  47 */     this.unlocked.add(recipeKey);
/*     */   }
/*     */   
/*     */   public boolean isUnlocked(RegistryKey<Recipe<?>> recipeKey) {
/*  51 */     return this.unlocked.contains(recipeKey);
/*     */   }
/*     */   
/*     */   public void lock(RegistryKey<Recipe<?>> recipeKey) {
/*  55 */     this.unlocked.remove(recipeKey);
/*  56 */     this.highlighted.remove(recipeKey);
/*     */   }
/*     */   
/*     */   public void unmarkHighlighted(RegistryKey<Recipe<?>> recipeKey) {
/*  60 */     this.highlighted.remove(recipeKey);
/*     */   }
/*     */   
/*     */   private void markHighlighted(RegistryKey<Recipe<?>> recipeKey) {
/*  64 */     this.highlighted.add(recipeKey);
/*     */   }
/*     */   
/*     */   public int unlockRecipes(Collection<RecipeEntry<?>> recipes, ServerPlayerEntity player) {
/*  68 */     List<RecipeBookAddS2CPacket.Entry> list = new ArrayList<>();
/*     */     
/*  70 */     for (RecipeEntry<?> recipeEntry : recipes) {
/*  71 */       RegistryKey<Recipe<?>> registryKey = recipeEntry.id();
/*  72 */       if (!this.unlocked.contains(registryKey) && !recipeEntry.value().isIgnoredInRecipeBook()) {
/*  73 */         unlock(registryKey);
/*  74 */         markHighlighted(registryKey);
/*  75 */         this.collector.displaysForRecipe(registryKey, display -> list.add(new RecipeBookAddS2CPacket.Entry(display, recipeEntry.value().showNotification(), true)));
/*  76 */         Criteria.RECIPE_UNLOCKED.trigger(player, recipeEntry);
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     if (!list.isEmpty()) {
/*  81 */       player.networkHandler.sendPacket((Packet<?>)new RecipeBookAddS2CPacket(list, false));
/*     */     }
/*     */     
/*  84 */     return list.size();
/*     */   }
/*     */   
/*     */   public int lockRecipes(Collection<RecipeEntry<?>> recipes, ServerPlayerEntity player) {
/*  88 */     List<NetworkRecipeId> list = Lists.newArrayList();
/*     */     
/*  90 */     for (RecipeEntry<?> recipeEntry : recipes) {
/*  91 */       RegistryKey<Recipe<?>> registryKey = recipeEntry.id();
/*  92 */       if (this.unlocked.contains(registryKey)) {
/*  93 */         lock(registryKey);
/*  94 */         this.collector.displaysForRecipe(registryKey, display -> list.add(display.id()));
/*     */       } 
/*     */     } 
/*     */     
/*  98 */     if (!list.isEmpty()) {
/*  99 */       player.networkHandler.sendPacket((Packet<?>)new RecipeBookRemoveS2CPacket(list));
/*     */     }
/*     */     
/* 102 */     return list.size();
/*     */   }
/*     */   
/*     */   private void handleList(List<RegistryKey<Recipe<?>>> recipes, Consumer<RegistryKey<Recipe<?>>> handler, Predicate<RegistryKey<Recipe<?>>> validPredicate) {
/* 106 */     for (RegistryKey<Recipe<?>> registryKey : recipes) {
/* 107 */       if (!validPredicate.test(registryKey)) {
/* 108 */         LOGGER.error("Tried to load unrecognized recipe: {} removed now.", registryKey); continue;
/*     */       } 
/* 110 */       handler.accept(registryKey);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendInitRecipesPacket(ServerPlayerEntity player) {
/* 116 */     player.networkHandler.sendPacket((Packet<?>)new RecipeBookSettingsS2CPacket(getOptions().copy()));
/* 117 */     List<RecipeBookAddS2CPacket.Entry> list = new ArrayList<>(this.unlocked.size());
/*     */     
/* 119 */     for (Iterator<RegistryKey<Recipe<?>>> iterator = this.unlocked.iterator(); iterator.hasNext(); ) { RegistryKey<Recipe<?>> registryKey = iterator.next();
/* 120 */       this.collector.displaysForRecipe(registryKey, display -> list.add(new RecipeBookAddS2CPacket.Entry(display, false, this.highlighted.contains(registryKey)))); }
/*     */ 
/*     */     
/* 123 */     player.networkHandler.sendPacket((Packet<?>)new RecipeBookAddS2CPacket(list, true));
/*     */   }
/*     */   
/*     */   public void copyFrom(ServerRecipeBook recipeBook) {
/* 127 */     unpack(recipeBook.pack());
/*     */   }
/*     */   
/*     */   public Packed pack() {
/* 131 */     return new Packed(this.options.copy(), List.copyOf(this.unlocked), List.copyOf(this.highlighted));
/*     */   }
/*     */   
/*     */   private void unpack(Packed packed) {
/* 135 */     this.unlocked.clear();
/* 136 */     this.highlighted.clear();
/* 137 */     this.options.copyFrom(packed.settings);
/* 138 */     this.unlocked.addAll(packed.known);
/* 139 */     this.highlighted.addAll(packed.highlight);
/*     */   }
/*     */   
/*     */   public void unpack(Packed packed, Predicate<RegistryKey<Recipe<?>>> validPredicate) {
/* 143 */     this.options.copyFrom(packed.settings);
/* 144 */     Objects.requireNonNull(this.unlocked); handleList(packed.known, this.unlocked::add, validPredicate);
/* 145 */     Objects.requireNonNull(this.highlighted); handleList(packed.highlight, this.highlighted::add, validPredicate);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface DisplayCollector {
/*     */     void displaysForRecipe(RegistryKey<Recipe<?>> param1RegistryKey, Consumer<RecipeDisplayEntry> param1Consumer); }
/*     */   
/*     */   public static final class Packed extends Record { final RecipeBookOptions settings;
/*     */     
/*     */     static {
/* 155 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RecipeBookOptions.CODEC.forGetter(Packed::settings), (App)Recipe.KEY_CODEC.listOf().fieldOf("recipes").forGetter(Packed::known), (App)Recipe.KEY_CODEC.listOf().fieldOf("toBeDisplayed").forGetter(Packed::highlight)).apply((Applicative)instance, Packed::new));
/*     */     }
/*     */     
/*     */     final List<RegistryKey<Recipe<?>>> known;
/*     */     final List<RegistryKey<Recipe<?>>> highlight;
/*     */     public static final Codec<Packed> CODEC;
/*     */     
/*     */     public Packed(RecipeBookOptions recipeBookOptions, List<RegistryKey<Recipe<?>>> list, List<RegistryKey<Recipe<?>>> list2) {
/*     */       this.settings = recipeBookOptions;
/*     */       this.known = list;
/*     */       this.highlight = list2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ServerRecipeBook$Packed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/network/ServerRecipeBook$Packed;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ServerRecipeBook$Packed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/network/ServerRecipeBook$Packed;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ServerRecipeBook$Packed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/network/ServerRecipeBook$Packed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RecipeBookOptions settings() {
/*     */       return this.settings;
/*     */     }
/*     */     
/*     */     public List<RegistryKey<Recipe<?>>> known() {
/*     */       return this.known;
/*     */     }
/*     */     
/*     */     public List<RegistryKey<Recipe<?>>> highlight() {
/*     */       return this.highlight;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerRecipeBook.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
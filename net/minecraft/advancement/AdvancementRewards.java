/*     */ package net.minecraft.advancement;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.LazyContainer;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public final class AdvancementRewards extends Record {
/*     */   private final int experience;
/*     */   private final List<RegistryKey<LootTable>> loot;
/*     */   private final List<RegistryKey<Recipe<?>>> recipes;
/*     */   private final Optional<LazyContainer> function;
/*     */   public static final Codec<AdvancementRewards> CODEC;
/*  26 */   public static final AdvancementRewards NONE = new AdvancementRewards(0, List.of(), List.of(), Optional.empty()); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.optionalFieldOf("experience", Integer.valueOf(0)).forGetter(AdvancementRewards::experience), (App)LootTable.TABLE_KEY.listOf().optionalFieldOf("loot", List.of()).forGetter(AdvancementRewards::loot), (App)Recipe.KEY_CODEC.listOf().optionalFieldOf("recipes", List.of()).forGetter(AdvancementRewards::recipes), (App)LazyContainer.CODEC.optionalFieldOf("function").forGetter(AdvancementRewards::function)).apply((Applicative)instance, AdvancementRewards::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void apply(ServerPlayerEntity player) {
/*  37 */     player.addExperience(this.experience);
/*  38 */     ServerWorld serverWorld = player.getWorld();
/*  39 */     MinecraftServer minecraftServer = serverWorld.getServer();
/*     */ 
/*     */ 
/*     */     
/*  43 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(serverWorld)).add(LootContextParameters.THIS_ENTITY, player).add(LootContextParameters.ORIGIN, player.getPos()).build(LootContextTypes.ADVANCEMENT_REWARD);
/*  44 */     boolean bl = false;
/*     */     
/*  46 */     for (RegistryKey<LootTable> registryKey : this.loot) {
/*  47 */       for (ObjectListIterator<ItemStack> objectListIterator = minecraftServer.getReloadableRegistries().getLootTable(registryKey).generateLoot(lootWorldContext).iterator(); objectListIterator.hasNext(); ) { ItemStack itemStack = objectListIterator.next();
/*  48 */         if (player.giveItemStack(itemStack)) {
/*  49 */           serverWorld.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.PLAYERS, 0.2F, ((player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.7F + 1.0F) * 2.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  59 */           bl = true; continue;
/*     */         } 
/*  61 */         ItemEntity itemEntity = player.dropItem(itemStack, false);
/*  62 */         if (itemEntity != null) {
/*  63 */           itemEntity.resetPickupDelay();
/*  64 */           itemEntity.setOwner(player.getUuid());
/*     */         }  }
/*     */     
/*     */     } 
/*     */ 
/*     */     
/*  70 */     if (bl) {
/*  71 */       player.currentScreenHandler.sendContentUpdates();
/*     */     }
/*     */     
/*  74 */     if (!this.recipes.isEmpty()) {
/*  75 */       player.unlockRecipes(this.recipes);
/*     */     }
/*     */ 
/*     */     
/*  79 */     this.function.flatMap(function -> function.get(minecraftServer.getCommandFunctionManager()))
/*  80 */       .ifPresent(function -> minecraftServer.getCommandFunctionManager().execute(function, serverPlayerEntity.getCommandSource().withSilent().withLevel(2)));
/*     */   }
/*     */   public AdvancementRewards(int experience, List<RegistryKey<LootTable>> list, List<RegistryKey<Recipe<?>>> list2, Optional<LazyContainer> optional) { this.experience = experience; this.loot = list;
/*     */     this.recipes = list2;
/*     */     this.function = optional; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/AdvancementRewards;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementRewards; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/AdvancementRewards;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/AdvancementRewards; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/AdvancementRewards;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/advancement/AdvancementRewards;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public int experience() { return this.experience; } public List<RegistryKey<LootTable>> loot() { return this.loot; } public List<RegistryKey<Recipe<?>>> recipes() { return this.recipes; } public Optional<LazyContainer> function() { return this.function; } public static class Builder
/*     */   {
/*  90 */     private int experience; private final ImmutableList.Builder<RegistryKey<LootTable>> loot = ImmutableList.builder(); public static Builder experience(int experience) { return (new Builder()).setExperience(experience); }
/*     */     
/*     */     private final ImmutableList.Builder<RegistryKey<Recipe<?>>> recipes = ImmutableList.builder(); private Optional<Identifier> function = Optional.empty();
/*     */     public Builder setExperience(int experience) {
/*  94 */       this.experience += experience;
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public static Builder loot(RegistryKey<LootTable> loot) {
/*  99 */       return (new Builder()).addLoot(loot);
/*     */     }
/*     */     
/*     */     public Builder addLoot(RegistryKey<LootTable> loot) {
/* 103 */       this.loot.add(loot);
/* 104 */       return this;
/*     */     }
/*     */     
/*     */     public static Builder recipe(RegistryKey<Recipe<?>> recipeKey) {
/* 108 */       return (new Builder()).addRecipe(recipeKey);
/*     */     }
/*     */     
/*     */     public Builder addRecipe(RegistryKey<Recipe<?>> recipeKey) {
/* 112 */       this.recipes.add(recipeKey);
/* 113 */       return this;
/*     */     }
/*     */     
/*     */     public static Builder function(Identifier function) {
/* 117 */       return (new Builder()).setFunction(function);
/*     */     }
/*     */     
/*     */     public Builder setFunction(Identifier function) {
/* 121 */       this.function = Optional.of(function);
/* 122 */       return this;
/*     */     }
/*     */     
/*     */     public AdvancementRewards build() {
/* 126 */       return new AdvancementRewards(this.experience, (List<RegistryKey<LootTable>>)this.loot.build(), (List<RegistryKey<Recipe<?>>>)this.recipes.build(), this.function.map(LazyContainer::new));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementRewards.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
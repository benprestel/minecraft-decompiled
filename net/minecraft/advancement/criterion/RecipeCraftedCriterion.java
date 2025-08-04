/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class RecipeCraftedCriterion extends AbstractCriterion<RecipeCraftedCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 21 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, RegistryKey<Recipe<?>> recipeKey, List<ItemStack> ingredients) {
/* 25 */     trigger(player, conditions -> conditions.matches(registryKey, list));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final RegistryKey<Recipe<?>> recipeId;
/*    */     
/*    */     static {
/* 31 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)Recipe.KEY_CODEC.fieldOf("recipe_id").forGetter(Conditions::recipeId), (App)ItemPredicate.CODEC.listOf().optionalFieldOf("ingredients", List.of()).forGetter(Conditions::ingredients)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final List<ItemPredicate> ingredients;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(RegistryKey<Recipe<?>> recipeKey, List<ItemPredicate.Builder> ingredients) {
/* 40 */       return Criteria.RECIPE_CRAFTED.create(new Conditions(Optional.empty(), recipeKey, ingredients.stream().map(ItemPredicate.Builder::build).toList()));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(RegistryKey<Recipe<?>> recipeKey) {
/* 45 */       return Criteria.RECIPE_CRAFTED.create(new Conditions(Optional.empty(), recipeKey, List.of()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createCrafterRecipeCrafted(RegistryKey<Recipe<?>> recipeKey) {
/* 49 */       return Criteria.CRAFTER_RECIPE_CRAFTED.create(new Conditions(Optional.empty(), recipeKey, List.of()));
/*    */     }
/*    */     
/*    */     boolean matches(RegistryKey<Recipe<?>> recipeKey, List<ItemStack> ingredients) {
/* 53 */       if (recipeKey != this.recipeId) {
/* 54 */         return false;
/*    */       }
/* 56 */       List<ItemStack> list = new ArrayList<>(ingredients);
/*    */       
/* 58 */       for (ItemPredicate itemPredicate : this.ingredients) {
/* 59 */         boolean bl = false;
/* 60 */         for (Iterator<ItemStack> iterator = list.iterator(); iterator.hasNext();) {
/*    */ 
/*    */           
/* 63 */           if (itemPredicate.test(iterator.next())) {
/* 64 */             iterator.remove();
/* 65 */             bl = true;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/* 70 */         if (!bl) {
/* 71 */           return false;
/*    */         }
/*    */       } 
/*    */       
/* 75 */       return true;
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, RegistryKey<Recipe<?>> registryKey, List<ItemPredicate> ingredients) {
/*    */       this.player = playerPredicate;
/*    */       this.recipeId = registryKey;
/*    */       this.ingredients = ingredients;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/RecipeCraftedCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public RegistryKey<Recipe<?>> recipeId() {
/*    */       return this.recipeId;
/*    */     }
/*    */     
/*    */     public List<ItemPredicate> ingredients() {
/*    */       return this.ingredients;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\RecipeCraftedCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
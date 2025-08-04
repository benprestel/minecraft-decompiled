/*    */ package net.minecraft.item;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.RecipeEntry;
/*    */ import net.minecraft.recipe.ServerRecipeManager;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class KnowledgeBookItem extends Item {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public KnowledgeBookItem(Item.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 28 */     ItemStack itemStack = user.getStackInHand(hand);
/* 29 */     List<RegistryKey<Recipe<?>>> list = (List<RegistryKey<Recipe<?>>>)itemStack.getOrDefault(DataComponentTypes.RECIPES, List.of());
/* 30 */     itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 31 */     if (list.isEmpty()) {
/* 32 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 34 */     if (!world.isClient) {
/* 35 */       ServerRecipeManager serverRecipeManager = world.getServer().getRecipeManager();
/* 36 */       List<RecipeEntry<?>> list2 = new ArrayList<>(list.size());
/*    */       
/* 38 */       for (RegistryKey<Recipe<?>> registryKey : list) {
/* 39 */         Optional<RecipeEntry<?>> optional = serverRecipeManager.get(registryKey);
/* 40 */         if (optional.isPresent()) {
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 45 */           list2.add(optional.get()); continue;
/*    */         }  LOGGER.error("Invalid recipe: {}", registryKey); return (ActionResult)ActionResult.FAIL;
/*    */       } 
/* 48 */       user.unlockRecipes(list2);
/* 49 */       user.incrementStat(Stats.USED.getOrCreateStat(this));
/*    */     } 
/*    */     
/* 52 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\KnowledgeBookItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
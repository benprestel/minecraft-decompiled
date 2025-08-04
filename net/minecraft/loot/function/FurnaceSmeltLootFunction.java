/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.recipe.RecipeEntry;
/*    */ import net.minecraft.recipe.SmeltingRecipe;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*    */ import net.minecraft.world.World;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class FurnaceSmeltLootFunction extends ConditionalLootFunction {
/* 20 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<FurnaceSmeltLootFunction> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).apply((Applicative)instance, FurnaceSmeltLootFunction::new)); }
/*    */ 
/*    */   
/*    */   private FurnaceSmeltLootFunction(List<LootCondition> conditions) {
/* 24 */     super(conditions);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<FurnaceSmeltLootFunction> getType() {
/* 29 */     return LootFunctionTypes.FURNACE_SMELT;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 34 */     if (stack.isEmpty()) {
/* 35 */       return stack;
/*    */     }
/* 37 */     SingleStackRecipeInput singleStackRecipeInput = new SingleStackRecipeInput(stack);
/* 38 */     Optional<RecipeEntry<SmeltingRecipe>> optional = context.getWorld().getRecipeManager().getFirstMatch(RecipeType.SMELTING, (RecipeInput)singleStackRecipeInput, (World)context.getWorld());
/*    */ 
/*    */     
/* 41 */     if (optional.isPresent()) {
/* 42 */       ItemStack itemStack = ((SmeltingRecipe)((RecipeEntry)optional.get()).value()).craft(singleStackRecipeInput, (RegistryWrapper.WrapperLookup)context.getWorld().getRegistryManager());
/* 43 */       if (!itemStack.isEmpty()) {
/* 44 */         return itemStack.copyWithCount(stack.getCount());
/*    */       }
/*    */     } 
/*    */     
/* 48 */     LOGGER.warn("Couldn't smelt {} because there is no smelting recipe", stack);
/* 49 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder() {
/* 54 */     return builder(FurnaceSmeltLootFunction::new);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\FurnaceSmeltLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
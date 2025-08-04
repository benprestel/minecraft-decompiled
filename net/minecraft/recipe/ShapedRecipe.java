/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.display.ShapedCraftingRecipeDisplay;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ShapedRecipe implements CraftingRecipe {
/*     */   final RawShapedRecipe raw;
/*     */   final ItemStack result;
/*     */   final String group;
/*     */   
/*     */   public ShapedRecipe(String group, CraftingRecipeCategory category, RawShapedRecipe raw, ItemStack result, boolean showNotification) {
/*  32 */     this.group = group;
/*  33 */     this.category = category;
/*  34 */     this.raw = raw;
/*  35 */     this.result = result;
/*  36 */     this.showNotification = showNotification;
/*     */   } final CraftingRecipeCategory category; final boolean showNotification; @Nullable
/*     */   private IngredientPlacement ingredientPlacement;
/*     */   public ShapedRecipe(String group, CraftingRecipeCategory category, RawShapedRecipe raw, ItemStack result) {
/*  40 */     this(group, category, raw, result, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeSerializer<? extends ShapedRecipe> getSerializer() {
/*  45 */     return RecipeSerializer.SHAPED;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getGroup() {
/*  50 */     return this.group;
/*     */   }
/*     */ 
/*     */   
/*     */   public CraftingRecipeCategory getCategory() {
/*  55 */     return this.category;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public List<Optional<Ingredient>> getIngredients() {
/*  60 */     return this.raw.getIngredients();
/*     */   }
/*     */ 
/*     */   
/*     */   public IngredientPlacement getIngredientPlacement() {
/*  65 */     if (this.ingredientPlacement == null) {
/*  66 */       this.ingredientPlacement = IngredientPlacement.forMultipleSlots(this.raw.getIngredients());
/*     */     }
/*     */     
/*  69 */     return this.ingredientPlacement;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showNotification() {
/*  74 */     return this.showNotification;
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  78 */     return this.raw.matches(craftingRecipeInput);
/*     */   }
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  82 */     return this.result.copy();
/*     */   }
/*     */   
/*     */   public int getWidth() {
/*  86 */     return this.raw.getWidth();
/*     */   }
/*     */   
/*     */   public int getHeight() {
/*  90 */     return this.raw.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeDisplay> getDisplays() {
/*  95 */     return (List)List.of(new ShapedCraftingRecipeDisplay(this.raw
/*     */           
/*  97 */           .getWidth(), this.raw
/*  98 */           .getHeight(), this.raw
/*     */ 
/*     */ 
/*     */           
/* 102 */           .getIngredients().stream().map(ingredient -> (SlotDisplay)ingredient.map(Ingredient::toDisplay).orElse(SlotDisplay.EmptySlotDisplay.INSTANCE)).toList(), (SlotDisplay)new SlotDisplay.StackSlotDisplay(this.result), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Serializer
/*     */     implements RecipeSerializer<ShapedRecipe>
/*     */   {
/*     */     public static final MapCodec<ShapedRecipe> CODEC;
/*     */     
/* 112 */     public static final PacketCodec<RegistryByteBuf, ShapedRecipe> PACKET_CODEC = PacketCodec.ofStatic(Serializer::write, Serializer::read); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(()), (App)CraftingRecipeCategory.CODEC.fieldOf("category").orElse(CraftingRecipeCategory.MISC).forGetter(()), (App)RawShapedRecipe.CODEC.forGetter(()), (App)ItemStack.VALIDATED_CODEC.fieldOf("result").forGetter(()), (App)Codec.BOOL.optionalFieldOf("show_notification", Boolean.valueOf(true)).forGetter(())).apply((Applicative)instance, ShapedRecipe::new)); }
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
/*     */     
/*     */     public MapCodec<ShapedRecipe> codec() {
/* 127 */       return CODEC;
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, ShapedRecipe> packetCodec() {
/* 132 */       return PACKET_CODEC;
/*     */     }
/*     */     
/*     */     private static ShapedRecipe read(RegistryByteBuf buf) {
/* 136 */       String string = buf.readString();
/* 137 */       CraftingRecipeCategory craftingRecipeCategory = (CraftingRecipeCategory)buf.readEnumConstant(CraftingRecipeCategory.class);
/* 138 */       RawShapedRecipe rawShapedRecipe = (RawShapedRecipe)RawShapedRecipe.PACKET_CODEC.decode(buf);
/* 139 */       ItemStack itemStack = (ItemStack)ItemStack.PACKET_CODEC.decode(buf);
/* 140 */       boolean bl = buf.readBoolean();
/* 141 */       return new ShapedRecipe(string, craftingRecipeCategory, rawShapedRecipe, itemStack, bl);
/*     */     }
/*     */     
/*     */     private static void write(RegistryByteBuf buf, ShapedRecipe recipe) {
/* 145 */       buf.writeString(recipe.group);
/* 146 */       buf.writeEnumConstant((Enum)recipe.category);
/* 147 */       RawShapedRecipe.PACKET_CODEC.encode(buf, recipe.raw);
/* 148 */       ItemStack.PACKET_CODEC.encode(buf, recipe.result);
/* 149 */       buf.writeBoolean(recipe.showNotification);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ShapedRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
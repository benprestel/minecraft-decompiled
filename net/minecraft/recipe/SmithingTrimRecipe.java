/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrim;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.recipe.display.SmithingRecipeDisplay;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.recipe.input.SmithingRecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SmithingTrimRecipe implements SmithingRecipe {
/*     */   final Ingredient template;
/*     */   final Ingredient base;
/*     */   
/*     */   public SmithingTrimRecipe(Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern) {
/*  34 */     this.template = template;
/*  35 */     this.base = base;
/*  36 */     this.addition = addition;
/*  37 */     this.pattern = pattern;
/*     */   } final Ingredient addition; final RegistryEntry<ArmorTrimPattern> pattern; @Nullable
/*     */   private IngredientPlacement ingredientPlacement;
/*     */   public ItemStack craft(SmithingRecipeInput smithingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  41 */     return craft(wrapperLookup, smithingRecipeInput.base(), smithingRecipeInput.addition(), this.pattern);
/*     */   }
/*     */   
/*     */   public static ItemStack craft(RegistryWrapper.WrapperLookup registries, ItemStack base, ItemStack addition, RegistryEntry<ArmorTrimPattern> pattern) {
/*  45 */     Optional<RegistryEntry<ArmorTrimMaterial>> optional = ArmorTrimMaterials.get(registries, addition);
/*  46 */     if (optional.isPresent()) {
/*  47 */       ArmorTrim armorTrim = (ArmorTrim)base.get(DataComponentTypes.TRIM);
/*  48 */       ArmorTrim armorTrim2 = new ArmorTrim(optional.get(), pattern);
/*  49 */       if (Objects.equals(armorTrim, armorTrim2)) {
/*  50 */         return ItemStack.EMPTY;
/*     */       }
/*  52 */       ItemStack itemStack = base.copyWithCount(1);
/*  53 */       itemStack.set(DataComponentTypes.TRIM, armorTrim2);
/*  54 */       return itemStack;
/*     */     } 
/*     */     
/*  57 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Ingredient> template() {
/*  63 */     return Optional.of(this.template);
/*     */   }
/*     */ 
/*     */   
/*     */   public Ingredient base() {
/*  68 */     return this.base;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Ingredient> addition() {
/*  73 */     return Optional.of(this.addition);
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeSerializer<SmithingTrimRecipe> getSerializer() {
/*  78 */     return RecipeSerializer.SMITHING_TRIM;
/*     */   }
/*     */ 
/*     */   
/*     */   public IngredientPlacement getIngredientPlacement() {
/*  83 */     if (this.ingredientPlacement == null) {
/*  84 */       this.ingredientPlacement = IngredientPlacement.forShapeless(List.of(this.template, this.base, this.addition));
/*     */     }
/*     */     
/*  87 */     return this.ingredientPlacement;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeDisplay> getDisplays() {
/*  92 */     SlotDisplay slotDisplay = this.base.toDisplay();
/*  93 */     SlotDisplay slotDisplay2 = this.addition.toDisplay();
/*  94 */     SlotDisplay slotDisplay3 = this.template.toDisplay();
/*     */ 
/*     */     
/*  97 */     return (List)List.of(new SmithingRecipeDisplay(slotDisplay3, slotDisplay, slotDisplay2, (SlotDisplay)new SlotDisplay.SmithingTrimSlotDisplay(slotDisplay, slotDisplay2, this.pattern), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.SMITHING_TABLE)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Serializer
/*     */     implements RecipeSerializer<SmithingTrimRecipe>
/*     */   {
/*     */     private static final MapCodec<SmithingTrimRecipe> CODEC;
/*     */     public static final PacketCodec<RegistryByteBuf, SmithingTrimRecipe> PACKET_CODEC;
/*     */     
/*     */     static {
/* 108 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Ingredient.CODEC.fieldOf("template").forGetter(()), (App)Ingredient.CODEC.fieldOf("base").forGetter(()), (App)Ingredient.CODEC.fieldOf("addition").forGetter(()), (App)ArmorTrimPattern.ENTRY_CODEC.fieldOf("pattern").forGetter(())).apply((Applicative)instance, SmithingTrimRecipe::new)); PACKET_CODEC = PacketCodec.tuple(Ingredient.PACKET_CODEC, recipe -> recipe.template, Ingredient.PACKET_CODEC, recipe -> recipe.base, Ingredient.PACKET_CODEC, recipe -> recipe.addition, ArmorTrimPattern.ENTRY_PACKET_CODEC, recipe -> recipe.pattern, SmithingTrimRecipe::new);
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MapCodec<SmithingTrimRecipe> codec() {
/* 130 */       return CODEC;
/*     */     }
/*     */ 
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, SmithingTrimRecipe> packetCodec() {
/* 135 */       return PACKET_CODEC;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SmithingTrimRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
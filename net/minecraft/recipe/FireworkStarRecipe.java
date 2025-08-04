/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.Map;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.FireworkExplosionComponent;
/*     */ import net.minecraft.item.DyeItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.world.World;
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
/*     */ public class FireworkStarRecipe
/*     */   extends SpecialCraftingRecipe
/*     */ {
/*     */   private static final Map<Item, FireworkExplosionComponent.Type> TYPE_MODIFIER_MAP = Map.of(Items.FIRE_CHARGE, FireworkExplosionComponent.Type.LARGE_BALL, Items.FEATHER, FireworkExplosionComponent.Type.BURST, Items.GOLD_NUGGET, FireworkExplosionComponent.Type.STAR, Items.SKELETON_SKULL, FireworkExplosionComponent.Type.CREEPER, Items.WITHER_SKELETON_SKULL, FireworkExplosionComponent.Type.CREEPER, Items.CREEPER_HEAD, FireworkExplosionComponent.Type.CREEPER, Items.PLAYER_HEAD, FireworkExplosionComponent.Type.CREEPER, Items.DRAGON_HEAD, FireworkExplosionComponent.Type.CREEPER, Items.ZOMBIE_HEAD, FireworkExplosionComponent.Type.CREEPER, Items.PIGLIN_HEAD, FireworkExplosionComponent.Type.CREEPER);
/*     */   private static final Ingredient TRAIL_MODIFIER = Ingredient.ofItem((ItemConvertible)Items.DIAMOND);
/*     */   private static final Ingredient FLICKER_MODIFIER = Ingredient.ofItem((ItemConvertible)Items.GLOWSTONE_DUST);
/*     */   private static final Ingredient GUNPOWDER = Ingredient.ofItem((ItemConvertible)Items.GUNPOWDER);
/*     */   
/*     */   public FireworkStarRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/*  45 */     super(craftingRecipeCategory);
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  49 */     if (craftingRecipeInput.getStackCount() < 2) {
/*  50 */       return false;
/*     */     }
/*  52 */     boolean bl = false;
/*  53 */     boolean bl2 = false;
/*  54 */     boolean bl3 = false;
/*  55 */     boolean bl4 = false;
/*  56 */     boolean bl5 = false;
/*     */     
/*  58 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  59 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  60 */       if (!itemStack.isEmpty())
/*  61 */         if (TYPE_MODIFIER_MAP.containsKey(itemStack.getItem())) {
/*  62 */           if (bl3) {
/*  63 */             return false;
/*     */           }
/*     */           
/*  66 */           bl3 = true;
/*  67 */         } else if (FLICKER_MODIFIER.test(itemStack)) {
/*  68 */           if (bl5) {
/*  69 */             return false;
/*     */           }
/*     */           
/*  72 */           bl5 = true;
/*  73 */         } else if (TRAIL_MODIFIER.test(itemStack)) {
/*  74 */           if (bl4) {
/*  75 */             return false;
/*     */           }
/*     */           
/*  78 */           bl4 = true;
/*  79 */         } else if (GUNPOWDER.test(itemStack)) {
/*  80 */           if (bl) {
/*  81 */             return false;
/*     */           }
/*     */           
/*  84 */           bl = true;
/*     */         }
/*  86 */         else if (itemStack.getItem() instanceof DyeItem) {
/*     */ 
/*     */ 
/*     */           
/*  90 */           bl2 = true;
/*     */         } else {
/*     */           return false;
/*     */         }  
/*     */     } 
/*  95 */     return (bl && bl2);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 100 */     FireworkExplosionComponent.Type type = FireworkExplosionComponent.Type.SMALL_BALL;
/* 101 */     boolean bl = false;
/* 102 */     boolean bl2 = false;
/* 103 */     IntArrayList intArrayList = new IntArrayList();
/*     */     
/* 105 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 106 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/* 107 */       if (!itemStack.isEmpty()) {
/* 108 */         FireworkExplosionComponent.Type type2 = TYPE_MODIFIER_MAP.get(itemStack.getItem());
/* 109 */         if (type2 != null)
/* 110 */         { type = type2; }
/* 111 */         else if (FLICKER_MODIFIER.test(itemStack))
/* 112 */         { bl = true; }
/* 113 */         else if (TRAIL_MODIFIER.test(itemStack))
/* 114 */         { bl2 = true; }
/* 115 */         else { Item item = itemStack.getItem(); if (item instanceof DyeItem) { DyeItem dyeItem = (DyeItem)item;
/* 116 */             intArrayList.add(dyeItem.getColor().getFireworkColor()); }
/*     */            }
/*     */       
/*     */       } 
/*     */     } 
/* 121 */     ItemStack itemStack2 = new ItemStack((ItemConvertible)Items.FIREWORK_STAR);
/* 122 */     itemStack2.set(DataComponentTypes.FIREWORK_EXPLOSION, new FireworkExplosionComponent(type, (IntList)intArrayList, IntList.of(), bl2, bl));
/* 123 */     return itemStack2;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeSerializer<FireworkStarRecipe> getSerializer() {
/* 128 */     return RecipeSerializer.FIREWORK_STAR;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\FireworkStarRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
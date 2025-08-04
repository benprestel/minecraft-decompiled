/*     */ package net.minecraft.recipe.input;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ 
/*     */ public class CraftingRecipeInput implements RecipeInput {
/*     */   public static final CraftingRecipeInput EMPTY = new CraftingRecipeInput(0, 0, List.of());
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final List<ItemStack> stacks;
/*     */   private final RecipeFinder matcher;
/*     */   private final int stackCount;
/*     */   
/*     */   private CraftingRecipeInput(int width, int height, List<ItemStack> stacks) {
/*  17 */     this.matcher = new RecipeFinder(); this.width = width;
/*  18 */     this.height = height;
/*  19 */     this.stacks = stacks;
/*  20 */     int i = 0;
/*     */     
/*  22 */     for (ItemStack itemStack : stacks) {
/*  23 */       if (!itemStack.isEmpty()) {
/*  24 */         i++;
/*  25 */         this.matcher.addInput(itemStack, 1);
/*     */       } 
/*     */     } 
/*     */     
/*  29 */     this.stackCount = i;
/*     */   }
/*     */   
/*     */   public static CraftingRecipeInput create(int width, int height, List<ItemStack> stacks) {
/*  33 */     return createPositioned(width, height, stacks).input();
/*     */   }
/*     */   
/*     */   public static Positioned createPositioned(int width, int height, List<ItemStack> stacks) {
/*  37 */     if (width == 0 || height == 0)
/*     */     {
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
/*     */ 
/*     */ 
/*     */       
/*  80 */       return Positioned.EMPTY; }  int i = width - 1; int j = 0; int k = height - 1; int l = 0; int m; for (m = 0; m < height; m++) { boolean bl = true; for (int n = 0; n < width; n++) { ItemStack itemStack = stacks.get(n + m * width); if (!itemStack.isEmpty()) { i = Math.min(i, n); j = Math.max(j, n); bl = false; }  }  if (!bl) { k = Math.min(k, m); l = Math.max(l, m); }
/*     */        }
/*     */      m = j - i + 1; int o = l - k + 1; if (m <= 0 || o <= 0)
/*     */       return Positioned.EMPTY;  if (m == width && o == height)
/*     */       return new Positioned(new CraftingRecipeInput(width, height, stacks), i, k);  List<ItemStack> list = new ArrayList<>(m * o); for (int p = 0; p < o; p++) { for (int q = 0; q < m; q++) { int r = q + i + (p + k) * width; list.add(stacks.get(r)); }
/*     */        }
/*  86 */      return new Positioned(new CraftingRecipeInput(m, o, list), i, k); } public ItemStack getStackInSlot(int slot) { return this.stacks.get(slot); }
/*     */ 
/*     */   
/*     */   public ItemStack getStackInSlot(int x, int y) {
/*  90 */     return this.stacks.get(x + y * this.width);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  95 */     return this.stacks.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 100 */     return (this.stackCount == 0);
/*     */   }
/*     */   
/*     */   public RecipeFinder getRecipeMatcher() {
/* 104 */     return this.matcher;
/*     */   }
/*     */   
/*     */   public List<ItemStack> getStacks() {
/* 108 */     return this.stacks;
/*     */   }
/*     */   
/*     */   public int getStackCount() {
/* 112 */     return this.stackCount;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 116 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 120 */     return this.height;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 124 */     if (o == this) {
/* 125 */       return true;
/*     */     }
/* 127 */     if (o instanceof CraftingRecipeInput) { CraftingRecipeInput craftingRecipeInput = (CraftingRecipeInput)o;
/*     */       
/* 129 */       return (this.width == craftingRecipeInput.width && this.height == craftingRecipeInput.height && this.stackCount == craftingRecipeInput.stackCount && ItemStack.stacksEqual(this.stacks, craftingRecipeInput.stacks)); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 137 */     i = ItemStack.listHashCode(this.stacks);
/* 138 */     i = 31 * i + this.width;
/* 139 */     return 31 * i + this.height; } public static final class Positioned extends Record { private final CraftingRecipeInput input; private final int left; private final int top; public static final Positioned EMPTY = new Positioned(CraftingRecipeInput.EMPTY, 0, 0); public Positioned(CraftingRecipeInput craftingRecipeInput, int i, int j) { this.input = craftingRecipeInput; this.left = i; this.top = j; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #139	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #139	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #139	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/input/CraftingRecipeInput$Positioned;
/* 139 */       //   0	8	1	object	Ljava/lang/Object; } public CraftingRecipeInput input() { return this.input; } public int left() { return this.left; } public int top() { return this.top; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\input\CraftingRecipeInput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.BitSet;
/*     */ import java.util.List;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ class Matcher
/*     */ {
/*     */   private final List<? extends RecipeMatcher.RawIngredient<T>> ingredients;
/*     */   private final int totalIngredients;
/*     */   private final List<T> requiredItems;
/*     */   private final int totalRequiredItems;
/*     */   private final BitSet bits;
/*     */   private final IntList ingredientItemLookup;
/*     */   
/*     */   public Matcher(RecipeMatcher<T> recipeMatcher, List<? extends RecipeMatcher.RawIngredient<T>> ingredients) {
/* 130 */     this.ingredientItemLookup = (IntList)new IntArrayList(); this.ingredients = ingredients;
/* 131 */     this.totalIngredients = ingredients.size();
/* 132 */     this.requiredItems = recipeMatcher.createItemRequirementList(ingredients);
/* 133 */     this.totalRequiredItems = this.requiredItems.size();
/* 134 */     this.bits = new BitSet(getVisitedIngredientIndexCount() + getVisitedItemIndexCount() + getRequirementIndexCount() + getItemMatchIndexCount() + getMissingIndexCount());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     initItemMatch();
/*     */   }
/*     */   
/*     */   private void initItemMatch() {
/* 145 */     for (int i = 0; i < this.totalIngredients; i++) {
/* 146 */       RecipeMatcher.RawIngredient<T> rawIngredient = this.ingredients.get(i);
/*     */       
/* 148 */       for (int j = 0; j < this.totalRequiredItems; j++) {
/* 149 */         if (rawIngredient.acceptsItem(this.requiredItems.get(j))) {
/* 150 */           setMatch(j, i);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean match(int quantity, @Nullable RecipeMatcher.ItemCallback<T> itemCallback) {
/* 157 */     if (quantity <= 0) {
/* 158 */       return true;
/*     */     }
/* 160 */     int i = 0;
/*     */     while (true) {
/*     */       boolean bl;
/* 163 */       IntList intList = tryFindIngredientItemLookup(quantity);
/* 164 */       if (intList == null) {
/* 165 */         bl = (i == this.totalIngredients);
/* 166 */         boolean bl2 = (bl && itemCallback != null);
/* 167 */         clearVisited();
/* 168 */         clearRequirements();
/*     */         
/* 170 */         for (int m = 0; m < this.totalIngredients; m++) {
/* 171 */           for (int n = 0; n < this.totalRequiredItems; n++) {
/* 172 */             if (isMissing(n, m)) {
/* 173 */               markNotMissing(n, m);
/* 174 */               this.field_7554.addInput(this.requiredItems.get(n), quantity);
/* 175 */               if (bl2) {
/* 176 */                 itemCallback.accept(this.requiredItems.get(n));
/*     */               }
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/* 183 */         if (!field_52505 && !this.bits.get(getMissingIndexOffset(), getMissingIndexOffset() + getMissingIndexCount()).isEmpty()) throw new AssertionError();
/*     */         
/* 185 */         return bl;
/*     */       } 
/*     */       
/* 188 */       int j = bl.getInt(0);
/* 189 */       this.field_7554.consume(this.requiredItems.get(j), quantity);
/* 190 */       int k = bl.size() - 1;
/* 191 */       unfulfillRequirement(bl.getInt(k));
/* 192 */       i++;
/*     */       
/* 194 */       for (int l = 0; l < bl.size() - 1; l++) {
/* 195 */         if (isItem(l)) {
/* 196 */           int m = bl.getInt(l);
/* 197 */           int n = bl.getInt(l + 1);
/* 198 */           markMissing(m, n);
/*     */         } else {
/* 200 */           int m = bl.getInt(l + 1);
/* 201 */           int n = bl.getInt(l);
/* 202 */           markNotMissing(m, n);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isItem(int index) {
/* 210 */     return ((index & 0x1) == 0);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private IntList tryFindIngredientItemLookup(int min) {
/* 215 */     clearVisited();
/*     */     
/* 217 */     for (int i = 0; i < this.totalRequiredItems; i++) {
/* 218 */       if (this.field_7554.hasAtLeast(this.requiredItems.get(i), min)) {
/* 219 */         IntList intList = findIngredientItemLookup(i);
/* 220 */         if (intList != null) {
/* 221 */           return intList;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 226 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private IntList findIngredientItemLookup(int itemIndex) {
/* 231 */     this.ingredientItemLookup.clear();
/* 232 */     markItemVisited(itemIndex);
/* 233 */     this.ingredientItemLookup.add(itemIndex);
/*     */     
/* 235 */     while (!this.ingredientItemLookup.isEmpty()) {
/* 236 */       int i = this.ingredientItemLookup.size();
/* 237 */       if (isItem(i - 1)) {
/* 238 */         int m = this.ingredientItemLookup.getInt(i - 1);
/*     */         
/* 240 */         for (int k = 0; k < this.totalIngredients; k++) {
/* 241 */           if (!hasVisitedIngredient(k) && matches(m, k) && !isMissing(m, k)) {
/* 242 */             markIngredientVisited(k);
/* 243 */             this.ingredientItemLookup.add(k);
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 248 */         int m = this.ingredientItemLookup.getInt(i - 1);
/* 249 */         if (!getRequirement(m)) {
/* 250 */           return this.ingredientItemLookup;
/*     */         }
/*     */         
/* 253 */         for (int k = 0; k < this.totalRequiredItems; k++) {
/* 254 */           if (!isRequirementUnfulfilled(k) && isMissing(k, m)) {
/* 255 */             if (!field_52505 && !matches(k, m)) throw new AssertionError();
/*     */             
/* 257 */             markItemVisited(k);
/* 258 */             this.ingredientItemLookup.add(k);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 264 */       int j = this.ingredientItemLookup.size();
/* 265 */       if (j == i) {
/* 266 */         this.ingredientItemLookup.removeInt(j - 1);
/*     */       }
/*     */     } 
/*     */     
/* 270 */     return null;
/*     */   }
/*     */   
/*     */   private int getVisitedIngredientIndexOffset() {
/* 274 */     return 0;
/*     */   }
/*     */   
/*     */   private int getVisitedIngredientIndexCount() {
/* 278 */     return this.totalIngredients;
/*     */   }
/*     */   
/*     */   private int getVisitedItemIndexOffset() {
/* 282 */     return getVisitedIngredientIndexOffset() + getVisitedIngredientIndexCount();
/*     */   }
/*     */   
/*     */   private int getVisitedItemIndexCount() {
/* 286 */     return this.totalRequiredItems;
/*     */   }
/*     */   
/*     */   private int getRequirementIndexOffset() {
/* 290 */     return getVisitedItemIndexOffset() + getVisitedItemIndexCount();
/*     */   }
/*     */   
/*     */   private int getRequirementIndexCount() {
/* 294 */     return this.totalIngredients;
/*     */   }
/*     */   
/*     */   private int getItemMatchIndexOffset() {
/* 298 */     return getRequirementIndexOffset() + getRequirementIndexCount();
/*     */   }
/*     */   
/*     */   private int getItemMatchIndexCount() {
/* 302 */     return this.totalIngredients * this.totalRequiredItems;
/*     */   }
/*     */   
/*     */   private int getMissingIndexOffset() {
/* 306 */     return getItemMatchIndexOffset() + getItemMatchIndexCount();
/*     */   }
/*     */   
/*     */   private int getMissingIndexCount() {
/* 310 */     return this.totalIngredients * this.totalRequiredItems;
/*     */   }
/*     */   
/*     */   private boolean getRequirement(int itemId) {
/* 314 */     return this.bits.get(getRequirementIndex(itemId));
/*     */   }
/*     */   
/*     */   private void unfulfillRequirement(int itemId) {
/* 318 */     this.bits.set(getRequirementIndex(itemId));
/*     */   }
/*     */   
/*     */   private int getRequirementIndex(int itemId) {
/* 322 */     if (!field_52505 && (itemId < 0 || itemId >= this.totalIngredients)) throw new AssertionError();
/*     */     
/* 324 */     return getRequirementIndexOffset() + itemId;
/*     */   }
/*     */   
/*     */   private void clearRequirements() {
/* 328 */     clear(getRequirementIndexOffset(), getRequirementIndexCount());
/*     */   }
/*     */   
/*     */   private void setMatch(int itemIndex, int ingredientIndex) {
/* 332 */     this.bits.set(getMatchIndex(itemIndex, ingredientIndex));
/*     */   }
/*     */   
/*     */   private boolean matches(int itemIndex, int ingredientIndex) {
/* 336 */     return this.bits.get(getMatchIndex(itemIndex, ingredientIndex));
/*     */   }
/*     */   
/*     */   private int getMatchIndex(int itemIndex, int ingredientIndex) {
/* 340 */     if (!field_52505 && (itemIndex < 0 || itemIndex >= this.totalRequiredItems)) throw new AssertionError();
/*     */     
/* 342 */     if (!field_52505 && (ingredientIndex < 0 || ingredientIndex >= this.totalIngredients)) throw new AssertionError();
/*     */     
/* 344 */     return getItemMatchIndexOffset() + itemIndex * this.totalIngredients + ingredientIndex;
/*     */   }
/*     */   
/*     */   private boolean isMissing(int itemIndex, int ingredientIndex) {
/* 348 */     return this.bits.get(getMissingIndex(itemIndex, ingredientIndex));
/*     */   }
/*     */   
/*     */   private void markMissing(int itemIndex, int ingredientIndex) {
/* 352 */     int i = getMissingIndex(itemIndex, ingredientIndex);
/*     */     
/* 354 */     if (!field_52505 && this.bits.get(i)) throw new AssertionError();
/*     */     
/* 356 */     this.bits.set(i);
/*     */   }
/*     */   
/*     */   private void markNotMissing(int itemIndex, int ingredientIndex) {
/* 360 */     int i = getMissingIndex(itemIndex, ingredientIndex);
/*     */     
/* 362 */     if (!field_52505 && !this.bits.get(i)) throw new AssertionError();
/*     */     
/* 364 */     this.bits.clear(i);
/*     */   }
/*     */   
/*     */   private int getMissingIndex(int itemIndex, int ingredientIndex) {
/* 368 */     if (!field_52505 && (itemIndex < 0 || itemIndex >= this.totalRequiredItems)) throw new AssertionError();
/*     */     
/* 370 */     if (!field_52505 && (ingredientIndex < 0 || ingredientIndex >= this.totalIngredients)) throw new AssertionError();
/*     */     
/* 372 */     return getMissingIndexOffset() + itemIndex * this.totalIngredients + ingredientIndex;
/*     */   }
/*     */   
/*     */   private void markIngredientVisited(int index) {
/* 376 */     this.bits.set(getVisitedIngredientIndex(index));
/*     */   }
/*     */   
/*     */   private boolean hasVisitedIngredient(int index) {
/* 380 */     return this.bits.get(getVisitedIngredientIndex(index));
/*     */   }
/*     */   
/*     */   private int getVisitedIngredientIndex(int index) {
/* 384 */     if (!field_52505 && (index < 0 || index >= this.totalIngredients)) throw new AssertionError();
/*     */     
/* 386 */     return getVisitedIngredientIndexOffset() + index;
/*     */   }
/*     */   
/*     */   private void markItemVisited(int index) {
/* 390 */     this.bits.set(getVisitedItemIndex(index));
/*     */   }
/*     */   
/*     */   private boolean isRequirementUnfulfilled(int index) {
/* 394 */     return this.bits.get(getVisitedItemIndex(index));
/*     */   }
/*     */   
/*     */   private int getVisitedItemIndex(int index) {
/* 398 */     if (!field_52505 && (index < 0 || index >= this.totalRequiredItems)) throw new AssertionError();
/*     */     
/* 400 */     return getVisitedItemIndexOffset() + index;
/*     */   }
/*     */   
/*     */   private void clearVisited() {
/* 404 */     clear(getVisitedIngredientIndexOffset(), getVisitedIngredientIndexCount());
/* 405 */     clear(getVisitedItemIndexOffset(), getVisitedItemIndexCount());
/*     */   }
/*     */   
/*     */   private void clear(int start, int offset) {
/* 409 */     this.bits.clear(start, start + offset);
/*     */   }
/*     */   
/*     */   public int countCrafts(int max, @Nullable RecipeMatcher.ItemCallback<T> itemCallback) {
/* 413 */     int i = 0;
/* 414 */     int j = Math.min(max, this.field_7554.getMaximumCrafts(this.ingredients)) + 1;
/*     */     
/*     */     while (true) {
/* 417 */       int k = (i + j) / 2;
/* 418 */       if (match(k, null))
/* 419 */       { if (j - i <= 1)
/* 420 */         { if (k > 0) {
/* 421 */             match(k, itemCallback);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 429 */           return k; }  i = k; continue; }  j = k;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeMatcher$Matcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
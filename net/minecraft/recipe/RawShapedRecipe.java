/*     */ package net.minecraft.recipe;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.chars.CharArraySet;
/*     */ import it.unimi.dsi.fastutil.chars.CharSet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public final class RawShapedRecipe {
/*     */   private static final int MAX_WIDTH_AND_HEIGHT = 3;
/*     */   public static final char SPACE = ' ';
/*     */   public static final MapCodec<RawShapedRecipe> CODEC;
/*     */   public static final PacketCodec<RegistryByteBuf, RawShapedRecipe> PACKET_CODEC;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final List<Optional<Ingredient>> ingredients;
/*     */   private final Optional<Data> data;
/*     */   private final int ingredientCount;
/*     */   private final boolean symmetrical;
/*     */   
/*     */   static {
/*  37 */     CODEC = Data.CODEC.flatXmap(RawShapedRecipe::fromData, recipe -> (DataResult)recipe.data.<DataResult>map(DataResult::success).orElseGet(())); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, recipe -> Integer.valueOf(recipe.width), PacketCodecs.VAR_INT, recipe -> Integer.valueOf(recipe.height), Ingredient.OPTIONAL_PACKET_CODEC.collect(PacketCodecs.toList()), recipe -> recipe.ingredients, RawShapedRecipe::create);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RawShapedRecipe(int width, int height, List<Optional<Ingredient>> ingredients, Optional<Data> data) {
/*  48 */     this.width = width;
/*  49 */     this.height = height;
/*  50 */     this.ingredients = ingredients;
/*  51 */     this.data = data;
/*  52 */     this.ingredientCount = (int)ingredients.stream().flatMap(Optional::stream).count();
/*  53 */     this.symmetrical = Util.isSymmetrical(width, height, ingredients);
/*     */   }
/*     */   
/*     */   private static RawShapedRecipe create(Integer width, Integer height, List<Optional<Ingredient>> ingredients) {
/*  57 */     return new RawShapedRecipe(width.intValue(), height.intValue(), ingredients, Optional.empty());
/*     */   }
/*     */   
/*     */   public static RawShapedRecipe create(Map<Character, Ingredient> key, String... pattern) {
/*  61 */     return create(key, List.of(pattern));
/*     */   }
/*     */   
/*     */   public static RawShapedRecipe create(Map<Character, Ingredient> key, List<String> pattern) {
/*  65 */     Data data = new Data(key, pattern);
/*  66 */     return (RawShapedRecipe)fromData(data).getOrThrow();
/*     */   }
/*     */   
/*     */   private static DataResult<RawShapedRecipe> fromData(Data data) {
/*  70 */     String[] strings = removePadding(data.pattern);
/*  71 */     int i = strings[0].length();
/*  72 */     int j = strings.length;
/*  73 */     List<Optional<Ingredient>> list = new ArrayList<>(i * j);
/*  74 */     CharArraySet charArraySet = new CharArraySet(data.key.keySet());
/*     */     
/*  76 */     for (String string : strings) {
/*  77 */       for (int k = 0; k < string.length(); k++) {
/*  78 */         Optional<Ingredient> optional; char c = string.charAt(k);
/*     */         
/*  80 */         if (c == ' ') {
/*  81 */           optional = Optional.empty();
/*     */         } else {
/*  83 */           Ingredient ingredient = data.key.get(Character.valueOf(c));
/*  84 */           if (ingredient == null) {
/*  85 */             return DataResult.error(() -> "Pattern references symbol '" + c + "' but it's not defined in the key");
/*     */           }
/*     */           
/*  88 */           optional = Optional.of(ingredient);
/*     */         } 
/*     */         
/*  91 */         charArraySet.remove(c);
/*  92 */         list.add(optional);
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     if (!charArraySet.isEmpty())
/*  97 */       return DataResult.error(() -> "Key defines symbols that aren't used in pattern: " + String.valueOf(charSet)); 
/*  98 */     return DataResult.success(new RawShapedRecipe(i, j, list, Optional.of(data)));
/*     */   }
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
/*     */   @VisibleForTesting
/*     */   static String[] removePadding(List<String> pattern) {
/* 124 */     int i = Integer.MAX_VALUE;
/* 125 */     int j = 0;
/* 126 */     int k = 0;
/* 127 */     int l = 0;
/*     */     
/* 129 */     for (int m = 0; m < pattern.size(); m++) {
/* 130 */       String string = pattern.get(m);
/* 131 */       i = Math.min(i, findFirstSymbol(string));
/* 132 */       int n = findLastSymbol(string);
/* 133 */       j = Math.max(j, n);
/* 134 */       if (n < 0) {
/* 135 */         if (k == m) {
/* 136 */           k++;
/*     */         }
/*     */         
/* 139 */         l++;
/*     */       } else {
/* 141 */         l = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 145 */     if (pattern.size() == l) {
/* 146 */       return new String[0];
/*     */     }
/* 148 */     String[] strings = new String[pattern.size() - l - k];
/*     */     
/* 150 */     for (int o = 0; o < strings.length; o++) {
/* 151 */       strings[o] = ((String)pattern.get(o + k)).substring(i, j + 1);
/*     */     }
/*     */     
/* 154 */     return strings;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int findFirstSymbol(String line) {
/* 159 */     int i = 0;
/*     */     
/* 161 */     while (i < line.length() && line.charAt(i) == ' ') {
/* 162 */       i++;
/*     */     }
/*     */     
/* 165 */     return i;
/*     */   }
/*     */   
/*     */   private static int findLastSymbol(String line) {
/* 169 */     int i = line.length() - 1;
/*     */     
/* 171 */     while (i >= 0 && line.charAt(i) == ' ') {
/* 172 */       i--;
/*     */     }
/*     */     
/* 175 */     return i;
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput input) {
/* 179 */     if (input.getStackCount() != this.ingredientCount) {
/* 180 */       return false;
/*     */     }
/* 182 */     if (input.getWidth() == this.width && input.getHeight() == this.height) {
/* 183 */       if (!this.symmetrical && matches(input, true)) {
/* 184 */         return true;
/*     */       }
/*     */       
/* 187 */       if (matches(input, false)) {
/* 188 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 192 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean matches(CraftingRecipeInput input, boolean mirrored) {
/* 197 */     for (int i = 0; i < this.height; i++) {
/* 198 */       for (int j = 0; j < this.width; j++) {
/*     */         Optional<Ingredient> optional;
/* 200 */         if (mirrored) {
/* 201 */           optional = this.ingredients.get(this.width - j - 1 + i * this.width);
/*     */         } else {
/* 203 */           optional = this.ingredients.get(j + i * this.width);
/*     */         } 
/*     */         
/* 206 */         ItemStack itemStack = input.getStackInSlot(j, i);
/* 207 */         if (!Ingredient.matches(optional, itemStack)) {
/* 208 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 213 */     return true;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 217 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 221 */     return this.height;
/*     */   }
/*     */   
/*     */   public List<Optional<Ingredient>> getIngredients() {
/* 225 */     return this.ingredients;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Data
/*     */     extends Record
/*     */   {
/*     */     final Map<Character, Ingredient> key;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     final List<String> pattern;
/*     */ 
/*     */ 
/*     */     
/*     */     private static final Codec<List<String>> PATTERN_CODEC;
/*     */ 
/*     */ 
/*     */     
/*     */     private static final Codec<Character> KEY_ENTRY_CODEC;
/*     */ 
/*     */ 
/*     */     
/*     */     public static final MapCodec<Data> CODEC;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static {
/* 258 */       PATTERN_CODEC = Codec.STRING.listOf().comapFlatMap(pattern -> { if (pattern.size() > 3) return (Function)DataResult.error(());  if (pattern.isEmpty()) return (Function)DataResult.error(());  int i = ((String)pattern.getFirst()).length(); for (String string : pattern) { if (string.length() > 3) return (Function)DataResult.error(());  if (i != string.length()) return (Function)DataResult.error(());  }  return (Function)DataResult.success(pattern); }Function.identity()); KEY_ENTRY_CODEC = Codec.STRING.comapFlatMap(keyEntry -> (keyEntry.length() != 1) ? DataResult.error(()) : (" ".equals(keyEntry) ? DataResult.error(()) : DataResult.success(Character.valueOf(keyEntry.charAt(0)))), String::valueOf); CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.strictUnboundedMap(KEY_ENTRY_CODEC, Ingredient.CODEC).fieldOf("key").forGetter(()), (App)PATTERN_CODEC.fieldOf("pattern").forGetter(())).apply((Applicative)instance, Data::new));
/*     */     }
/*     */     
/*     */     public Data(Map<Character, Ingredient> map, List<String> list) {
/*     */       this.key = map;
/*     */       this.pattern = list;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/RawShapedRecipe$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/RawShapedRecipe$Data;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/RawShapedRecipe$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/RawShapedRecipe$Data;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/RawShapedRecipe$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/RawShapedRecipe$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Map<Character, Ingredient> key() {
/*     */       return this.key;
/*     */     }
/*     */     
/*     */     public List<String> pattern() {
/*     */       return this.pattern;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RawShapedRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
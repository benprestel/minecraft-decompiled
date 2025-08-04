/*    */ package net.minecraft.block.pattern;
/*    */ 
/*    */ import com.google.common.base.Joiner;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.google.common.collect.Maps;
/*    */ import java.lang.reflect.Array;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.Predicate;
/*    */ import org.apache.commons.lang3.ArrayUtils;
/*    */ import org.apache.commons.lang3.StringUtils;
/*    */ 
/*    */ public class BlockPatternBuilder
/*    */ {
/*    */   private static final Joiner JOINER = Joiner.on(",");
/*    */   private final List<String[]> aisles;
/*    */   private final Map<Character, Predicate<CachedBlockPosition>> charMap;
/*    */   private int height;
/*    */   private int width;
/*    */   
/*    */   private BlockPatternBuilder() {
/* 22 */     this.aisles = Lists.newArrayList(); this.charMap = Maps.newHashMap(); this.charMap.put(Character.valueOf(' '), pos -> true);
/*    */   }
/*    */   
/*    */   public BlockPatternBuilder aisle(String... pattern) {
/* 26 */     if (ArrayUtils.isEmpty((Object[])pattern) || StringUtils.isEmpty(pattern[0]))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 53 */       throw new IllegalArgumentException("Empty pattern for aisle"); }  if (this.aisles.isEmpty()) { this.height = pattern.length; this.width = pattern[0].length(); }  if (pattern.length != this.height)
/*    */       throw new IllegalArgumentException("Expected aisle with height of " + this.height + ", but was given one with a height of " + pattern.length + ")");  for (String string : pattern) { if (string.length() != this.width)
/*    */         throw new IllegalArgumentException("Not all rows in the given aisle are the correct width (expected " + this.width + ", found one with " + string.length() + ")");  for (char c : string.toCharArray()) { if (!this.charMap.containsKey(Character.valueOf(c)))
/*    */           this.charMap.put(Character.valueOf(c), null);  }
/*    */        }
/* 58 */      this.aisles.add(pattern); return this; } public static BlockPatternBuilder start() { return new BlockPatternBuilder(); }
/*    */ 
/*    */   
/*    */   public BlockPatternBuilder where(char key, Predicate<CachedBlockPosition> predicate) {
/* 62 */     this.charMap.put(Character.valueOf(key), predicate);
/* 63 */     return this;
/*    */   }
/*    */   
/*    */   public BlockPattern build() {
/* 67 */     return new BlockPattern(bakePredicates());
/*    */   }
/*    */   
/*    */   private Predicate<CachedBlockPosition>[][][] bakePredicates() {
/* 71 */     validate();
/*    */     
/* 73 */     Predicate[][][] arrayOfPredicate = (Predicate[][][])Array.newInstance(Predicate.class, new int[] { this.aisles.size(), this.height, this.width });
/*    */ 
/*    */     
/* 76 */     for (int i = 0; i < this.aisles.size(); i++) {
/* 77 */       for (int j = 0; j < this.height; j++) {
/* 78 */         for (int k = 0; k < this.width; k++) {
/* 79 */           arrayOfPredicate[i][j][k] = this.charMap.get(Character.valueOf(((String[])this.aisles.get(i))[j].charAt(k)));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     return (Predicate<CachedBlockPosition>[][][])arrayOfPredicate;
/*    */   }
/*    */   
/*    */   private void validate() {
/* 88 */     List<Character> list = Lists.newArrayList();
/*    */     
/* 90 */     for (Map.Entry<Character, Predicate<CachedBlockPosition>> entry : this.charMap.entrySet()) {
/* 91 */       if (entry.getValue() == null) {
/* 92 */         list.add(entry.getKey());
/*    */       }
/*    */     } 
/*    */     
/* 96 */     if (!list.isEmpty())
/* 97 */       throw new IllegalStateException("Predicates for character(s) " + JOINER.join(list) + " are missing"); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\pattern\BlockPatternBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
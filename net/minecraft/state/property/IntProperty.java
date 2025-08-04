/*    */ package net.minecraft.state.property;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.IntStream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class IntProperty
/*    */   extends Property<Integer>
/*    */ {
/*    */   private final IntImmutableList values;
/*    */   private final int min;
/*    */   private final int max;
/*    */   
/*    */   private IntProperty(String name, int min, int max) {
/* 20 */     super(name, Integer.class);
/* 21 */     if (min < 0)
/* 22 */       throw new IllegalArgumentException("Min value of " + name + " must be 0 or greater"); 
/* 23 */     if (max <= min) {
/* 24 */       throw new IllegalArgumentException("Max value of " + name + " must be greater than min (" + min + ")");
/*    */     }
/* 26 */     this.min = min;
/* 27 */     this.max = max;
/* 28 */     this.values = IntImmutableList.toList(IntStream.range(min, max + 1));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Integer> getValues() {
/* 34 */     return (List<Integer>)this.values;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 39 */     if (this == object) {
/* 40 */       return true;
/*    */     }
/* 42 */     if (object instanceof IntProperty) { IntProperty intProperty = (IntProperty)object; if (super.equals(object)) return this.values.equals(intProperty.values);  }  return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int computeHashCode() {
/* 48 */     return 31 * super.computeHashCode() + this.values.hashCode();
/*    */   }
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
/*    */   public static IntProperty of(String name, int min, int max) {
/* 65 */     return new IntProperty(name, min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Integer> parse(String name) {
/*    */     try {
/* 71 */       int i = Integer.parseInt(name);
/* 72 */       return (i >= this.min && i <= this.max) ? Optional.<Integer>of(Integer.valueOf(i)) : Optional.<Integer>empty();
/* 73 */     } catch (NumberFormatException numberFormatException) {
/* 74 */       return Optional.empty();
/*    */     } 
/*    */   }
/*    */   
/*    */   public String name(Integer integer) {
/* 79 */     return integer.toString();
/*    */   }
/*    */   
/*    */   public int ordinal(Integer integer) {
/* 83 */     return (integer.intValue() <= this.max) ? (integer.intValue() - this.min) : -1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\property\IntProperty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
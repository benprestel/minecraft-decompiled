/*     */ package net.minecraft.loot.entry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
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
/*     */ public abstract class Builder<T extends LeafEntry.Builder<T>>
/*     */   extends LootPoolEntry.Builder<T>
/*     */   implements LootFunctionConsumingBuilder<T>
/*     */ {
/*     */   protected int weight = 1;
/*     */   protected int quality = 0;
/*     */   private final ImmutableList.Builder<LootFunction> functions = ImmutableList.builder();
/*     */   
/*     */   public T apply(LootFunction.Builder builder) {
/* 100 */     this.functions.add(builder.build());
/* 101 */     return getThisBuilder();
/*     */   }
/*     */   
/*     */   protected List<LootFunction> getFunctions() {
/* 105 */     return (List<LootFunction>)this.functions.build();
/*     */   }
/*     */   
/*     */   public T weight(int weight) {
/* 109 */     this.weight = weight;
/* 110 */     return getThisBuilder();
/*     */   }
/*     */   
/*     */   public T quality(int quality) {
/* 114 */     this.quality = quality;
/* 115 */     return getThisBuilder();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LeafEntry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
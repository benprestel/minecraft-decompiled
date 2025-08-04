/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.ListOperation;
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
/*     */ public class Builder
/*     */   extends ConditionalLootFunction.Builder<SetLoreLootFunction.Builder>
/*     */ {
/*     */   private Optional<LootContext.EntityTarget> target = Optional.empty();
/*     */   private final ImmutableList.Builder<Text> lore = ImmutableList.builder();
/*     */   private ListOperation operation = (ListOperation)ListOperation.Append.INSTANCE;
/*     */   
/*     */   public Builder operation(ListOperation operation) {
/*  80 */     this.operation = operation;
/*  81 */     return this;
/*     */   }
/*     */   
/*     */   public Builder target(LootContext.EntityTarget target) {
/*  85 */     this.target = Optional.of(target);
/*  86 */     return this;
/*     */   }
/*     */   
/*     */   public Builder lore(Text lore) {
/*  90 */     this.lore.add(lore);
/*  91 */     return this;
/*     */   }
/*     */   
/*     */   protected Builder getThisBuilder() {
/*  95 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 100 */     return new SetLoreLootFunction(getConditions(), (List<Text>)this.lore.build(), this.operation, this.target);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetLoreLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
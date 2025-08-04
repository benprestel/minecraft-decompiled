/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.List;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.loot.provider.nbt.LootNbtProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends ConditionalLootFunction.Builder<CopyNbtLootFunction.Builder>
/*     */ {
/*     */   private final LootNbtProvider source;
/*     */   private final List<CopyNbtLootFunction.Operation> operations;
/*     */   
/*     */   Builder(LootNbtProvider source) {
/*  96 */     this.operations = Lists.newArrayList(); this.source = source;
/*     */   }
/*     */   
/*     */   public Builder withOperation(String source, String target, CopyNbtLootFunction.Operator operator) {
/*     */     try {
/* 101 */       this.operations.add(new CopyNbtLootFunction.Operation(NbtPathArgumentType.NbtPath.parse(source), NbtPathArgumentType.NbtPath.parse(target), operator));
/*     */     }
/* 103 */     catch (CommandSyntaxException commandSyntaxException) {
/* 104 */       throw new IllegalArgumentException(commandSyntaxException);
/*     */     } 
/*     */     return this;
/*     */   }
/*     */   public Builder withOperation(String source, String target) {
/* 109 */     return withOperation(source, target, CopyNbtLootFunction.Operator.REPLACE);
/*     */   }
/*     */   
/*     */   protected Builder getThisBuilder() {
/* 113 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 118 */     return new CopyNbtLootFunction(getConditions(), this.source, this.operations);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNbtLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
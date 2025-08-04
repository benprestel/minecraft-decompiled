/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Operator
/*     */   implements StringIdentifiable
/*     */ {
/*     */   REPLACE("replace")
/*     */   {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 147 */       targetPath.put(itemNbt, (NbtElement)Iterables.getLast(sourceNbts));
/*     */     }
/*     */   },
/*     */   APPEND("append")
/*     */   {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 153 */       List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtList::new);
/* 154 */       list.forEach(foundNbt -> {
/*     */             if (foundNbt instanceof NbtList) {
/*     */               list.forEach(());
/*     */             }
/*     */           });
/*     */     }
/*     */   },
/*     */   MERGE("merge")
/*     */   {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 164 */       List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtCompound::new);
/* 165 */       list.forEach(foundNbt -> {
/*     */             if (foundNbt instanceof NbtCompound) {
/*     */               list.forEach(());
/*     */             }
/*     */           });
/*     */     }
/*     */   };
/*     */ 
/*     */   
/*     */   public static final Codec<Operator> CODEC;
/*     */   
/*     */   private final String name;
/*     */ 
/*     */   
/*     */   public abstract void merge(NbtElement paramNbtElement, NbtPathArgumentType.NbtPath paramNbtPath, List<NbtElement> paramList) throws CommandSyntaxException;
/*     */ 
/*     */   
/*     */   Operator(String name) {
/* 183 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 188 */     return this.name;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Operator>)StringIdentifiable.createCodec(Operator::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNbtLootFunction$Operator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
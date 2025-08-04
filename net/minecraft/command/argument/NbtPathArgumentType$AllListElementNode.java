/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.AbstractNbtList;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AllListElementNode
/*     */   implements NbtPathArgumentType.PathNode
/*     */ {
/*     */   public static final AllListElementNode INSTANCE = new AllListElementNode();
/*     */   
/*     */   public void get(NbtElement current, List<NbtElement> results) {
/* 167 */     if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 168 */       Iterables.addAll(results, (Iterable)abstractNbtList); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 174 */     if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 175 */       if (abstractNbtList.isEmpty()) {
/* 176 */         NbtElement nbtElement = source.get();
/* 177 */         if (abstractNbtList.addElement(0, nbtElement)) {
/* 178 */           results.add(nbtElement);
/*     */         }
/*     */       } else {
/* 181 */         Iterables.addAll(results, (Iterable)abstractNbtList);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement init() {
/* 188 */     return (NbtElement)new NbtList();
/*     */   }
/*     */ 
/*     */   
/*     */   public int set(NbtElement current, Supplier<NbtElement> source) {
/* 193 */     if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/*     */ 
/*     */       
/* 196 */       int i = abstractNbtList.size();
/* 197 */       if (i == 0) {
/* 198 */         abstractNbtList.addElement(0, source.get());
/* 199 */         return 1;
/*     */       } 
/* 201 */       NbtElement nbtElement = source.get();
/* 202 */       Objects.requireNonNull(nbtElement); int j = i - (int)abstractNbtList.stream().filter(nbtElement::equals).count();
/* 203 */       if (j == 0) {
/* 204 */         return 0;
/*     */       }
/* 206 */       abstractNbtList.clear();
/* 207 */       if (!abstractNbtList.addElement(0, nbtElement)) {
/* 208 */         return 0;
/*     */       }
/* 210 */       for (int k = 1; k < i; k++) {
/* 211 */         abstractNbtList.addElement(k, source.get());
/*     */       }
/*     */       
/* 214 */       return j; }
/*     */     
/*     */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int clear(NbtElement current) {
/* 223 */     if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 224 */       int i = abstractNbtList.size();
/* 225 */       if (i > 0) {
/* 226 */         abstractNbtList.clear();
/* 227 */         return i;
/*     */       }  }
/*     */ 
/*     */     
/* 231 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtPathArgumentType$AllListElementNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
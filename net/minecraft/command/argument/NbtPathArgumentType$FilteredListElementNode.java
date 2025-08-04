/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class FilteredListElementNode
/*     */   implements NbtPathArgumentType.PathNode
/*     */ {
/*     */   private final NbtCompound filter;
/*     */   private final Predicate<NbtElement> predicate;
/*     */   
/*     */   public FilteredListElementNode(NbtCompound filter) {
/* 240 */     this.filter = filter;
/* 241 */     this.predicate = NbtPathArgumentType.getPredicate(filter);
/*     */   }
/*     */ 
/*     */   
/*     */   public void get(NbtElement current, List<NbtElement> results) {
/* 246 */     if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 247 */       Objects.requireNonNull(results); nbtList.stream().filter(this.predicate).forEach(results::add); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 253 */     MutableBoolean mutableBoolean = new MutableBoolean();
/* 254 */     if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 255 */       nbtList.stream().filter(this.predicate).forEach(nbt -> {
/*     */             list.add(nbt);
/*     */             mutableBoolean.setTrue();
/*     */           });
/* 259 */       if (mutableBoolean.isFalse()) {
/* 260 */         NbtCompound nbtCompound = this.filter.copy();
/* 261 */         nbtList.add(nbtCompound);
/* 262 */         results.add(nbtCompound);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement init() {
/* 269 */     return (NbtElement)new NbtList();
/*     */   }
/*     */ 
/*     */   
/*     */   public int set(NbtElement current, Supplier<NbtElement> source) {
/* 274 */     int i = 0;
/* 275 */     if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 276 */       int j = nbtList.size();
/* 277 */       if (j == 0) {
/* 278 */         nbtList.add(source.get());
/* 279 */         i++;
/*     */       } else {
/* 281 */         for (int k = 0; k < j; k++) {
/* 282 */           NbtElement nbtElement = nbtList.method_10534(k);
/* 283 */           if (this.predicate.test(nbtElement)) {
/* 284 */             NbtElement nbtElement2 = source.get();
/* 285 */             if (!nbtElement2.equals(nbtElement) && nbtList.setElement(k, nbtElement2)) {
/* 286 */               i++;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 293 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public int clear(NbtElement current) {
/* 298 */     int i = 0;
/* 299 */     if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 300 */       for (int j = nbtList.size() - 1; j >= 0; j--) {
/* 301 */         if (this.predicate.test(nbtList.method_10534(j))) {
/* 302 */           nbtList.method_10536(j);
/* 303 */           i++;
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 308 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtPathArgumentType$FilteredListElementNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
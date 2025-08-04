/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class FilteredNamedNode
/*     */   implements NbtPathArgumentType.PathNode
/*     */ {
/*     */   private final String name;
/*     */   private final NbtCompound filter;
/*     */   private final Predicate<NbtElement> predicate;
/*     */   
/*     */   public FilteredNamedNode(String name, NbtCompound filter) {
/* 318 */     this.name = name;
/* 319 */     this.filter = filter;
/* 320 */     this.predicate = NbtPathArgumentType.getPredicate(filter);
/*     */   }
/*     */ 
/*     */   
/*     */   public void get(NbtElement current, List<NbtElement> results) {
/* 325 */     if (current instanceof NbtCompound) {
/* 326 */       NbtElement nbtElement = ((NbtCompound)current).get(this.name);
/* 327 */       if (this.predicate.test(nbtElement)) {
/* 328 */         results.add(nbtElement);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 335 */     if (current instanceof NbtCompound) { NbtCompound nbtCompound1, nbtCompound = (NbtCompound)current;
/* 336 */       NbtElement nbtElement = nbtCompound.get(this.name);
/* 337 */       if (nbtElement == null) {
/* 338 */         nbtCompound1 = this.filter.copy();
/* 339 */         nbtCompound.put(this.name, (NbtElement)nbtCompound1);
/* 340 */         results.add(nbtCompound1);
/* 341 */       } else if (this.predicate.test(nbtCompound1)) {
/* 342 */         results.add(nbtCompound1);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement init() {
/* 349 */     return (NbtElement)new NbtCompound();
/*     */   }
/*     */ 
/*     */   
/*     */   public int set(NbtElement current, Supplier<NbtElement> source) {
/* 354 */     if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current;
/* 355 */       NbtElement nbtElement = nbtCompound.get(this.name);
/* 356 */       if (this.predicate.test(nbtElement)) {
/* 357 */         NbtElement nbtElement2 = source.get();
/* 358 */         if (!nbtElement2.equals(nbtElement)) {
/* 359 */           nbtCompound.put(this.name, nbtElement2);
/* 360 */           return 1;
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 365 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int clear(NbtElement current) {
/* 370 */     if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current;
/* 371 */       NbtElement nbtElement = nbtCompound.get(this.name);
/* 372 */       if (this.predicate.test(nbtElement)) {
/* 373 */         nbtCompound.remove(this.name);
/* 374 */         return 1;
/*     */       }  }
/*     */ 
/*     */     
/* 378 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtPathArgumentType$FilteredNamedNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
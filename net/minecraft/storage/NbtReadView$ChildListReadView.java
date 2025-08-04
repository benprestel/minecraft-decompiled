/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.google.common.collect.AbstractIterator;
/*     */ import com.google.common.collect.Streams;
/*     */ import java.util.Iterator;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ChildListReadView
/*     */   implements ReadView.ListReadView
/*     */ {
/*     */   private final ErrorReporter reporter;
/*     */   private final String name;
/*     */   final ReadContext context;
/*     */   private final NbtList list;
/*     */   
/*     */   ChildListReadView(ErrorReporter reporter, String name, ReadContext context, NbtList list) {
/* 247 */     this.reporter = reporter;
/* 248 */     this.name = name;
/* 249 */     this.context = context;
/* 250 */     this.list = list;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 255 */     return this.list.isEmpty();
/*     */   }
/*     */   
/*     */   ErrorReporter createErrorReporter(int index) {
/* 259 */     return this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext(this.name, index));
/*     */   }
/*     */   
/*     */   void reportExpectedTypeAtIndexError(int index, NbtElement element) {
/* 263 */     this.reporter.report(new NbtReadView.ExpectedTypeAtIndexError(this.name, index, NbtCompound.TYPE, element.getNbtType()));
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<ReadView> stream() {
/* 268 */     return Streams.mapWithIndex(this.list.stream(), (element, index) -> {
/*     */           if (element instanceof NbtCompound) {
/*     */             NbtCompound nbtCompound = (NbtCompound)element;
/*     */             return NbtReadView.createReadView(createErrorReporter((int)index), this.context, nbtCompound);
/*     */           } 
/*     */           reportExpectedTypeAtIndexError((int)index, element);
/*     */           return null;
/* 275 */         }).filter(Objects::nonNull);
/*     */   }
/*     */   
/*     */   public Iterator<ReadView> iterator() {
/* 279 */     Iterator<NbtElement> iterator = this.list.iterator();
/* 280 */     return (Iterator<ReadView>)new AbstractIterator<ReadView>(this, iterator) {
/*     */         private int index;
/*     */         
/*     */         @Nullable
/*     */         protected ReadView computeNext() {
/* 285 */           while (this.field_60392.hasNext()) {
/* 286 */             NbtElement nbtElement = this.field_60392.next();
/* 287 */             int i = this.index++;
/* 288 */             if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 289 */               return NbtReadView.createReadView(this.field_60393.createErrorReporter(i), this.field_60393.context, nbtCompound); }
/*     */ 
/*     */             
/* 292 */             this.field_60393.reportExpectedTypeAtIndexError(i, nbtElement);
/*     */           } 
/*     */           
/* 295 */           return (ReadView)endOfData();
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtReadView$ChildListReadView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
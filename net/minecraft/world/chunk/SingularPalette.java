/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SingularPalette<T>
/*     */   implements Palette<T>
/*     */ {
/*     */   private final IndexedIterable<T> idList;
/*     */   @Nullable
/*     */   private T entry;
/*     */   private final PaletteResizeListener<T> listener;
/*     */   
/*     */   public SingularPalette(IndexedIterable<T> idList, PaletteResizeListener<T> listener, List<T> entries) {
/*  22 */     this.idList = idList;
/*  23 */     this.listener = listener;
/*  24 */     if (entries.size() > 0) {
/*  25 */       Validate.isTrue((entries.size() <= 1), "Can't initialize SingleValuePalette with %d values.", entries.size());
/*  26 */       this.entry = entries.get(0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <A> Palette<A> create(int bitSize, IndexedIterable<A> idList, PaletteResizeListener<A> listener, List<A> entries) {
/*  36 */     return new SingularPalette<>(idList, listener, entries);
/*     */   }
/*     */ 
/*     */   
/*     */   public int index(T object) {
/*  41 */     if (this.entry == null || this.entry == object) {
/*     */ 
/*     */       
/*  44 */       this.entry = object;
/*  45 */       return 0;
/*     */     } 
/*     */     return this.listener.onResize(1, object);
/*     */   }
/*     */   
/*     */   public boolean hasAny(Predicate<T> predicate) {
/*  51 */     if (this.entry == null) {
/*  52 */       throw new IllegalStateException("Use of an uninitialized palette");
/*     */     }
/*  54 */     return predicate.test(this.entry);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T get(int id) {
/*  60 */     if (this.entry == null || id != 0)
/*     */     {
/*     */       
/*  63 */       throw new IllegalStateException("Missing Palette entry for id " + id + ".");
/*     */     }
/*     */     return this.entry;
/*     */   }
/*     */   
/*     */   public void readPacket(PacketByteBuf buf) {
/*  69 */     this.entry = (T)this.idList.getOrThrow(buf.readVarInt());
/*     */   }
/*     */ 
/*     */   
/*     */   public void writePacket(PacketByteBuf buf) {
/*  74 */     if (this.entry == null) {
/*  75 */       throw new IllegalStateException("Use of an uninitialized palette");
/*     */     }
/*  77 */     buf.writeVarInt(this.idList.getRawId(this.entry));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPacketSize() {
/*  83 */     if (this.entry == null) {
/*  84 */       throw new IllegalStateException("Use of an uninitialized palette");
/*     */     }
/*  86 */     return VarInts.getSizeInBytes(this.idList.getRawId(this.entry));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSize() {
/*  92 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public Palette<T> copy(PaletteResizeListener<T> resizeListener) {
/*  97 */     if (this.entry == null) {
/*  98 */       throw new IllegalStateException("Use of an uninitialized palette");
/*     */     }
/* 100 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\SingularPalette.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
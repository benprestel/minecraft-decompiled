/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.util.collection.IndexedIterable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IdListPalette<T>
/*    */   implements Palette<T>
/*    */ {
/*    */   private final IndexedIterable<T> idList;
/*    */   
/*    */   public IdListPalette(IndexedIterable<T> idList) {
/* 16 */     this.idList = idList;
/*    */   }
/*    */   
/*    */   public static <A> Palette<A> create(int bits, IndexedIterable<A> idList, PaletteResizeListener<A> listener, List<A> list) {
/* 20 */     return new IdListPalette<>(idList);
/*    */   }
/*    */ 
/*    */   
/*    */   public int index(T object) {
/* 25 */     int i = this.idList.getRawId(object);
/* 26 */     return (i == -1) ? 0 : i;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasAny(Predicate<T> predicate) {
/* 31 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public T get(int id) {
/* 36 */     T object = (T)this.idList.get(id);
/* 37 */     if (object == null) {
/* 38 */       throw new EntryMissingException(id);
/*    */     }
/* 40 */     return object;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void readPacket(PacketByteBuf buf) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void writePacket(PacketByteBuf buf) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPacketSize() {
/* 54 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSize() {
/* 59 */     return this.idList.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public Palette<T> copy(PaletteResizeListener<T> resizeListener) {
/* 64 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\IdListPalette.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
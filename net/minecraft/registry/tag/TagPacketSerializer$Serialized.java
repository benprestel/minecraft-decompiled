/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.Map;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Serialized
/*    */ {
/*    */   public static final Serialized NONE = new Serialized(Map.of());
/*    */   final Map<Identifier, IntList> contents;
/*    */   
/*    */   Serialized(Map<Identifier, IntList> contents) {
/* 78 */     this.contents = contents;
/*    */   }
/*    */   
/*    */   public void writeBuf(PacketByteBuf buf) {
/* 82 */     buf.writeMap(this.contents, PacketByteBuf::writeIdentifier, PacketByteBuf::writeIntList);
/*    */   }
/*    */   
/*    */   public static Serialized fromBuf(PacketByteBuf buf) {
/* 86 */     return new Serialized(buf.readMap(PacketByteBuf::readIdentifier, PacketByteBuf::readIntList));
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 90 */     return this.contents.isEmpty();
/*    */   }
/*    */   
/*    */   public int size() {
/* 94 */     return this.contents.size();
/*    */   }
/*    */   
/*    */   public <T> TagGroupLoader.RegistryTags<T> toRegistryTags(Registry<T> registry) {
/* 98 */     return TagPacketSerializer.toRegistryTags(registry, this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagPacketSerializer$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
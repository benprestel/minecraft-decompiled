/*    */ package net.minecraft.entity.data;
/*    */ 
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public interface TrackedDataHandler<T> {
/*    */   PacketCodec<? super RegistryByteBuf, T> codec();
/*    */   
/*    */   default TrackedData<T> create(int id) {
/* 10 */     return new TrackedData<>(id, this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   T copy(T paramT);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <T> TrackedDataHandler<T> create(PacketCodec<? super RegistryByteBuf, T> codec) {
/* 22 */     return () -> packetCodec; } public static interface ImmutableHandler<T> extends TrackedDataHandler<T> { default T copy(T object) { return object; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\TrackedDataHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
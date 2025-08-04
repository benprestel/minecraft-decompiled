/*    */ package net.minecraft.component;
/*    */ 
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements PacketCodec<RegistryByteBuf, Component<?>>
/*    */ {
/*    */   public Component<?> decode(RegistryByteBuf registryByteBuf) {
/* 13 */     ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/* 14 */     return read(registryByteBuf, componentType);
/*    */   }
/*    */   
/*    */   private static <T> Component<T> read(RegistryByteBuf buf, ComponentType<T> type) {
/* 18 */     return new Component<>(type, (T)type.getPacketCodec().decode(buf));
/*    */   }
/*    */   
/*    */   public void encode(RegistryByteBuf registryByteBuf, Component<?> component) {
/* 22 */     write(registryByteBuf, component);
/*    */   }
/*    */   
/*    */   private static <T> void write(RegistryByteBuf buf, Component<T> component) {
/* 26 */     ComponentType.PACKET_CODEC.encode(buf, component.type());
/* 27 */     component.type().getPacketCodec().encode(buf, component.value());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\Component$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
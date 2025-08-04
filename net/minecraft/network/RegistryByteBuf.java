/*    */ package net.minecraft.network;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RegistryByteBuf
/*    */   extends PacketByteBuf
/*    */ {
/*    */   private final DynamicRegistryManager registryManager;
/*    */   
/*    */   public RegistryByteBuf(ByteBuf buf, DynamicRegistryManager registryManager) {
/* 16 */     super(buf);
/* 17 */     this.registryManager = registryManager;
/*    */   }
/*    */   
/*    */   public DynamicRegistryManager getRegistryManager() {
/* 21 */     return this.registryManager;
/*    */   }
/*    */   
/*    */   public static Function<ByteBuf, RegistryByteBuf> makeFactory(DynamicRegistryManager registryManager) {
/* 25 */     return buf -> new RegistryByteBuf(buf, dynamicRegistryManager);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\RegistryByteBuf.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
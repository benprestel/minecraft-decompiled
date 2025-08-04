/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public interface ServerPlayerConfigurationTask {
/*    */   void sendPacket(Consumer<Packet<?>> paramConsumer);
/*    */   
/*    */   Key getKey();
/*    */   
/*    */   public static final class Key extends Record {
/*    */     public String toString() {
/* 13 */       return this.id;
/*    */     }
/*    */     
/*    */     private final String id;
/*    */     
/*    */     public Key(String string) {
/*    */       this.id = string;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ServerPlayerConfigurationTask$Key;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/network/ServerPlayerConfigurationTask$Key;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ServerPlayerConfigurationTask$Key;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/network/ServerPlayerConfigurationTask$Key;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String id() {
/*    */       return this.id;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayerConfigurationTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
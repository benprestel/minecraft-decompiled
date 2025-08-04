/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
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
/*    */ public final class Goal
/*    */   extends Record
/*    */ {
/*    */   private final int priority;
/*    */   private final boolean isRunning;
/*    */   private final String name;
/*    */   
/*    */   public Goal(PacketByteBuf buf) {
/* 32 */     this(buf.readInt(), buf.readBoolean(), buf.readString(255));
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 36 */     buf.writeInt(this.priority);
/* 37 */     buf.writeBoolean(this.isRunning);
/* 38 */     buf.writeString(this.name);
/*    */   }
/*    */   
/*    */   public Goal(int i, boolean bl, String string) {
/*    */     this.priority = i;
/*    */     this.isRunning = bl;
/*    */     this.name = string;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGoalSelectorCustomPayload$Goal;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int priority() {
/*    */     return this.priority;
/*    */   }
/*    */   
/*    */   public boolean isRunning() {
/*    */     return this.isRunning;
/*    */   }
/*    */   
/*    */   public String name() {
/*    */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugGoalSelectorCustomPayload$Goal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.util.Hand;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class InteractHandler
/*     */   implements PlayerInteractEntityC2SPacket.InteractTypeHandler
/*     */ {
/*     */   private final Hand hand;
/*     */   
/*     */   InteractHandler(Hand hand) {
/* 138 */     this.hand = hand;
/*     */   }
/*     */   
/*     */   private InteractHandler(PacketByteBuf buf) {
/* 142 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public PlayerInteractEntityC2SPacket.InteractType getType() {
/* 147 */     return PlayerInteractEntityC2SPacket.InteractType.INTERACT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(PlayerInteractEntityC2SPacket.Handler handler) {
/* 152 */     handler.interact(this.hand);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(PacketByteBuf buf) {
/* 157 */     buf.writeEnumConstant((Enum)this.hand);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractEntityC2SPacket$InteractHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
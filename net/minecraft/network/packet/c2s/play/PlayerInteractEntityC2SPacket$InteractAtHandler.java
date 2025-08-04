/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class InteractAtHandler
/*     */   implements PlayerInteractEntityC2SPacket.InteractTypeHandler
/*     */ {
/*     */   private final Hand hand;
/*     */   private final Vec3d pos;
/*     */   
/*     */   InteractAtHandler(Hand hand, Vec3d pos) {
/* 106 */     this.hand = hand;
/* 107 */     this.pos = pos;
/*     */   }
/*     */   
/*     */   private InteractAtHandler(PacketByteBuf buf) {
/* 111 */     this.pos = new Vec3d(buf.readFloat(), buf.readFloat(), buf.readFloat());
/* 112 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public PlayerInteractEntityC2SPacket.InteractType getType() {
/* 117 */     return PlayerInteractEntityC2SPacket.InteractType.INTERACT_AT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(PlayerInteractEntityC2SPacket.Handler handler) {
/* 122 */     handler.interactAt(this.hand, this.pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(PacketByteBuf buf) {
/* 127 */     buf.writeFloat((float)this.pos.x);
/* 128 */     buf.writeFloat((float)this.pos.y);
/* 129 */     buf.writeFloat((float)this.pos.z);
/* 130 */     buf.writeEnumConstant((Enum)this.hand);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractEntityC2SPacket$InteractAtHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
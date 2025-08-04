/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PlayerInteractEntityC2SPacket implements Packet<ServerPlayPacketListener> {
/*     */   public static final PacketCodec<PacketByteBuf, PlayerInteractEntityC2SPacket> CODEC = Packet.createCodec(PlayerInteractEntityC2SPacket::write, PlayerInteractEntityC2SPacket::new);
/*     */   private final int entityId;
/*     */   private final InteractTypeHandler type;
/*     */   private final boolean playerSneaking;
/*     */   
/*     */   static final InteractTypeHandler ATTACK = new InteractTypeHandler() {
/*     */       public PlayerInteractEntityC2SPacket.InteractType getType() {
/*  26 */         return PlayerInteractEntityC2SPacket.InteractType.ATTACK;
/*     */       }
/*     */ 
/*     */       
/*     */       public void handle(PlayerInteractEntityC2SPacket.Handler handler) {
/*  31 */         handler.attack();
/*     */       }
/*     */ 
/*     */       
/*     */       public void write(PacketByteBuf buf) {}
/*     */     };
/*     */ 
/*     */   
/*     */   private PlayerInteractEntityC2SPacket(int entityId, boolean playerSneaking, InteractTypeHandler type) {
/*  40 */     this.entityId = entityId;
/*  41 */     this.type = type;
/*  42 */     this.playerSneaking = playerSneaking;
/*     */   }
/*     */   
/*     */   public static PlayerInteractEntityC2SPacket attack(Entity entity, boolean playerSneaking) {
/*  46 */     return new PlayerInteractEntityC2SPacket(entity.getId(), playerSneaking, ATTACK);
/*     */   }
/*     */   
/*     */   public static PlayerInteractEntityC2SPacket interact(Entity entity, boolean playerSneaking, Hand hand) {
/*  50 */     return new PlayerInteractEntityC2SPacket(entity.getId(), playerSneaking, new InteractHandler(hand));
/*     */   }
/*     */   
/*     */   public static PlayerInteractEntityC2SPacket interactAt(Entity entity, boolean playerSneaking, Hand hand, Vec3d pos) {
/*  54 */     return new PlayerInteractEntityC2SPacket(entity.getId(), playerSneaking, new InteractAtHandler(hand, pos));
/*     */   }
/*     */   
/*     */   private PlayerInteractEntityC2SPacket(PacketByteBuf buf) {
/*  58 */     this.entityId = buf.readVarInt();
/*  59 */     InteractType interactType = (InteractType)buf.readEnumConstant(InteractType.class);
/*  60 */     this.type = interactType.handlerGetter.apply(buf);
/*  61 */     this.playerSneaking = buf.readBoolean();
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/*  65 */     buf.writeVarInt(this.entityId);
/*  66 */     buf.writeEnumConstant(this.type.getType());
/*  67 */     this.type.write(buf);
/*  68 */     buf.writeBoolean(this.playerSneaking);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<PlayerInteractEntityC2SPacket> getPacketType() {
/*  73 */     return PlayPackets.INTERACT;
/*     */   }
/*     */   
/*     */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/*  77 */     serverPlayPacketListener.onPlayerInteractEntity(this);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getEntity(ServerWorld world) {
/*  82 */     return world.getEntityOrDragonPart(this.entityId);
/*     */   }
/*     */   
/*     */   public boolean isPlayerSneaking() {
/*  86 */     return this.playerSneaking;
/*     */   }
/*     */   
/*     */   public void handle(Handler handler) {
/*  90 */     this.type.handle(handler);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class InteractAtHandler
/*     */     implements InteractTypeHandler
/*     */   {
/*     */     private final Hand hand;
/*     */ 
/*     */     
/*     */     private final Vec3d pos;
/*     */ 
/*     */ 
/*     */     
/*     */     InteractAtHandler(Hand hand, Vec3d pos) {
/* 106 */       this.hand = hand;
/* 107 */       this.pos = pos;
/*     */     }
/*     */     
/*     */     private InteractAtHandler(PacketByteBuf buf) {
/* 111 */       this.pos = new Vec3d(buf.readFloat(), buf.readFloat(), buf.readFloat());
/* 112 */       this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*     */     }
/*     */ 
/*     */     
/*     */     public PlayerInteractEntityC2SPacket.InteractType getType() {
/* 117 */       return PlayerInteractEntityC2SPacket.InteractType.INTERACT_AT;
/*     */     }
/*     */ 
/*     */     
/*     */     public void handle(PlayerInteractEntityC2SPacket.Handler handler) {
/* 122 */       handler.interactAt(this.hand, this.pos);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/* 127 */       buf.writeFloat((float)this.pos.x);
/* 128 */       buf.writeFloat((float)this.pos.y);
/* 129 */       buf.writeFloat((float)this.pos.z);
/* 130 */       buf.writeEnumConstant((Enum)this.hand);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class InteractHandler implements InteractTypeHandler {
/*     */     private final Hand hand;
/*     */     
/*     */     InteractHandler(Hand hand) {
/* 138 */       this.hand = hand;
/*     */     }
/*     */     
/*     */     private InteractHandler(PacketByteBuf buf) {
/* 142 */       this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*     */     }
/*     */ 
/*     */     
/*     */     public PlayerInteractEntityC2SPacket.InteractType getType() {
/* 147 */       return PlayerInteractEntityC2SPacket.InteractType.INTERACT;
/*     */     }
/*     */ 
/*     */     
/*     */     public void handle(PlayerInteractEntityC2SPacket.Handler handler) {
/* 152 */       handler.interact(this.hand);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/* 157 */       buf.writeEnumConstant((Enum)this.hand);
/*     */     }
/*     */   }
/*     */   
/*     */   private enum InteractType
/*     */   {
/* 163 */     INTERACT((String)InteractHandler::new), ATTACK((String)(buf -> PlayerInteractEntityC2SPacket.ATTACK)), INTERACT_AT((String)InteractAtHandler::new);
/*     */     
/*     */     final Function<PacketByteBuf, PlayerInteractEntityC2SPacket.InteractTypeHandler> handlerGetter;
/*     */ 
/*     */     
/*     */     InteractType(Function<PacketByteBuf, PlayerInteractEntityC2SPacket.InteractTypeHandler> handlerGetter) {
/* 169 */       this.handlerGetter = handlerGetter;
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface InteractTypeHandler {
/*     */     PlayerInteractEntityC2SPacket.InteractType getType();
/*     */     
/*     */     void handle(PlayerInteractEntityC2SPacket.Handler param1Handler);
/*     */     
/*     */     void write(PacketByteBuf param1PacketByteBuf);
/*     */   }
/*     */   
/*     */   public static interface Handler {
/*     */     void interact(Hand param1Hand);
/*     */     
/*     */     void interactAt(Hand param1Hand, Vec3d param1Vec3d);
/*     */     
/*     */     void attack();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractEntityC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
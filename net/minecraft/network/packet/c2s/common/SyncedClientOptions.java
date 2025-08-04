/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.message.ChatVisibility;
/*    */ import net.minecraft.particle.ParticlesMode;
/*    */ import net.minecraft.util.Arm;
/*    */ 
/*    */ public final class SyncedClientOptions
/*    */   extends Record {
/*    */   private final String language;
/*    */   private final int viewDistance;
/*    */   private final ChatVisibility chatVisibility;
/*    */   private final boolean chatColorsEnabled;
/*    */   private final int playerModelParts;
/*    */   private final Arm mainArm;
/*    */   private final boolean filtersText;
/*    */   private final boolean allowsServerListing;
/*    */   private final ParticlesMode particleStatus;
/*    */   public static final int MAX_LANGUAGE_CODE_LENGTH = 16;
/*    */   
/*    */   public SyncedClientOptions(PacketByteBuf buf) {
/* 23 */     this(buf
/* 24 */         .readString(16), buf
/* 25 */         .readByte(), (ChatVisibility)buf
/* 26 */         .readEnumConstant(ChatVisibility.class), buf
/* 27 */         .readBoolean(), buf
/* 28 */         .readUnsignedByte(), (Arm)buf
/* 29 */         .readEnumConstant(Arm.class), buf
/* 30 */         .readBoolean(), buf
/* 31 */         .readBoolean(), (ParticlesMode)buf
/* 32 */         .readEnumConstant(ParticlesMode.class));
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 37 */     buf.writeString(this.language);
/* 38 */     buf.writeByte(this.viewDistance);
/* 39 */     buf.writeEnumConstant((Enum)this.chatVisibility);
/* 40 */     buf.writeBoolean(this.chatColorsEnabled);
/* 41 */     buf.writeByte(this.playerModelParts);
/* 42 */     buf.writeEnumConstant((Enum)this.mainArm);
/* 43 */     buf.writeBoolean(this.filtersText);
/* 44 */     buf.writeBoolean(this.allowsServerListing);
/* 45 */     buf.writeEnumConstant((Enum)this.particleStatus); }
/*    */   public SyncedClientOptions(String string, int i, ChatVisibility chatVisibility, boolean bl, int j, Arm arm, boolean bl2, boolean bl3, ParticlesMode particlesMode) { this.language = string; this.viewDistance = i; this.chatVisibility = chatVisibility; this.chatColorsEnabled = bl; this.playerModelParts = j; this.mainArm = arm;
/*    */     this.filtersText = bl2;
/*    */     this.allowsServerListing = bl3;
/* 49 */     this.particleStatus = particlesMode; } public static SyncedClientOptions createDefault() { return new SyncedClientOptions("en_us", 2, ChatVisibility.FULL, true, 0, PlayerEntity.DEFAULT_MAIN_ARM, false, false, ParticlesMode.ALL); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/common/SyncedClientOptions;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String language() {
/*    */     return this.language;
/*    */   }
/*    */   
/*    */   public int viewDistance() {
/*    */     return this.viewDistance;
/*    */   }
/*    */   
/*    */   public ChatVisibility chatVisibility() {
/*    */     return this.chatVisibility;
/*    */   }
/*    */   
/*    */   public boolean chatColorsEnabled() {
/*    */     return this.chatColorsEnabled;
/*    */   }
/*    */   
/*    */   public int playerModelParts() {
/*    */     return this.playerModelParts;
/*    */   }
/*    */   
/*    */   public Arm mainArm() {
/*    */     return this.mainArm;
/*    */   }
/*    */   
/*    */   public boolean filtersText() {
/*    */     return this.filtersText;
/*    */   }
/*    */   
/*    */   public boolean allowsServerListing() {
/*    */     return this.allowsServerListing;
/*    */   }
/*    */   
/*    */   public ParticlesMode particleStatus() {
/*    */     return this.particleStatus;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\SyncedClientOptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
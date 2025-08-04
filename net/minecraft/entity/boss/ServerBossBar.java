/*     */ package net.minecraft.entity.boss;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class ServerBossBar
/*     */   extends BossBar {
/*     */   private final Set<ServerPlayerEntity> players;
/*     */   
/*     */   public ServerBossBar(Text displayName, BossBar.Color color, BossBar.Style style) {
/*  21 */     super(MathHelper.randomUuid(), displayName, color, style); this.players = Sets.newHashSet(); this.unmodifiablePlayers = Collections.unmodifiableSet(this.players); this.visible = true;
/*     */   }
/*     */   private final Set<ServerPlayerEntity> unmodifiablePlayers; private boolean visible;
/*     */   
/*     */   public void setPercent(float percent) {
/*  26 */     if (percent != this.percent) {
/*  27 */       super.setPercent(percent);
/*  28 */       sendPacket(BossBarS2CPacket::updateProgress);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(BossBar.Color color) {
/*  34 */     if (color != this.color) {
/*  35 */       super.setColor(color);
/*  36 */       sendPacket(BossBarS2CPacket::updateStyle);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStyle(BossBar.Style style) {
/*  42 */     if (style != this.style) {
/*  43 */       super.setStyle(style);
/*  44 */       sendPacket(BossBarS2CPacket::updateStyle);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BossBar setDarkenSky(boolean darkenSky) {
/*  50 */     if (darkenSky != this.darkenSky) {
/*  51 */       super.setDarkenSky(darkenSky);
/*  52 */       sendPacket(BossBarS2CPacket::updateProperties);
/*     */     } 
/*     */     
/*  55 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BossBar setDragonMusic(boolean dragonMusic) {
/*  60 */     if (dragonMusic != this.dragonMusic) {
/*  61 */       super.setDragonMusic(dragonMusic);
/*  62 */       sendPacket(BossBarS2CPacket::updateProperties);
/*     */     } 
/*     */     
/*  65 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BossBar setThickenFog(boolean thickenFog) {
/*  70 */     if (thickenFog != this.thickenFog) {
/*  71 */       super.setThickenFog(thickenFog);
/*  72 */       sendPacket(BossBarS2CPacket::updateProperties);
/*     */     } 
/*     */     
/*  75 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(Text name) {
/*  80 */     if (!Objects.equal(name, this.name)) {
/*  81 */       super.setName(name);
/*  82 */       sendPacket(BossBarS2CPacket::updateName);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendPacket(Function<BossBar, BossBarS2CPacket> bossBarToPacketFunction) {
/*  87 */     if (this.visible) {
/*  88 */       BossBarS2CPacket bossBarS2CPacket = bossBarToPacketFunction.apply(this);
/*     */       
/*  90 */       for (ServerPlayerEntity serverPlayerEntity : this.players) {
/*  91 */         serverPlayerEntity.networkHandler.sendPacket((Packet)bossBarS2CPacket);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addPlayer(ServerPlayerEntity player) {
/*  97 */     if (this.players.add(player) && this.visible) {
/*  98 */       player.networkHandler.sendPacket((Packet)BossBarS2CPacket.add(this));
/*     */     }
/*     */   }
/*     */   
/*     */   public void removePlayer(ServerPlayerEntity player) {
/* 103 */     if (this.players.remove(player) && this.visible) {
/* 104 */       player.networkHandler.sendPacket((Packet)BossBarS2CPacket.remove(getUuid()));
/*     */     }
/*     */   }
/*     */   
/*     */   public void clearPlayers() {
/* 109 */     if (!this.players.isEmpty()) {
/* 110 */       for (ServerPlayerEntity serverPlayerEntity : Lists.newArrayList(this.players)) {
/* 111 */         removePlayer(serverPlayerEntity);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isVisible() {
/* 117 */     return this.visible;
/*     */   }
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 121 */     if (visible != this.visible) {
/* 122 */       this.visible = visible;
/*     */       
/* 124 */       for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 125 */         serverPlayerEntity.networkHandler.sendPacket(visible ? (Packet)BossBarS2CPacket.add(this) : (Packet)BossBarS2CPacket.remove(getUuid()));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Collection<ServerPlayerEntity> getPlayers() {
/* 131 */     return this.unmodifiablePlayers;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\ServerBossBar.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
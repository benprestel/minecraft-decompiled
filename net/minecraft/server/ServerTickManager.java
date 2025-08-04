/*     */ package net.minecraft.server;
/*     */ 
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.TickStepS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UpdateTickRateS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.world.tick.TickManager;
/*     */ 
/*     */ public class ServerTickManager
/*     */   extends TickManager
/*     */ {
/*     */   private long sprintTicks;
/*     */   private long sprintStartTime;
/*     */   private long sprintTime;
/*     */   
/*     */   public ServerTickManager(MinecraftServer server) {
/*  19 */     this.sprintTicks = 0L; this.sprintStartTime = 0L; this.sprintTime = 0L; this.scheduledSprintTicks = 0L; this.wasFrozen = false; this.server = server;
/*     */   }
/*     */   private long scheduledSprintTicks; private boolean wasFrozen; private final MinecraftServer server;
/*     */   public boolean isSprinting() {
/*  23 */     return (this.scheduledSprintTicks > 0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFrozen(boolean frozen) {
/*  28 */     super.setFrozen(frozen);
/*  29 */     sendUpdateTickRatePacket();
/*     */   }
/*     */   
/*     */   private void sendUpdateTickRatePacket() {
/*  33 */     this.server.getPlayerManager().sendToAll((Packet<?>)UpdateTickRateS2CPacket.create(this));
/*     */   }
/*     */   
/*     */   private void sendStepPacket() {
/*  37 */     this.server.getPlayerManager().sendToAll((Packet<?>)TickStepS2CPacket.create(this));
/*     */   }
/*     */   
/*     */   public boolean step(int ticks) {
/*  41 */     if (!isFrozen()) {
/*  42 */       return false;
/*     */     }
/*  44 */     this.stepTicks = ticks;
/*  45 */     sendStepPacket();
/*  46 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean stopStepping() {
/*  51 */     if (this.stepTicks > 0) {
/*  52 */       this.stepTicks = 0;
/*  53 */       sendStepPacket();
/*  54 */       return true;
/*     */     } 
/*  56 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean stopSprinting() {
/*  61 */     if (this.sprintTicks > 0L) {
/*  62 */       finishSprinting();
/*  63 */       return true;
/*     */     } 
/*  65 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startSprint(int ticks) {
/*  70 */     boolean bl = (this.sprintTicks > 0L);
/*  71 */     this.sprintTime = 0L;
/*  72 */     this.scheduledSprintTicks = ticks;
/*  73 */     this.sprintTicks = ticks;
/*  74 */     this.wasFrozen = isFrozen();
/*  75 */     setFrozen(false);
/*  76 */     return bl;
/*     */   }
/*     */   
/*     */   private void finishSprinting() {
/*  80 */     long l = this.scheduledSprintTicks - this.sprintTicks;
/*  81 */     double d = Math.max(1.0D, this.sprintTime) / TimeHelper.MILLI_IN_NANOS;
/*  82 */     int i = (int)((TimeHelper.SECOND_IN_MILLIS * l) / d);
/*  83 */     String string = String.format("%.2f", new Object[] { Double.valueOf((l == 0L) ? getMillisPerTick() : (d / l)) });
/*  84 */     this.scheduledSprintTicks = 0L;
/*  85 */     this.sprintTime = 0L;
/*  86 */     this.server.getCommandSource().sendFeedback(() -> Text.translatable("commands.tick.sprint.report", new Object[] { Integer.valueOf(i), string }), true);
/*  87 */     this.sprintTicks = 0L;
/*  88 */     setFrozen(this.wasFrozen);
/*  89 */     this.server.updateAutosaveTicks();
/*     */   }
/*     */   
/*     */   public boolean sprint() {
/*  93 */     if (!this.shouldTick)
/*  94 */       return false; 
/*  95 */     if (this.sprintTicks > 0L) {
/*  96 */       this.sprintStartTime = System.nanoTime();
/*  97 */       this.sprintTicks--;
/*  98 */       return true;
/*     */     } 
/* 100 */     finishSprinting();
/* 101 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateSprintTime() {
/* 106 */     this.sprintTime += System.nanoTime() - this.sprintStartTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTickRate(float tickRate) {
/* 111 */     super.setTickRate(tickRate);
/* 112 */     this.server.updateAutosaveTicks();
/* 113 */     sendUpdateTickRatePacket();
/*     */   }
/*     */   
/*     */   public void sendPackets(ServerPlayerEntity player) {
/* 117 */     player.networkHandler.sendPacket((Packet)UpdateTickRateS2CPacket.create(this));
/* 118 */     player.networkHandler.sendPacket((Packet)TickStepS2CPacket.create(this));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerTickManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public class ChunkTicket {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.TICKET_TYPE.getCodec().fieldOf("type").forGetter(ChunkTicket::getType), (App)Codecs.NON_NEGATIVE_INT.fieldOf("level").forGetter(ChunkTicket::getLevel), (App)Codec.LONG.optionalFieldOf("ticks_left", Long.valueOf(0L)).forGetter(())).apply((Applicative)instance, ChunkTicket::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ChunkTicket> CODEC;
/*    */   
/*    */   private final ChunkTicketType type;
/*    */   
/*    */   private final int level;
/*    */   private long ticksLeft;
/*    */   
/*    */   public ChunkTicket(ChunkTicketType type, int level) {
/* 27 */     this(type, level, type.expiryTicks());
/*    */   }
/*    */   
/*    */   private ChunkTicket(ChunkTicketType type, int level, long ticksLeft) {
/* 31 */     this.type = type;
/* 32 */     this.level = level;
/* 33 */     this.ticksLeft = ticksLeft;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 37 */     return this.type.canExpire() ? ("Ticket[" + 
/*    */       
/* 39 */       Util.registryValueToString(Registries.TICKET_TYPE, this.type) + " " + this.level + "] with " + this.ticksLeft + " ticks left ( out of" + this.type.expiryTicks() + ")") : ("Ticket[" + 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       Util.registryValueToString(Registries.TICKET_TYPE, this.type) + " " + this.level + "] with no timeout");
/*    */   }
/*    */   
/*    */   public ChunkTicketType getType() {
/* 51 */     return this.type;
/*    */   }
/*    */   
/*    */   public int getLevel() {
/* 55 */     return this.level;
/*    */   }
/*    */   
/*    */   public void refreshExpiry() {
/* 59 */     this.ticksLeft = this.type.expiryTicks();
/*    */   }
/*    */   
/*    */   public void tick() {
/* 63 */     if (this.type.canExpire()) {
/* 64 */       this.ticksLeft--;
/*    */     }
/*    */   }
/*    */   
/*    */   public boolean isExpired() {
/* 69 */     return (this.type.canExpire() && this.ticksLeft < 0L);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkTicket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
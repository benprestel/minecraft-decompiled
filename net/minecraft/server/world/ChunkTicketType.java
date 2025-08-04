/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ 
/*    */ public final class ChunkTicketType
/*    */   extends Record
/*    */ {
/*    */   private final long expiryTicks;
/*    */   private final boolean persist;
/*    */   private final Use use;
/*    */   public static final long NO_EXPIRATION = 0L;
/*    */   public static final ChunkTicketType START = register("start", 0L, false, Use.LOADING_AND_SIMULATION);
/*    */   public static final ChunkTicketType DRAGON = register("dragon", 0L, false, Use.LOADING_AND_SIMULATION);
/*    */   public static final ChunkTicketType PLAYER_LOADING = register("player_loading", 0L, false, Use.LOADING);
/*    */   public static final ChunkTicketType PLAYER_SIMULATION = register("player_simulation", 0L, false, Use.SIMULATION);
/*    */   public static final ChunkTicketType FORCED = register("forced", 0L, true, Use.LOADING_AND_SIMULATION);
/*    */   public static final ChunkTicketType PORTAL = register("portal", 300L, true, Use.LOADING_AND_SIMULATION);
/*    */   public static final ChunkTicketType ENDER_PEARL = register("ender_pearl", 40L, false, Use.LOADING_AND_SIMULATION);
/*    */   public static final ChunkTicketType UNKNOWN = register("unknown", 1L, false, Use.LOADING);
/*    */   
/*    */   public ChunkTicketType(long l, boolean bl, Use use) {
/*    */     this.expiryTicks = l;
/*    */     this.persist = bl;
/*    */     this.use = use;
/*    */   }
/*    */   
/*    */   private static ChunkTicketType register(String id, long expiryTicks, boolean persist, Use use) {
/* 30 */     return (ChunkTicketType)Registry.register(Registries.TICKET_TYPE, id, new ChunkTicketType(expiryTicks, persist, use));
/*    */   }
/*    */   
/*    */   public boolean isForLoading() {
/* 34 */     return (this.use == Use.LOADING || this.use == Use.LOADING_AND_SIMULATION);
/*    */   }
/*    */   
/*    */   public boolean isForSimulation() {
/* 38 */     return (this.use == Use.SIMULATION || this.use == Use.LOADING_AND_SIMULATION);
/*    */   }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/world/ChunkTicketType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/world/ChunkTicketType; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/world/ChunkTicketType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/world/ChunkTicketType; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/world/ChunkTicketType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/world/ChunkTicketType;
/* 42 */     //   0	8	1	object	Ljava/lang/Object; } public long expiryTicks() { return this.expiryTicks; } public boolean persist() { return this.persist; } public boolean canExpire() { return (this.expiryTicks != 0L); } public Use use() { return this.use; } public enum Use { LOADING, SIMULATION, LOADING_AND_SIMULATION; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkTicketType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
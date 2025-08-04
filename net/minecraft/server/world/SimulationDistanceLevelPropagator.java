/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public class SimulationDistanceLevelPropagator extends ChunkPosDistanceLevelPropagator {
/*    */   public static final int field_44858 = 33;
/*    */   protected final Long2ByteMap levels;
/*    */   private final ChunkTicketManager ticketManager;
/*    */   
/*    */   public SimulationDistanceLevelPropagator(ChunkTicketManager ticketManager) {
/* 13 */     super(34, 16, 256); this.levels = (Long2ByteMap)new Long2ByteOpenHashMap();
/* 14 */     this.ticketManager = ticketManager;
/* 15 */     ticketManager.setSimulationLevelUpdater(this::updateLevel);
/* 16 */     this.levels.defaultReturnValue((byte)33);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getInitialLevel(long id) {
/* 21 */     return this.ticketManager.getLevel(id, true);
/*    */   }
/*    */   
/*    */   public int getLevel(ChunkPos pos) {
/* 25 */     return getLevel(pos.toLong());
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getLevel(long id) {
/* 30 */     return this.levels.get(id);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void setLevel(long id, int level) {
/* 35 */     if (level >= 33) {
/* 36 */       this.levels.remove(id);
/*    */     } else {
/* 38 */       this.levels.put(id, (byte)level);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void updateLevels() {
/* 43 */     applyPendingUpdates(2147483647);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\SimulationDistanceLevelPropagator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
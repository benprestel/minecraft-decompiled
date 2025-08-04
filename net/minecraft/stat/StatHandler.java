/*    */ package net.minecraft.stat;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ 
/*    */ public class StatHandler {
/*    */   protected final Object2IntMap<Stat<?>> statMap;
/*    */   
/*    */   public StatHandler() {
/* 12 */     this.statMap = Object2IntMaps.synchronize((Object2IntMap)new Object2IntOpenHashMap()); this.statMap.defaultReturnValue(0);
/*    */   }
/*    */   
/*    */   public void increaseStat(PlayerEntity player, Stat<?> stat, int value) {
/* 16 */     int i = (int)Math.min(getStat(stat) + value, 2147483647L);
/* 17 */     setStat(player, stat, i);
/*    */   }
/*    */   
/*    */   public void setStat(PlayerEntity player, Stat<?> stat, int value) {
/* 21 */     this.statMap.put(stat, value);
/*    */   }
/*    */   
/*    */   public <T> int getStat(StatType<T> type, T stat) {
/* 25 */     return type.hasStat(stat) ? getStat(type.getOrCreateStat(stat)) : 0;
/*    */   }
/*    */   
/*    */   public int getStat(Stat<?> stat) {
/* 29 */     return this.statMap.getInt(stat);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\stat\StatHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
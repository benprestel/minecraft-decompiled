/*     */ package net.minecraft.village;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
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
/*     */ class Reputation
/*     */ {
/*     */   final Object2IntMap<VillagerGossipType> associatedGossip = (Object2IntMap<VillagerGossipType>)new Object2IntOpenHashMap();
/*     */   
/*     */   public int getValueFor(Predicate<VillagerGossipType> gossipTypeFilter) {
/* 199 */     return this.associatedGossip.object2IntEntrySet()
/*     */       
/* 201 */       .stream()
/* 202 */       .filter(entry -> predicate.test((VillagerGossipType)entry.getKey()))
/* 203 */       .mapToInt(entry -> entry.getIntValue() * ((VillagerGossipType)entry.getKey()).multiplier)
/* 204 */       .sum();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<VillagerGossips.GossipEntry> entriesFor(UUID target) {
/* 211 */     return this.associatedGossip.object2IntEntrySet().stream().map(entry -> new VillagerGossips.GossipEntry(uUID, (VillagerGossipType)entry.getKey(), entry.getIntValue()));
/*     */   }
/*     */   
/*     */   public void decay() {
/* 215 */     ObjectIterator<Object2IntMap.Entry<VillagerGossipType>> objectIterator = this.associatedGossip.object2IntEntrySet().iterator();
/*     */     
/* 217 */     while (objectIterator.hasNext()) {
/* 218 */       Object2IntMap.Entry<VillagerGossipType> entry = (Object2IntMap.Entry<VillagerGossipType>)objectIterator.next();
/* 219 */       int i = entry.getIntValue() - ((VillagerGossipType)entry.getKey()).decay;
/* 220 */       if (i < 2) {
/* 221 */         objectIterator.remove(); continue;
/*     */       } 
/* 223 */       entry.setValue(i);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isObsolete() {
/* 229 */     return this.associatedGossip.isEmpty();
/*     */   }
/*     */   
/*     */   public void clamp(VillagerGossipType gossipType) {
/* 233 */     int i = this.associatedGossip.getInt(gossipType);
/* 234 */     if (i > gossipType.maxValue) {
/* 235 */       this.associatedGossip.put(gossipType, gossipType.maxValue);
/*     */     }
/*     */     
/* 238 */     if (i < 2) {
/* 239 */       remove(gossipType);
/*     */     }
/*     */   }
/*     */   
/*     */   public void remove(VillagerGossipType gossipType) {
/* 244 */     this.associatedGossip.removeInt(gossipType);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerGossips$Reputation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
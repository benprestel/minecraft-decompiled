/*    */ package net.minecraft.stat;
/*    */ 
/*    */ import java.util.IdentityHashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class StatType<T> implements Iterable<Stat<T>> {
/*    */   private final Registry<T> registry;
/*    */   private final Map<T, Stat<T>> stats;
/*    */   private final Text name;
/*    */   private final PacketCodec<RegistryByteBuf, Stat<T>> packetCodec;
/*    */   
/*    */   public StatType(Registry<T> registry, Text name) {
/* 19 */     this.stats = new IdentityHashMap<>(); this.registry = registry;
/* 20 */     this.name = name;
/* 21 */     this.packetCodec = PacketCodecs.registryValue(registry.getKey()).xmap(this::getOrCreateStat, Stat::getValue);
/*    */   }
/*    */   
/*    */   public PacketCodec<RegistryByteBuf, Stat<T>> getPacketCodec() {
/* 25 */     return this.packetCodec;
/*    */   }
/*    */   
/*    */   public boolean hasStat(T key) {
/* 29 */     return this.stats.containsKey(key);
/*    */   }
/*    */   
/*    */   public Stat<T> getOrCreateStat(T key, StatFormatter formatter) {
/* 33 */     return this.stats.computeIfAbsent(key, value -> new Stat<>(this, (T)value, statFormatter));
/*    */   }
/*    */   
/*    */   public Registry<T> getRegistry() {
/* 37 */     return this.registry;
/*    */   }
/*    */   
/*    */   public Iterator<Stat<T>> iterator() {
/* 41 */     return this.stats.values().iterator();
/*    */   }
/*    */   
/*    */   public Stat<T> getOrCreateStat(T key) {
/* 45 */     return getOrCreateStat(key, StatFormatter.DEFAULT);
/*    */   }
/*    */   
/*    */   public Text getName() {
/* 49 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\stat\StatType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
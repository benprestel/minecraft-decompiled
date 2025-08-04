/*    */ package net.minecraft.stat;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class Stat<T>
/*    */   extends ScoreboardCriterion {
/*    */   public static final PacketCodec<RegistryByteBuf, Stat<?>> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.STAT_TYPE).dispatch(Stat::getType, StatType::getPacketCodec);
/*    */   private final StatFormatter formatter;
/*    */   private final T value;
/*    */   private final StatType<T> type;
/*    */   
/*    */   protected Stat(StatType<T> type, T value, StatFormatter formatter) {
/* 21 */     super(getName(type, value));
/* 22 */     this.type = type;
/* 23 */     this.formatter = formatter;
/* 24 */     this.value = value;
/*    */   }
/*    */   
/*    */   public static <T> String getName(StatType<T> type, T value) {
/* 28 */     return getName(Registries.STAT_TYPE.getId(type)) + ":" + getName(Registries.STAT_TYPE.getId(type));
/*    */   }
/*    */   
/*    */   private static <T> String getName(@Nullable Identifier id) {
/* 32 */     return id.toString().replace(':', '.');
/*    */   }
/*    */   
/*    */   public StatType<T> getType() {
/* 36 */     return this.type;
/*    */   }
/*    */   
/*    */   public T getValue() {
/* 40 */     return this.value;
/*    */   }
/*    */   
/*    */   public String format(int value) {
/* 44 */     return this.formatter.format(value);
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 48 */     return (this == o || (o instanceof Stat && Objects.equals(getName(), ((Stat)o).getName())));
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 52 */     return getName().hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return "Stat{name=" + getName() + ", formatter=" + String.valueOf(this.formatter) + "}";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\stat\Stat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
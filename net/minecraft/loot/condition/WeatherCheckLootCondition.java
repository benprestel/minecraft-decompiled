/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public final class WeatherCheckLootCondition extends Record implements LootCondition {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("raining").forGetter(WeatherCheckLootCondition::raining), (App)Codec.BOOL.optionalFieldOf("thundering").forGetter(WeatherCheckLootCondition::thundering)).apply((Applicative)instance, WeatherCheckLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<Boolean> raining;
/*    */   private final Optional<Boolean> thundering;
/*    */   public static final MapCodec<WeatherCheckLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 21 */     return LootConditionTypes.WEATHER_CHECK;
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 25 */     ServerWorld serverWorld = lootContext.getWorld();
/* 26 */     if (this.raining.isPresent() && ((Boolean)this.raining.get()).booleanValue() != serverWorld.isRaining())
/* 27 */       return false; 
/* 28 */     return !(this.thundering.isPresent() && ((Boolean)this.thundering.get()).booleanValue() != serverWorld.isThundering());
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     implements LootCondition.Builder
/*    */   {
/*    */     private Optional<Boolean> raining = Optional.empty();
/*    */     
/*    */     private Optional<Boolean> thundering = Optional.empty();
/*    */     
/*    */     public Builder raining(boolean raining) {
/* 40 */       this.raining = Optional.of(Boolean.valueOf(raining));
/* 41 */       return this;
/*    */     }
/*    */     
/*    */     public Builder thundering(boolean thundering) {
/* 45 */       this.thundering = Optional.of(Boolean.valueOf(thundering));
/* 46 */       return this;
/*    */     }
/*    */     
/*    */     public WeatherCheckLootCondition build() {
/* 50 */       return new WeatherCheckLootCondition(this.raining, this.thundering); } } public static Builder create() { return new Builder(); }
/*    */ 
/*    */   
/*    */   public WeatherCheckLootCondition(Optional<Boolean> optional, Optional<Boolean> optional2) {
/*    */     this.raining = optional;
/*    */     this.thundering = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/WeatherCheckLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/WeatherCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/WeatherCheckLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/WeatherCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/WeatherCheckLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/WeatherCheckLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> raining() {
/*    */     return this.raining;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> thundering() {
/*    */     return this.thundering;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\WeatherCheckLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
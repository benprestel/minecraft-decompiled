/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.predicate.entity.LocationPredicate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ public final class LocationCheckLootCondition extends Record implements LootCondition {
/*    */   static {
/* 18 */     OFFSET_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.optionalFieldOf("offsetX", Integer.valueOf(0)).forGetter(Vec3i::getX), (App)Codec.INT.optionalFieldOf("offsetY", Integer.valueOf(0)).forGetter(Vec3i::getY), (App)Codec.INT.optionalFieldOf("offsetZ", Integer.valueOf(0)).forGetter(Vec3i::getZ)).apply((Applicative)instance, BlockPos::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 26 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LocationPredicate.CODEC.optionalFieldOf("predicate").forGetter(LocationCheckLootCondition::predicate), (App)OFFSET_CODEC.forGetter(LocationCheckLootCondition::offset)).apply((Applicative)instance, LocationCheckLootCondition::new));
/*    */   }
/*    */   
/*    */   private final Optional<LocationPredicate> predicate;
/*    */   private final BlockPos offset;
/*    */   private static final MapCodec<BlockPos> OFFSET_CODEC;
/*    */   public static final MapCodec<LocationCheckLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 35 */     return LootConditionTypes.LOCATION_CHECK;
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 39 */     Vec3d vec3d = (Vec3d)lootContext.get(LootContextParameters.ORIGIN);
/* 40 */     return (vec3d != null && (this.predicate.isEmpty() || ((LocationPredicate)this.predicate.get()).test(lootContext.getWorld(), vec3d.getX() + this.offset.getX(), vec3d.getY() + this.offset.getY(), vec3d.getZ() + this.offset.getZ())));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 50 */     return Set.of(LootContextParameters.ORIGIN);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LocationPredicate.Builder predicateBuilder) {
/* 54 */     return () -> new LocationCheckLootCondition(Optional.of(builder.build()), BlockPos.ORIGIN);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LocationPredicate.Builder predicateBuilder, BlockPos pos) {
/* 58 */     return () -> new LocationCheckLootCondition(Optional.of(builder.build()), blockPos);
/*    */   }
/*    */   
/*    */   public LocationCheckLootCondition(Optional<LocationPredicate> optional, BlockPos offset) {
/*    */     this.predicate = optional;
/*    */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/LocationCheckLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/LocationCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/LocationCheckLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/LocationCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/LocationCheckLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/LocationCheckLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<LocationPredicate> predicate() {
/*    */     return this.predicate;
/*    */   }
/*    */   
/*    */   public BlockPos offset() {
/*    */     return this.offset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\LocationCheckLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
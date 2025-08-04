/*    */ package net.minecraft.block.spawner;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.LightType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CustomSpawnRules
/*    */   extends Record
/*    */ {
/*    */   private final Range<Integer> blockLightLimit;
/*    */   private final Range<Integer> skyLightLimit;
/* 61 */   private static final Range<Integer> DEFAULT = new Range(Integer.valueOf(0), Integer.valueOf(15)); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)createLightLimitCodec("block_light_limit").forGetter(()), (App)createLightLimitCodec("sky_light_limit").forGetter(())).apply((Applicative)instance, CustomSpawnRules::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<CustomSpawnRules> CODEC;
/*    */ 
/*    */   
/*    */   private static DataResult<Range<Integer>> validate(Range<Integer> provider) {
/* 69 */     return !DEFAULT.contains(provider) ? DataResult.error(() -> "Light values must be withing range " + String.valueOf(DEFAULT)) : DataResult.success(provider);
/*    */   }
/*    */   
/*    */   private static MapCodec<Range<Integer>> createLightLimitCodec(String name) {
/* 73 */     return Range.CODEC.lenientOptionalFieldOf(name, DEFAULT).validate(CustomSpawnRules::validate);
/*    */   }
/*    */   
/*    */   public boolean canSpawn(BlockPos pos, ServerWorld world) {
/* 77 */     return (this.blockLightLimit.contains(Integer.valueOf(world.getLightLevel(LightType.BLOCK, pos))) && this.skyLightLimit.contains(Integer.valueOf(world.getLightLevel(LightType.SKY, pos))));
/*    */   }
/*    */   
/*    */   public CustomSpawnRules(Range<Integer> range, Range<Integer> range2) {
/*    */     this.blockLightLimit = range;
/*    */     this.skyLightLimit = range2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Range<Integer> blockLightLimit() {
/*    */     return this.blockLightLimit;
/*    */   }
/*    */   
/*    */   public Range<Integer> skyLightLimit() {
/*    */     return this.skyLightLimit;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\MobSpawnerEntry$CustomSpawnRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
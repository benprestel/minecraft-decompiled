/*    */ package net.minecraft.entity.spawn;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class SpawnConditions {
/*    */   public static MapCodec<? extends SpawnCondition> registerAndGetDefault(Registry<MapCodec<? extends SpawnCondition>> registry) {
/*  8 */     Registry.register(registry, "structure", StructureSpawnCondition.CODEC);
/*  9 */     Registry.register(registry, "moon_brightness", MoonBrightnessSpawnCondition.CODEC);
/* 10 */     return (MapCodec<? extends SpawnCondition>)Registry.register(registry, "biome", BiomeSpawnCondition.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\SpawnConditions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
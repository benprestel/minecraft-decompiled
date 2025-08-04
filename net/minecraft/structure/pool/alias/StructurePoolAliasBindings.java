/*    */ package net.minecraft.structure.pool.alias;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.structure.pool.StructurePoolElement;
/*    */ import net.minecraft.structure.pool.StructurePools;
/*    */ 
/*    */ public class StructurePoolAliasBindings {
/*    */   public static MapCodec<? extends StructurePoolAliasBinding> registerAndGetDefault(Registry<MapCodec<? extends StructurePoolAliasBinding>> registry) {
/* 15 */     Registry.register(registry, "random", RandomStructurePoolAliasBinding.CODEC);
/* 16 */     Registry.register(registry, "random_group", RandomGroupStructurePoolAliasBinding.CODEC);
/* 17 */     return (MapCodec<? extends StructurePoolAliasBinding>)Registry.register(registry, "direct", DirectStructurePoolAliasBinding.CODEC);
/*    */   }
/*    */   
/*    */   public static void registerPools(Registerable<StructurePool> pools, RegistryEntry<StructurePool> base, List<StructurePoolAliasBinding> aliases) {
/* 21 */     aliases.stream()
/* 22 */       .flatMap(StructurePoolAliasBinding::streamTargets)
/* 23 */       .map(target -> target.getValue().getPath())
/*    */       
/* 25 */       .forEach(path -> StructurePools.register(registerable, path, new StructurePool(registryEntry, List.of(Pair.of(StructurePoolElement.ofSingle(path), Integer.valueOf(1))), StructurePool.Projection.RIGID)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\StructurePoolAliasBindings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
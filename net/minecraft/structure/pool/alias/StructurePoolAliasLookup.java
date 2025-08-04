/*    */ package net.minecraft.structure.pool.alias;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface StructurePoolAliasLookup {
/*    */   public static final StructurePoolAliasLookup EMPTY;
/*    */   
/*    */   static {
/* 15 */     EMPTY = (pool -> pool);
/*    */   }
/*    */ 
/*    */   
/*    */   static StructurePoolAliasLookup create(List<StructurePoolAliasBinding> bindings, BlockPos pos, long seed) {
/* 20 */     if (bindings.isEmpty()) {
/* 21 */       return EMPTY;
/*    */     }
/* 23 */     Random random = Random.create(seed).nextSplitter().split(pos);
/* 24 */     ImmutableMap.Builder<RegistryKey<StructurePool>, RegistryKey<StructurePool>> builder = ImmutableMap.builder();
/* 25 */     bindings.forEach(binding -> { Objects.requireNonNull(builder); binding.forEach(random, builder::put);
/* 26 */         }); ImmutableMap immutableMap = builder.build();
/*    */     
/* 28 */     return alias -> (RegistryKey)Objects.<RegistryKey>requireNonNull((RegistryKey)map.getOrDefault(alias, alias), ());
/*    */   }
/*    */   
/*    */   RegistryKey<StructurePool> lookup(RegistryKey<StructurePool> paramRegistryKey);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\alias\StructurePoolAliasLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
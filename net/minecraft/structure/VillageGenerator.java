/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ 
/*    */ public class VillageGenerator {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  8 */     PlainsVillageData.bootstrap(poolRegisterable);
/*  9 */     SnowyVillageData.bootstrap(poolRegisterable);
/* 10 */     SavannaVillageData.bootstrap(poolRegisterable);
/* 11 */     DesertVillageData.bootstrap(poolRegisterable);
/* 12 */     TaigaVillageData.bootstrap(poolRegisterable);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\VillageGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
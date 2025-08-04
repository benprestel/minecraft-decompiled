/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.StructureTags;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ import net.minecraft.world.gen.structure.StructureKeys;
/*    */ 
/*    */ public class VanillaStructureTagProvider extends SimpleTagProvider<Structure> {
/*    */   public VanillaStructureTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 14 */     super(output, RegistryKeys.STRUCTURE, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 19 */     builder(StructureTags.VILLAGE)
/* 20 */       .add(StructureKeys.VILLAGE_PLAINS)
/* 21 */       .add(StructureKeys.VILLAGE_DESERT)
/* 22 */       .add(StructureKeys.VILLAGE_SAVANNA)
/* 23 */       .add(StructureKeys.VILLAGE_SNOWY)
/* 24 */       .add(StructureKeys.VILLAGE_TAIGA);
/* 25 */     builder(StructureTags.MINESHAFT).add(StructureKeys.MINESHAFT).add(StructureKeys.MINESHAFT_MESA);
/* 26 */     builder(StructureTags.OCEAN_RUIN).add(StructureKeys.OCEAN_RUIN_COLD).add(StructureKeys.OCEAN_RUIN_WARM);
/* 27 */     builder(StructureTags.SHIPWRECK).add(StructureKeys.SHIPWRECK).add(StructureKeys.SHIPWRECK_BEACHED);
/* 28 */     builder(StructureTags.RUINED_PORTAL)
/* 29 */       .add(StructureKeys.RUINED_PORTAL_DESERT)
/* 30 */       .add(StructureKeys.RUINED_PORTAL_JUNGLE)
/* 31 */       .add(StructureKeys.RUINED_PORTAL_MOUNTAIN)
/* 32 */       .add(StructureKeys.RUINED_PORTAL_NETHER)
/* 33 */       .add(StructureKeys.RUINED_PORTAL_OCEAN)
/* 34 */       .add(StructureKeys.RUINED_PORTAL)
/* 35 */       .add(StructureKeys.RUINED_PORTAL_SWAMP);
/* 36 */     builder(StructureTags.CATS_SPAWN_IN).add(StructureKeys.SWAMP_HUT);
/* 37 */     builder(StructureTags.CATS_SPAWN_AS_BLACK).add(StructureKeys.SWAMP_HUT);
/* 38 */     builder(StructureTags.EYE_OF_ENDER_LOCATED).add(StructureKeys.STRONGHOLD);
/* 39 */     builder(StructureTags.DOLPHIN_LOCATED).addTag(StructureTags.OCEAN_RUIN).addTag(StructureTags.SHIPWRECK);
/* 40 */     builder(StructureTags.ON_WOODLAND_EXPLORER_MAPS).add(StructureKeys.MANSION);
/* 41 */     builder(StructureTags.ON_OCEAN_EXPLORER_MAPS).add(StructureKeys.MONUMENT);
/* 42 */     builder(StructureTags.ON_TREASURE_MAPS).add(StructureKeys.BURIED_TREASURE);
/* 43 */     builder(StructureTags.ON_TRIAL_CHAMBERS_MAPS).add(StructureKeys.TRIAL_CHAMBERS);
/* 44 */     builder(StructureTags.ON_SAVANNA_VILLAGE_MAPS).add(StructureKeys.VILLAGE_SAVANNA);
/* 45 */     builder(StructureTags.ON_DESERT_VILLAGE_MAPS).add(StructureKeys.VILLAGE_DESERT);
/* 46 */     builder(StructureTags.ON_PLAINS_VILLAGE_MAPS).add(StructureKeys.VILLAGE_PLAINS);
/* 47 */     builder(StructureTags.ON_TAIGA_VILLAGE_MAPS).add(StructureKeys.VILLAGE_TAIGA);
/* 48 */     builder(StructureTags.ON_SNOWY_VILLAGE_MAPS).add(StructureKeys.VILLAGE_SNOWY);
/* 49 */     builder(StructureTags.ON_SWAMP_EXPLORER_MAPS).add(StructureKeys.SWAMP_HUT);
/* 50 */     builder(StructureTags.ON_JUNGLE_EXPLORER_MAPS).add(StructureKeys.JUNGLE_PYRAMID);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaStructureTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
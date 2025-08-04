/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.gen.structure.Structure;
/*    */ 
/*    */ public interface StructureTags {
/*    */   public static final TagKey<Structure> EYE_OF_ENDER_LOCATED = of("eye_of_ender_located");
/*    */   public static final TagKey<Structure> DOLPHIN_LOCATED = of("dolphin_located");
/*    */   public static final TagKey<Structure> ON_WOODLAND_EXPLORER_MAPS = of("on_woodland_explorer_maps");
/*    */   public static final TagKey<Structure> ON_OCEAN_EXPLORER_MAPS = of("on_ocean_explorer_maps");
/*    */   public static final TagKey<Structure> ON_SAVANNA_VILLAGE_MAPS = of("on_savanna_village_maps");
/*    */   public static final TagKey<Structure> ON_DESERT_VILLAGE_MAPS = of("on_desert_village_maps");
/*    */   public static final TagKey<Structure> ON_PLAINS_VILLAGE_MAPS = of("on_plains_village_maps");
/*    */   public static final TagKey<Structure> ON_TAIGA_VILLAGE_MAPS = of("on_taiga_village_maps");
/*    */   public static final TagKey<Structure> ON_SNOWY_VILLAGE_MAPS = of("on_snowy_village_maps");
/*    */   public static final TagKey<Structure> ON_JUNGLE_EXPLORER_MAPS = of("on_jungle_explorer_maps");
/*    */   public static final TagKey<Structure> ON_SWAMP_EXPLORER_MAPS = of("on_swamp_explorer_maps");
/*    */   public static final TagKey<Structure> ON_TREASURE_MAPS = of("on_treasure_maps");
/*    */   public static final TagKey<Structure> ON_TRIAL_CHAMBERS_MAPS = of("on_trial_chambers_maps");
/*    */   public static final TagKey<Structure> CATS_SPAWN_IN = of("cats_spawn_in");
/*    */   public static final TagKey<Structure> CATS_SPAWN_AS_BLACK = of("cats_spawn_as_black");
/*    */   public static final TagKey<Structure> VILLAGE = of("village");
/*    */   public static final TagKey<Structure> MINESHAFT = of("mineshaft");
/*    */   public static final TagKey<Structure> SHIPWRECK = of("shipwreck");
/*    */   public static final TagKey<Structure> RUINED_PORTAL = of("ruined_portal");
/*    */   public static final TagKey<Structure> OCEAN_RUIN = of("ocean_ruin");
/*    */   
/*    */   private static TagKey<Structure> of(String id) {
/* 30 */     return TagKey.of(RegistryKeys.STRUCTURE, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\StructureTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
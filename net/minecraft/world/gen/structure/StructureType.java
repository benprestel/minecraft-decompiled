/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface StructureType<S extends Structure> {
/*    */   public static final StructureType<BuriedTreasureStructure> BURIED_TREASURE = register("buried_treasure", BuriedTreasureStructure.CODEC);
/*    */   public static final StructureType<DesertPyramidStructure> DESERT_PYRAMID = register("desert_pyramid", DesertPyramidStructure.CODEC);
/*    */   public static final StructureType<EndCityStructure> END_CITY = register("end_city", EndCityStructure.CODEC);
/*    */   public static final StructureType<NetherFortressStructure> FORTRESS = register("fortress", NetherFortressStructure.CODEC);
/*    */   public static final StructureType<IglooStructure> IGLOO = register("igloo", IglooStructure.CODEC);
/*    */   public static final StructureType<JigsawStructure> JIGSAW = register("jigsaw", JigsawStructure.CODEC);
/*    */   public static final StructureType<JungleTempleStructure> JUNGLE_TEMPLE = register("jungle_temple", JungleTempleStructure.CODEC);
/*    */   public static final StructureType<MineshaftStructure> MINESHAFT = register("mineshaft", MineshaftStructure.CODEC);
/*    */   public static final StructureType<NetherFossilStructure> NETHER_FOSSIL = register("nether_fossil", NetherFossilStructure.CODEC);
/*    */   public static final StructureType<OceanMonumentStructure> OCEAN_MONUMENT = register("ocean_monument", OceanMonumentStructure.CODEC);
/*    */   public static final StructureType<OceanRuinStructure> OCEAN_RUIN = register("ocean_ruin", OceanRuinStructure.CODEC);
/*    */   public static final StructureType<RuinedPortalStructure> RUINED_PORTAL = register("ruined_portal", RuinedPortalStructure.CODEC);
/*    */   public static final StructureType<ShipwreckStructure> SHIPWRECK = register("shipwreck", ShipwreckStructure.CODEC);
/*    */   public static final StructureType<StrongholdStructure> STRONGHOLD = register("stronghold", StrongholdStructure.CODEC);
/*    */   public static final StructureType<SwampHutStructure> SWAMP_HUT = register("swamp_hut", SwampHutStructure.CODEC);
/*    */   public static final StructureType<WoodlandMansionStructure> WOODLAND_MANSION = register("woodland_mansion", WoodlandMansionStructure.CODEC);
/*    */   
/*    */   MapCodec<S> codec();
/*    */   
/*    */   private static <S extends Structure> StructureType<S> register(String id, MapCodec<S> codec) {
/* 28 */     return (StructureType<S>)Registry.register(Registries.STRUCTURE_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\StructureType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
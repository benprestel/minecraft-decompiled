/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface StructurePieceType {
/*    */   public static final StructurePieceType MINESHAFT_CORRIDOR = register(MineshaftCorridor::new, "MSCorridor");
/*    */   public static final StructurePieceType MINESHAFT_CROSSING = register(MineshaftCrossing::new, "MSCrossing");
/*    */   public static final StructurePieceType MINESHAFT_ROOM = register(MineshaftRoom::new, "MSRoom");
/*    */   public static final StructurePieceType MINESHAFT_STAIRS = register(MineshaftStairs::new, "MSStairs");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE_CROSSING = register(BridgeCrossing::new, "NeBCr");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE_END = register(BridgeEnd::new, "NeBEF");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE = register(Bridge::new, "NeBS");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_STAIRS = register(CorridorStairs::new, "NeCCS");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_BALCONY = register(CorridorBalcony::new, "NeCTB");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_EXIT = register(CorridorExit::new, "NeCE");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_CROSSING = register(CorridorCrossing::new, "NeSCSC");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_LEFT_TURN = register(CorridorLeftTurn::new, "NeSCLT");
/*    */   public static final StructurePieceType NETHER_FORTRESS_SMALL_CORRIDOR = register(SmallCorridor::new, "NeSC");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_RIGHT_TURN = register(CorridorRightTurn::new, "NeSCRT");
/*    */   public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_NETHER_WARTS_ROOM = register(CorridorNetherWartsRoom::new, "NeCSR");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE_PLATFORM = register(BridgePlatform::new, "NeMT");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE_SMALL_CROSSING = register(BridgeSmallCrossing::new, "NeRC");
/*    */   public static final StructurePieceType NETHER_FORTRESS_BRIDGE_STAIRS = register(BridgeStairs::new, "NeSR");
/*    */   public static final StructurePieceType NETHER_FORTRESS_START = register(Start::new, "NeStart");
/*    */   public static final StructurePieceType STRONGHOLD_CHEST_CORRIDOR = register(ChestCorridor::new, "SHCC");
/*    */   public static final StructurePieceType STRONGHOLD_SMALL_CORRIDOR = register(SmallCorridor::new, "SHFC");
/*    */   public static final StructurePieceType STRONGHOLD_FIVE_WAY_CROSSING = register(FiveWayCrossing::new, "SH5C");
/*    */   public static final StructurePieceType STRONGHOLD_LEFT_TURN = register(LeftTurn::new, "SHLT");
/*    */   public static final StructurePieceType STRONGHOLD_LIBRARY = register(Library::new, "SHLi");
/*    */   public static final StructurePieceType STRONGHOLD_PORTAL_ROOM = register(PortalRoom::new, "SHPR");
/*    */   public static final StructurePieceType STRONGHOLD_PRISON_HALL = register(PrisonHall::new, "SHPH");
/*    */   public static final StructurePieceType STRONGHOLD_RIGHT_TURN = register(RightTurn::new, "SHRT");
/*    */   public static final StructurePieceType STRONGHOLD_SQUARE_ROOM = register(SquareRoom::new, "SHRC");
/*    */   public static final StructurePieceType STRONGHOLD_SPIRAL_STAIRCASE = register(SpiralStaircase::new, "SHSD");
/*    */   public static final StructurePieceType STRONGHOLD_START = register(Start::new, "SHStart");
/*    */   public static final StructurePieceType STRONGHOLD_CORRIDOR = register(Corridor::new, "SHS");
/*    */   public static final StructurePieceType STRONGHOLD_STAIRS = register(Stairs::new, "SHSSD");
/*    */   public static final StructurePieceType JUNGLE_TEMPLE = register(JungleTempleGenerator::new, "TeJP");
/*    */   public static final StructurePieceType OCEAN_TEMPLE = register(OceanRuinGenerator.Piece::fromNbt, "ORP");
/*    */   public static final StructurePieceType IGLOO = register(Piece::new, "Iglu");
/*    */   public static final StructurePieceType RUINED_PORTAL = register(RuinedPortalStructurePiece::new, "RUPO");
/*    */   public static final StructurePieceType SWAMP_HUT = register(SwampHutGenerator::new, "TeSH");
/*    */   public static final StructurePieceType DESERT_TEMPLE = register(DesertTempleGenerator::new, "TeDP");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_BASE = register(Base::new, "OMB");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_CORE_ROOM = register(CoreRoom::new, "OMCR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_X_ROOM = register(DoubleXRoom::new, "OMDXR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_X_Y_ROOM = register(DoubleXYRoom::new, "OMDXYR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Y_ROOM = register(DoubleYRoom::new, "OMDYR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Y_Z_ROOM = register(DoubleYZRoom::new, "OMDYZR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Z_ROOM = register(DoubleZRoom::new, "OMDZR");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_ENTRY_ROOM = register(Entry::new, "OMEntry");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_PENTHOUSE = register(Penthouse::new, "OMPenthouse");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_SIMPLE_ROOM = register(SimpleRoom::new, "OMSimple");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_SIMPLE_TOP_ROOM = register(SimpleRoomTop::new, "OMSimpleT");
/*    */   public static final StructurePieceType OCEAN_MONUMENT_WING_ROOM = register(WingRoom::new, "OMWR");
/*    */   public static final StructurePieceType END_CITY = register(Piece::new, "ECP");
/*    */   public static final StructurePieceType WOODLAND_MANSION = register(Piece::new, "WMP");
/*    */   public static final StructurePieceType BURIED_TREASURE = register(Piece::new, "BTP");
/*    */   public static final StructurePieceType SHIPWRECK = register(Piece::new, "Shipwreck");
/*    */   public static final StructurePieceType NETHER_FOSSIL = register(Piece::new, "NeFos");
/*    */   public static final StructurePieceType JIGSAW = register(PoolStructurePiece::new, "jigsaw");
/*    */   
/*    */   StructurePiece load(StructureContext paramStructureContext, NbtCompound paramNbtCompound);
/*    */   
/*    */   private static StructurePieceType register(StructurePieceType type, String id) {
/* 69 */     return (StructurePieceType)Registry.register(Registries.STRUCTURE_PIECE, id.toLowerCase(Locale.ROOT), type);
/*    */   }
/*    */   
/*    */   private static StructurePieceType register(Simple type, String id) {
/* 73 */     return register(type, id);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static interface ManagerAware
/*    */     extends StructurePieceType
/*    */   {
/*    */     StructurePiece load(StructureTemplateManager param1StructureTemplateManager, NbtCompound param1NbtCompound);
/*    */ 
/*    */     
/*    */     default StructurePiece load(StructureContext structureContext, NbtCompound nbtCompound) {
/* 85 */       return load(structureContext.structureTemplateManager(), nbtCompound);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static StructurePieceType register(ManagerAware type, String id)
/*    */   {
/* 94 */     return register(type, id); } public static interface Simple extends StructurePieceType { default StructurePiece load(StructureContext structureContext, NbtCompound nbtCompound) { return load(nbtCompound); }
/*    */ 
/*    */     
/*    */     StructurePiece load(NbtCompound param1NbtCompound); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePieceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
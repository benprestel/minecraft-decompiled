/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.google.common.base.Suppliers;
/*    */ import com.google.common.collect.BiMap;
/*    */ import com.google.common.collect.ImmutableBiMap;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public interface Oxidizable extends Degradable<Oxidizable.OxidationLevel> {
/* 12 */   public static final Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_INCREASES = (Supplier<BiMap<Block, Block>>)Suppliers.memoize(() -> ImmutableBiMap.builder().put(Blocks.COPPER_BLOCK, Blocks.EXPOSED_COPPER).put(Blocks.EXPOSED_COPPER, Blocks.WEATHERED_COPPER).put(Blocks.WEATHERED_COPPER, Blocks.OXIDIZED_COPPER).put(Blocks.CUT_COPPER, Blocks.EXPOSED_CUT_COPPER).put(Blocks.EXPOSED_CUT_COPPER, Blocks.WEATHERED_CUT_COPPER).put(Blocks.WEATHERED_CUT_COPPER, Blocks.OXIDIZED_CUT_COPPER).put(Blocks.CHISELED_COPPER, Blocks.EXPOSED_CHISELED_COPPER).put(Blocks.EXPOSED_CHISELED_COPPER, Blocks.WEATHERED_CHISELED_COPPER).put(Blocks.WEATHERED_CHISELED_COPPER, Blocks.OXIDIZED_CHISELED_COPPER).put(Blocks.CUT_COPPER_SLAB, Blocks.EXPOSED_CUT_COPPER_SLAB).put(Blocks.EXPOSED_CUT_COPPER_SLAB, Blocks.WEATHERED_CUT_COPPER_SLAB).put(Blocks.WEATHERED_CUT_COPPER_SLAB, Blocks.OXIDIZED_CUT_COPPER_SLAB).put(Blocks.CUT_COPPER_STAIRS, Blocks.EXPOSED_CUT_COPPER_STAIRS).put(Blocks.EXPOSED_CUT_COPPER_STAIRS, Blocks.WEATHERED_CUT_COPPER_STAIRS).put(Blocks.WEATHERED_CUT_COPPER_STAIRS, Blocks.OXIDIZED_CUT_COPPER_STAIRS).put(Blocks.COPPER_DOOR, Blocks.EXPOSED_COPPER_DOOR).put(Blocks.EXPOSED_COPPER_DOOR, Blocks.WEATHERED_COPPER_DOOR).put(Blocks.WEATHERED_COPPER_DOOR, Blocks.OXIDIZED_COPPER_DOOR).put(Blocks.COPPER_TRAPDOOR, Blocks.EXPOSED_COPPER_TRAPDOOR).put(Blocks.EXPOSED_COPPER_TRAPDOOR, Blocks.WEATHERED_COPPER_TRAPDOOR).put(Blocks.WEATHERED_COPPER_TRAPDOOR, Blocks.OXIDIZED_COPPER_TRAPDOOR).put(Blocks.COPPER_GRATE, Blocks.EXPOSED_COPPER_GRATE).put(Blocks.EXPOSED_COPPER_GRATE, Blocks.WEATHERED_COPPER_GRATE).put(Blocks.WEATHERED_COPPER_GRATE, Blocks.OXIDIZED_COPPER_GRATE).put(Blocks.COPPER_BULB, Blocks.EXPOSED_COPPER_BULB).put(Blocks.EXPOSED_COPPER_BULB, Blocks.WEATHERED_COPPER_BULB).put(Blocks.WEATHERED_COPPER_BULB, Blocks.OXIDIZED_COPPER_BULB).build());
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
/* 43 */   public static final Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_DECREASES = (Supplier<BiMap<Block, Block>>)Suppliers.memoize(() -> ((BiMap)OXIDATION_LEVEL_INCREASES.get()).inverse());
/*    */   
/*    */   static Optional<Block> getDecreasedOxidationBlock(Block block) {
/* 46 */     return Optional.ofNullable((Block)((BiMap)OXIDATION_LEVEL_DECREASES.get()).get(block));
/*    */   }
/*    */   
/*    */   static Block getUnaffectedOxidationBlock(Block block) {
/* 50 */     Block block2 = block;
/*    */     
/* 52 */     Block block3 = (Block)((BiMap)OXIDATION_LEVEL_DECREASES.get()).get(block2);
/* 53 */     while (block3 != null) {
/* 54 */       block2 = block3; block3 = (Block)((BiMap)OXIDATION_LEVEL_DECREASES.get()).get(block2);
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 59 */     return block2;
/*    */   }
/*    */   
/*    */   static Optional<BlockState> getDecreasedOxidationState(BlockState state) {
/* 63 */     return getDecreasedOxidationBlock(state.getBlock()).map(block -> block.getStateWithProperties(blockState));
/*    */   }
/*    */   
/*    */   static Optional<Block> getIncreasedOxidationBlock(Block block) {
/* 67 */     return Optional.ofNullable((Block)((BiMap)OXIDATION_LEVEL_INCREASES.get()).get(block));
/*    */   }
/*    */   
/*    */   static BlockState getUnaffectedOxidationState(BlockState state) {
/* 71 */     return getUnaffectedOxidationBlock(state.getBlock()).getStateWithProperties(state);
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<BlockState> getDegradationResult(BlockState state) {
/* 76 */     return getIncreasedOxidationBlock(state.getBlock()).map(block -> block.getStateWithProperties(blockState));
/*    */   }
/*    */ 
/*    */   
/*    */   default float getDegradationChanceMultiplier() {
/* 81 */     return (getDegradationLevel() == OxidationLevel.UNAFFECTED) ? 0.75F : 1.0F;
/*    */   }
/*    */   
/*    */   public enum OxidationLevel
/*    */     implements StringIdentifiable {
/*    */     UNAFFECTED("unaffected"),
/*    */     EXPOSED("exposed"),
/*    */     WEATHERED("weathered"),
/*    */     OXIDIZED("oxidized");
/*    */     public static final Codec<OxidationLevel> CODEC = (Codec<OxidationLevel>)StringIdentifiable.createCodec(OxidationLevel::values);
/*    */     private final String id;
/*    */     
/*    */     OxidationLevel(String id) {
/* 94 */       this.id = id;
/*    */     }
/*    */ 
/*    */     
/*    */     public String asString() {
/* 99 */       return this.id;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Oxidizable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
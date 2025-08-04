/*     */ package net.minecraft.test;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*     */ import net.minecraft.command.argument.BlockStateArgument;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ 
/*     */ public class TestInstanceUtil {
/*     */   public static final int field_51468 = 10;
/*     */   public static final String TEST_STRUCTURES_DIRECTORY_NAME = "Minecraft.Server/src/test/convertables/data";
/*     */   public static Path testStructuresDirectoryName = Paths.get("Minecraft.Server/src/test/convertables/data", new String[0]);
/*     */   
/*     */   public static BlockRotation getRotation(int steps) {
/*  40 */     switch (steps) {
/*     */       case 0:
/*  42 */         return BlockRotation.NONE;
/*     */       case 1:
/*  44 */         return BlockRotation.CLOCKWISE_90;
/*     */       case 2:
/*  46 */         return BlockRotation.CLOCKWISE_180;
/*     */       case 3:
/*  48 */         return BlockRotation.COUNTERCLOCKWISE_90;
/*     */     } 
/*  50 */     throw new IllegalArgumentException("rotationSteps must be a value from 0-3. Got value " + steps);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getRotationSteps(BlockRotation rotation) {
/*  55 */     switch (null.field_33175[rotation.ordinal()]) {
/*     */       case 1:
/*  57 */         return 0;
/*     */       case 2:
/*  59 */         return 1;
/*     */       case 3:
/*  61 */         return 2;
/*     */       case 4:
/*  63 */         return 3;
/*     */     } 
/*  65 */     throw new IllegalArgumentException("Unknown rotation value, don't know how many steps it represents: " + String.valueOf(rotation));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TestInstanceBlockEntity createTestInstanceBlockEntity(Identifier testInstanceId, BlockPos pos, Vec3i size, BlockRotation rotation, ServerWorld world) {
/*  72 */     BlockBox blockBox = getTestInstanceBlockBox(TestInstanceBlockEntity.getStructurePos(pos), size, rotation);
/*  73 */     clearArea(blockBox, world);
/*  74 */     world.setBlockState(pos, Blocks.TEST_INSTANCE_BLOCK.getDefaultState());
/*  75 */     TestInstanceBlockEntity testInstanceBlockEntity = (TestInstanceBlockEntity)world.getBlockEntity(pos);
/*  76 */     RegistryKey<TestInstance> registryKey = RegistryKey.of(RegistryKeys.TEST_INSTANCE, testInstanceId);
/*  77 */     testInstanceBlockEntity.setData(new TestInstanceBlockEntity.Data(
/*  78 */           Optional.of(registryKey), size, rotation, false, TestInstanceBlockEntity.Status.CLEARED, Optional.empty()));
/*     */     
/*  80 */     return testInstanceBlockEntity;
/*     */   }
/*     */   
/*     */   public static void clearArea(BlockBox area, ServerWorld world) {
/*  84 */     int i = area.getMinY() - 1;
/*  85 */     BlockBox blockBox = new BlockBox(area.getMinX() - 2, area.getMinY() - 3, area.getMinZ() - 3, area.getMaxX() + 3, area.getMaxY() + 20, area.getMaxZ() + 3);
/*  86 */     BlockPos.stream(blockBox).forEach(pos -> resetBlock(i, pos, serverWorld));
/*  87 */     world.getBlockTickScheduler().clearNextTicks(blockBox);
/*  88 */     world.clearUpdatesInArea(blockBox);
/*  89 */     Box box = Box.from(blockBox);
/*  90 */     List<Entity> list = world.getEntitiesByClass(Entity.class, box, entity -> !(entity instanceof net.minecraft.entity.player.PlayerEntity));
/*  91 */     list.forEach(Entity::discard);
/*     */   }
/*     */   
/*     */   public static BlockPos getTestInstanceBlockBoxCornerPos(BlockPos pos, Vec3i size, BlockRotation rotation) {
/*  95 */     BlockPos blockPos = pos.add(size).add(-1, -1, -1);
/*  96 */     return StructureTemplate.transformAround(blockPos, BlockMirror.NONE, rotation, pos);
/*     */   }
/*     */   
/*     */   public static BlockBox getTestInstanceBlockBox(BlockPos pos, Vec3i relativePos, BlockRotation rotation) {
/* 100 */     BlockPos blockPos = getTestInstanceBlockBoxCornerPos(pos, relativePos, rotation);
/* 101 */     BlockBox blockBox = BlockBox.create((Vec3i)pos, (Vec3i)blockPos);
/* 102 */     int i = Math.min(blockBox.getMinX(), blockBox.getMaxX());
/* 103 */     int j = Math.min(blockBox.getMinZ(), blockBox.getMaxZ());
/* 104 */     return blockBox.move(pos.getX() - i, 0, pos.getZ() - j);
/*     */   }
/*     */   
/*     */   public static Optional<BlockPos> findContainingTestInstanceBlock(BlockPos pos, int radius, ServerWorld world) {
/* 108 */     return findTestInstanceBlocks(pos, radius, world).filter(blockPos -> isInBounds(blockPos, blockPos2, serverWorld)).findFirst();
/*     */   }
/*     */   
/*     */   public static Optional<BlockPos> findNearestTestInstanceBlock(BlockPos pos, int radius, ServerWorld world) {
/* 112 */     Comparator<BlockPos> comparator = Comparator.comparingInt(blockPos -> blockPos.getManhattanDistance((Vec3i)blockPos2));
/* 113 */     return findTestInstanceBlocks(pos, radius, world).min(comparator);
/*     */   }
/*     */   
/*     */   public static Stream<BlockPos> findTestInstanceBlocks(BlockPos pos, int radius, ServerWorld world) {
/* 117 */     return world.getPointOfInterestStorage().getPositions(poiType -> poiType.matchesKey(PointOfInterestTypes.TEST_INSTANCE), poiPos -> true, pos, radius, PointOfInterestStorage.OccupationStatus.ANY)
/*     */       
/* 119 */       .map(BlockPos::toImmutable);
/*     */   }
/*     */   
/*     */   public static Stream<BlockPos> findTargetedTestInstanceBlock(BlockPos pos, Entity entity, ServerWorld world) {
/* 123 */     int i = 200;
/* 124 */     Vec3d vec3d = entity.getEyePos();
/* 125 */     Vec3d vec3d2 = vec3d.add(entity.getRotationVector().multiply(200.0D));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     Objects.requireNonNull(pos); return findTestInstanceBlocks(pos, 200, world).map(blockPos -> serverWorld.getBlockEntity(blockPos, BlockEntityType.TEST_INSTANCE_BLOCK)).flatMap(Optional::stream).filter(testInstanceBlockEntity -> testInstanceBlockEntity.getBox().raycast(vec3d, vec3d2).isPresent()).map(BlockEntity::getPos).sorted(Comparator.comparing(pos::getSquaredDistance))
/* 132 */       .limit(1L);
/*     */   }
/*     */   
/*     */   private static void resetBlock(int altitude, BlockPos pos, ServerWorld world) {
/*     */     BlockState blockState;
/* 137 */     if (pos.getY() < altitude) {
/* 138 */       blockState = Blocks.STONE.getDefaultState();
/*     */     } else {
/* 140 */       blockState = Blocks.AIR.getDefaultState();
/*     */     } 
/*     */     
/* 143 */     BlockStateArgument blockStateArgument = new BlockStateArgument(blockState, Collections.emptySet(), null);
/* 144 */     blockStateArgument.setBlockState(world, pos, 818);
/* 145 */     world.updateNeighbors(pos, blockState.getBlock());
/*     */   }
/*     */   
/*     */   private static boolean isInBounds(BlockPos testInstanceBlockPos, BlockPos pos, ServerWorld world) {
/* 149 */     BlockEntity blockEntity = world.getBlockEntity(testInstanceBlockPos); if (blockEntity instanceof TestInstanceBlockEntity) { TestInstanceBlockEntity testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/* 150 */       return testInstanceBlockEntity.getBlockBox().contains((Vec3i)pos); }
/* 151 */      return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestInstanceUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
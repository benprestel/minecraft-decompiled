/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShipwreckGenerator
/*     */ {
/*     */   private static final int LARGE_SIZE_LIMIT = 32;
/*     */   static final BlockPos DEFAULT_POSITION = new BlockPos(4, 0, 15);
/*     */   private static final Identifier[] BEACHED_TEMPLATES = new Identifier[] { 
/*     */       Identifier.ofVanilla("shipwreck/with_mast"), Identifier.ofVanilla("shipwreck/sideways_full"), Identifier.ofVanilla("shipwreck/sideways_fronthalf"), Identifier.ofVanilla("shipwreck/sideways_backhalf"), Identifier.ofVanilla("shipwreck/rightsideup_full"), Identifier.ofVanilla("shipwreck/rightsideup_fronthalf"), Identifier.ofVanilla("shipwreck/rightsideup_backhalf"), Identifier.ofVanilla("shipwreck/with_mast_degraded"), Identifier.ofVanilla("shipwreck/rightsideup_full_degraded"), Identifier.ofVanilla("shipwreck/rightsideup_fronthalf_degraded"), 
/*     */       Identifier.ofVanilla("shipwreck/rightsideup_backhalf_degraded") };
/*     */   private static final Identifier[] REGULAR_TEMPLATES = new Identifier[] { 
/*     */       Identifier.ofVanilla("shipwreck/with_mast"), Identifier.ofVanilla("shipwreck/upsidedown_full"), Identifier.ofVanilla("shipwreck/upsidedown_fronthalf"), Identifier.ofVanilla("shipwreck/upsidedown_backhalf"), Identifier.ofVanilla("shipwreck/sideways_full"), Identifier.ofVanilla("shipwreck/sideways_fronthalf"), Identifier.ofVanilla("shipwreck/sideways_backhalf"), Identifier.ofVanilla("shipwreck/rightsideup_full"), Identifier.ofVanilla("shipwreck/rightsideup_fronthalf"), Identifier.ofVanilla("shipwreck/rightsideup_backhalf"), 
/*     */       Identifier.ofVanilla("shipwreck/with_mast_degraded"), Identifier.ofVanilla("shipwreck/upsidedown_full_degraded"), Identifier.ofVanilla("shipwreck/upsidedown_fronthalf_degraded"), Identifier.ofVanilla("shipwreck/upsidedown_backhalf_degraded"), Identifier.ofVanilla("shipwreck/sideways_full_degraded"), Identifier.ofVanilla("shipwreck/sideways_fronthalf_degraded"), Identifier.ofVanilla("shipwreck/sideways_backhalf_degraded"), Identifier.ofVanilla("shipwreck/rightsideup_full_degraded"), Identifier.ofVanilla("shipwreck/rightsideup_fronthalf_degraded"), Identifier.ofVanilla("shipwreck/rightsideup_backhalf_degraded") };
/*     */   static final Map<String, RegistryKey<LootTable>> LOOT_TABLES = Map.of("map_chest", LootTables.SHIPWRECK_MAP_CHEST, "treasure_chest", LootTables.SHIPWRECK_TREASURE_CHEST, "supply_chest", LootTables.SHIPWRECK_SUPPLY_CHEST);
/*     */   
/*     */   public static Piece addParts(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, boolean beached) {
/*  70 */     Identifier identifier = (Identifier)Util.getRandom(beached ? (Object[])BEACHED_TEMPLATES : (Object[])REGULAR_TEMPLATES, random);
/*  71 */     Piece piece = new Piece(structureTemplateManager, identifier, pos, rotation, beached);
/*  72 */     holder.addPiece(piece);
/*  73 */     return piece;
/*     */   }
/*     */   
/*     */   public static class Piece extends SimpleStructurePiece {
/*     */     private final boolean grounded;
/*     */     
/*     */     public Piece(StructureTemplateManager manager, Identifier identifier, BlockPos pos, BlockRotation rotation, boolean grounded) {
/*  80 */       super(StructurePieceType.SHIPWRECK, 0, manager, identifier, identifier.toString(), createPlacementData(rotation), pos);
/*  81 */       this.grounded = grounded;
/*     */     }
/*     */     
/*     */     public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/*  85 */       super(StructurePieceType.SHIPWRECK, nbt, manager, id -> createPlacementData(nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*  86 */       this.grounded = nbt.getBoolean("isBeached", false);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  91 */       super.writeNbt(context, nbt);
/*  92 */       nbt.putBoolean("isBeached", this.grounded);
/*  93 */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*     */     }
/*     */ 
/*     */     
/*     */     private static StructurePlacementData createPlacementData(BlockRotation rotation) {
/*  98 */       return (new StructurePlacementData()).setRotation(rotation).setMirror(BlockMirror.NONE).setPosition(ShipwreckGenerator.DEFAULT_POSITION).addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 106 */       RegistryKey<LootTable> registryKey = ShipwreckGenerator.LOOT_TABLES.get(metadata);
/* 107 */       if (registryKey != null) {
/* 108 */         LootableInventory.setLootTable((BlockView)world, random, pos.down(), registryKey);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 122 */       if (isTooLargeForNormalGeneration()) {
/* 123 */         super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot); return;
/*     */       } 
/* 125 */       int i = world.getTopYInclusive() + 1;
/* 126 */       int j = 0;
/* 127 */       Vec3i vec3i = this.template.getSize();
/* 128 */       Heightmap.Type type = this.grounded ? Heightmap.Type.WORLD_SURFACE_WG : Heightmap.Type.OCEAN_FLOOR_WG;
/* 129 */       int k = vec3i.getX() * vec3i.getZ();
/* 130 */       if (k == 0) {
/* 131 */         j = world.getTopY(type, this.pos.getX(), this.pos.getZ());
/*     */       } else {
/* 133 */         BlockPos blockPos = this.pos.add(vec3i.getX() - 1, 0, vec3i.getZ() - 1);
/*     */         
/* 135 */         for (BlockPos blockPos2 : BlockPos.iterate(this.pos, blockPos)) {
/* 136 */           int l = world.getTopY(type, blockPos2.getX(), blockPos2.getZ());
/* 137 */           j += l;
/* 138 */           i = Math.min(i, l);
/*     */         } 
/*     */         
/* 141 */         j /= k;
/*     */       } 
/*     */       
/* 144 */       setY(this.grounded ? findGroundedY(i, random) : j);
/* 145 */       super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isTooLargeForNormalGeneration() {
/* 150 */       Vec3i vec3i = this.template.getSize();
/* 151 */       return (vec3i.getX() > 32 || vec3i.getY() > 32);
/*     */     }
/*     */     
/*     */     public int findGroundedY(int y, Random random) {
/* 155 */       return y - this.template.getSize().getY() / 2 - random.nextInt(3);
/*     */     }
/*     */     
/*     */     public void setY(int y) {
/* 159 */       this.pos = new BlockPos(this.pos.getX(), y, this.pos.getZ());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\ShipwreckGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
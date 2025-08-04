/*     */ package net.minecraft.structure;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*     */ import net.minecraft.entity.mob.ShulkerEntity;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Pair;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class EndCityGenerator {
/*     */   private static final int MAX_DEPTH = 8;
/*     */   
/*     */   static final Part BUILDING = new Part() {
/*     */       public boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random) {
/*  34 */         if (depth > 8) {
/*  35 */           return false;
/*     */         }
/*  37 */         BlockRotation blockRotation = root.getPlacementData().getRotation();
/*  38 */         EndCityGenerator.Piece piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, root, pos, "base_floor", blockRotation, true));
/*  39 */         int i = random.nextInt(3);
/*  40 */         if (i == 0) {
/*  41 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "base_roof", blockRotation, true));
/*  42 */         } else if (i == 1) {
/*  43 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 0, -1), "second_floor_2", blockRotation, false));
/*  44 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 8, -1), "second_roof", blockRotation, false));
/*  45 */           EndCityGenerator.createPart(manager, EndCityGenerator.SMALL_TOWER, depth + 1, piece, null, pieces, random);
/*  46 */         } else if (i == 2) {
/*  47 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 0, -1), "second_floor_2", blockRotation, false));
/*  48 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "third_floor_2", blockRotation, false));
/*  49 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 8, -1), "third_roof", blockRotation, true));
/*  50 */           EndCityGenerator.createPart(manager, EndCityGenerator.SMALL_TOWER, depth + 1, piece, null, pieces, random);
/*     */         } 
/*     */         
/*  53 */         return true;
/*     */       }
/*     */ 
/*     */       
/*     */       public void init() {}
/*     */     };
/*     */ 
/*     */   
/*     */   static final List<Pair<BlockRotation, BlockPos>> SMALL_TOWER_BRIDGE_ATTACHMENTS = Lists.newArrayList((Object[])new Pair[] { new Pair(BlockRotation.NONE, new BlockPos(1, -1, 0)), new Pair(BlockRotation.CLOCKWISE_90, new BlockPos(6, -1, 1)), new Pair(BlockRotation.COUNTERCLOCKWISE_90, new BlockPos(0, -1, 5)), new Pair(BlockRotation.CLOCKWISE_180, new BlockPos(5, -1, 6)) });
/*     */ 
/*     */   
/*     */   static final Part SMALL_TOWER = new Part()
/*     */     {
/*     */       public void init() {}
/*     */ 
/*     */       
/*     */       public boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random) {
/*  70 */         BlockRotation blockRotation = root.getPlacementData().getRotation();
/*     */         
/*  72 */         EndCityGenerator.Piece piece = root; piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(3 + random.nextInt(2), -3, 3 + random.nextInt(2)), "tower_base", blockRotation, true));
/*     */         
/*  74 */         piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 7, 0), "tower_piece", blockRotation, true));
/*  75 */         EndCityGenerator.Piece piece2 = (random.nextInt(3) == 0) ? piece : null;
/*  76 */         int i = 1 + random.nextInt(3);
/*     */         
/*  78 */         for (int j = 0; j < i; j++) {
/*  79 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 4, 0), "tower_piece", blockRotation, true));
/*  80 */           if (j < i - 1 && random.nextBoolean()) {
/*  81 */             piece2 = piece;
/*     */           }
/*     */         } 
/*     */         
/*  85 */         if (piece2 != null) {
/*  86 */           for (Pair<BlockRotation, BlockPos> pair : EndCityGenerator.SMALL_TOWER_BRIDGE_ATTACHMENTS) {
/*  87 */             if (random.nextBoolean()) {
/*     */               
/*  89 */               EndCityGenerator.Piece piece3 = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece2, (BlockPos)pair.getRight(), "bridge_end", blockRotation.rotate((BlockRotation)pair.getLeft()), true));
/*     */               
/*  91 */               EndCityGenerator.createPart(manager, EndCityGenerator.BRIDGE_PIECE, depth + 1, piece3, null, pieces, random);
/*     */             } 
/*     */           } 
/*     */           
/*  95 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "tower_top", blockRotation, true));
/*     */         }
/*  97 */         else if (depth == 7) {
/*     */ 
/*     */ 
/*     */           
/* 101 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "tower_top", blockRotation, true));
/*     */         } else {
/*     */           return EndCityGenerator.createPart(manager, EndCityGenerator.FAT_TOWER, depth + 1, piece, null, pieces, random);
/* 104 */         }  return true;
/*     */       }
/*     */     };
/*     */   static final Part BRIDGE_PIECE = new Part()
/*     */     {
/*     */       public boolean shipGenerated;
/*     */       
/*     */       public void init() {
/* 112 */         this.shipGenerated = false;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random) {
/* 117 */         BlockRotation blockRotation = root.getPlacementData().getRotation();
/* 118 */         int i = random.nextInt(4) + 1;
/*     */         
/* 120 */         EndCityGenerator.Piece piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, root, new BlockPos(0, 0, -4), "bridge_piece", blockRotation, true));
/*     */         
/* 122 */         piece.setChainLength(-1);
/* 123 */         int j = 0;
/*     */         
/* 125 */         for (int k = 0; k < i; k++) {
/* 126 */           if (random.nextBoolean()) {
/* 127 */             piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, j, -4), "bridge_piece", blockRotation, true));
/* 128 */             j = 0;
/*     */           } else {
/* 130 */             if (random.nextBoolean()) {
/*     */               
/* 132 */               piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, j, -4), "bridge_steep_stairs", blockRotation, true));
/*     */             }
/*     */             else {
/*     */               
/* 136 */               piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, j, -8), "bridge_gentle_stairs", blockRotation, true));
/*     */             } 
/*     */ 
/*     */             
/* 140 */             j = 4;
/*     */           } 
/*     */         } 
/*     */         
/* 144 */         if (this.shipGenerated || random.nextInt(10 - depth) != 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 149 */           if (!EndCityGenerator.createPart(manager, EndCityGenerator.BUILDING, depth + 1, piece, new BlockPos(-3, j + 1, -11), pieces, random))
/* 150 */             return false; 
/*     */         } else {
/*     */           EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-8 + random.nextInt(8), j, -70 + random.nextInt(10)), "ship", blockRotation, true)); this.shipGenerated = true;
/*     */         } 
/* 154 */         piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(4, j, 0), "bridge_end", blockRotation.rotate(BlockRotation.CLOCKWISE_180), true));
/*     */         
/* 156 */         piece.setChainLength(-1);
/* 157 */         return true;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   static final List<Pair<BlockRotation, BlockPos>> FAT_TOWER_BRIDGE_ATTACHMENTS = Lists.newArrayList((Object[])new Pair[] { new Pair(BlockRotation.NONE, new BlockPos(4, -1, 0)), new Pair(BlockRotation.CLOCKWISE_90, new BlockPos(12, -1, 4)), new Pair(BlockRotation.COUNTERCLOCKWISE_90, new BlockPos(0, -1, 8)), new Pair(BlockRotation.CLOCKWISE_180, new BlockPos(8, -1, 12)) });
/*     */ 
/*     */ 
/*     */   
/*     */   static final Part FAT_TOWER = new Part()
/*     */     {
/*     */       public void init() {}
/*     */ 
/*     */ 
/*     */       
/*     */       public boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random) {
/* 173 */         BlockRotation blockRotation = root.getPlacementData().getRotation();
/*     */         
/* 175 */         EndCityGenerator.Piece piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, root, new BlockPos(-3, 4, -3), "fat_tower_base", blockRotation, true));
/*     */         
/* 177 */         piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 4, 0), "fat_tower_middle", blockRotation, true));
/*     */         
/* 179 */         for (int i = 0; i < 2 && random.nextInt(3) != 0; i++) {
/* 180 */           piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 8, 0), "fat_tower_middle", blockRotation, true));
/*     */           
/* 182 */           for (Pair<BlockRotation, BlockPos> pair : EndCityGenerator.FAT_TOWER_BRIDGE_ATTACHMENTS) {
/* 183 */             if (random.nextBoolean()) {
/*     */               
/* 185 */               EndCityGenerator.Piece piece2 = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, (BlockPos)pair.getRight(), "bridge_end", blockRotation.rotate((BlockRotation)pair.getLeft()), true));
/*     */               
/* 187 */               EndCityGenerator.createPart(manager, EndCityGenerator.BRIDGE_PIECE, depth + 1, piece2, null, pieces, random);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 192 */         piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-2, 8, -2), "fat_tower_top", blockRotation, true));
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
/* 329 */         return true;
/*     */       }
/*     */     };
/*     */   
/*     */   static Piece createPiece(StructureTemplateManager structureTemplateManager, Piece lastPiece, BlockPos relativePosition, String template, BlockRotation rotation, boolean ignoreAir) {
/*     */     Piece piece = new Piece(structureTemplateManager, template, lastPiece.getPos(), rotation, ignoreAir);
/*     */     BlockPos blockPos = lastPiece.getTemplate().transformBox(lastPiece.getPlacementData(), relativePosition, piece.getPlacementData(), BlockPos.ORIGIN);
/*     */     piece.translate(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/*     */     return piece;
/*     */   }
/*     */   
/*     */   public static void addPieces(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, List<StructurePiece> pieces, Random random) {
/*     */     FAT_TOWER.init();
/*     */     BUILDING.init();
/*     */     BRIDGE_PIECE.init();
/*     */     SMALL_TOWER.init();
/*     */     Piece piece = addPiece(pieces, new Piece(structureTemplateManager, "base_floor", pos, rotation, true));
/*     */     piece = addPiece(pieces, createPiece(structureTemplateManager, piece, new BlockPos(-1, 0, -1), "second_floor_1", rotation, false));
/*     */     piece = addPiece(pieces, createPiece(structureTemplateManager, piece, new BlockPos(-1, 4, -1), "third_floor_1", rotation, false));
/*     */     piece = addPiece(pieces, createPiece(structureTemplateManager, piece, new BlockPos(-1, 8, -1), "third_roof", rotation, true));
/*     */     createPart(structureTemplateManager, SMALL_TOWER, 1, piece, null, pieces, random);
/*     */   }
/*     */   
/*     */   static Piece addPiece(List<StructurePiece> pieces, Piece piece) {
/*     */     pieces.add(piece);
/*     */     return piece;
/*     */   }
/*     */   
/*     */   static boolean createPart(StructureTemplateManager manager, Part piece, int depth, Piece parent, BlockPos pos, List<StructurePiece> pieces, Random random) {
/*     */     if (depth > 8)
/*     */       return false; 
/*     */     List<StructurePiece> list = Lists.newArrayList();
/*     */     if (piece.create(manager, depth, parent, pos, list, random)) {
/*     */       boolean bl = false;
/*     */       int i = random.nextInt();
/*     */       for (StructurePiece structurePiece : list) {
/*     */         structurePiece.setChainLength(i);
/*     */         StructurePiece structurePiece2 = StructurePiece.firstIntersecting(pieces, structurePiece.getBoundingBox());
/*     */         if (structurePiece2 != null && structurePiece2.getChainLength() != parent.getChainLength()) {
/*     */           bl = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       if (!bl) {
/*     */         pieces.addAll(list);
/*     */         return true;
/*     */       } 
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   public static class Piece extends SimpleStructurePiece {
/*     */     public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation, boolean includeAir) {
/*     */       super(StructurePieceType.END_CITY, 0, manager, getId(template), template, createPlacementData(includeAir, rotation), pos);
/*     */     }
/*     */     
/*     */     public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/*     */       super(StructurePieceType.END_CITY, nbt, manager, id -> createPlacementData(nbtCompound.getBoolean("OW", false), nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*     */     }
/*     */     
/*     */     private static StructurePlacementData createPlacementData(boolean includeAir, BlockRotation rotation) {
/*     */       BlockIgnoreStructureProcessor blockIgnoreStructureProcessor = includeAir ? BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS : BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS;
/*     */       return (new StructurePlacementData()).setIgnoreEntities(true).addProcessor((StructureProcessor)blockIgnoreStructureProcessor).setRotation(rotation);
/*     */     }
/*     */     
/*     */     protected Identifier getId() {
/*     */       return getId(this.templateIdString);
/*     */     }
/*     */     
/*     */     private static Identifier getId(String template) {
/*     */       return Identifier.ofVanilla("end_city/" + template);
/*     */     }
/*     */     
/*     */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*     */       super.writeNbt(context, nbt);
/*     */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*     */       nbt.putBoolean("OW", (this.placementData.getProcessors().get(0) == BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS));
/*     */     }
/*     */     
/*     */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/*     */       if (metadata.startsWith("Chest")) {
/*     */         BlockPos blockPos = pos.down();
/*     */         if (boundingBox.contains((Vec3i)blockPos))
/*     */           LootableInventory.setLootTable((BlockView)world, random, blockPos, LootTables.END_CITY_TREASURE_CHEST); 
/*     */       } else if (boundingBox.contains((Vec3i)pos) && World.isValid(pos)) {
/*     */         if (metadata.startsWith("Sentry")) {
/*     */           ShulkerEntity shulkerEntity = (ShulkerEntity)EntityType.SHULKER.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/*     */           if (shulkerEntity != null) {
/*     */             shulkerEntity.setPosition(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
/*     */             world.spawnEntity((Entity)shulkerEntity);
/*     */           } 
/*     */         } else if (metadata.startsWith("Elytra")) {
/*     */           ItemFrameEntity itemFrameEntity = new ItemFrameEntity((World)world.toServerWorld(), pos, this.placementData.getRotation().rotate(Direction.SOUTH));
/*     */           itemFrameEntity.setHeldItemStack(new ItemStack((ItemConvertible)Items.ELYTRA), false);
/*     */           world.spawnEntity((Entity)itemFrameEntity);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface Part {
/*     */     void init();
/*     */     
/*     */     boolean create(StructureTemplateManager param1StructureTemplateManager, int param1Int, EndCityGenerator.Piece param1Piece, BlockPos param1BlockPos, List<StructurePiece> param1List, Random param1Random);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\EndCityGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
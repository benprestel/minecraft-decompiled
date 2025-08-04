/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.ChestBlock;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*      */ import net.minecraft.structure.processor.StructureProcessor;
/*      */ import net.minecraft.util.BlockMirror;
/*      */ import net.minecraft.util.BlockRotation;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.Pair;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class WoodlandMansionGenerator
/*      */ {
/*      */   public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, List<Piece> pieces, Random random) {
/*   40 */     MansionParameters mansionParameters = new MansionParameters(random);
/*   41 */     LayoutGenerator layoutGenerator = new LayoutGenerator(manager, random);
/*   42 */     layoutGenerator.generate(pos, rotation, pieces, mansionParameters);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static class FirstFloorRoomPool
/*      */     extends RoomPool
/*      */   {
/*      */     public String getSmallRoom(Random random) {
/*   51 */       return "1x1_a" + random.nextInt(5) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getSmallSecretRoom(Random random) {
/*   56 */       return "1x1_as" + random.nextInt(4) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumFunctionalRoom(Random random, boolean staircase) {
/*   61 */       return "1x2_a" + random.nextInt(9) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumGenericRoom(Random random, boolean staircase) {
/*   66 */       return "1x2_b" + random.nextInt(5) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumSecretRoom(Random random) {
/*   71 */       return "1x2_s" + random.nextInt(2) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getBigRoom(Random random) {
/*   76 */       return "2x2_a" + random.nextInt(4) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getBigSecretRoom(Random random) {
/*   81 */       return "2x2_s1";
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private static class FlagMatrix
/*      */   {
/*      */     private final int[][] array;
/*      */     
/*      */     final int n;
/*      */     
/*      */     final int m;
/*      */     private final int fallback;
/*      */     
/*      */     public FlagMatrix(int n, int m, int fallback) {
/*   96 */       this.n = n;
/*   97 */       this.m = m;
/*   98 */       this.fallback = fallback;
/*   99 */       this.array = new int[n][m];
/*      */     }
/*      */     
/*      */     public void set(int i, int j, int value) {
/*  103 */       if (i >= 0 && i < this.n && j >= 0 && j < this.m) {
/*  104 */         this.array[i][j] = value;
/*      */       }
/*      */     }
/*      */     
/*      */     public void fill(int i0, int j0, int i1, int j1, int value) {
/*  109 */       for (int i = j0; i <= j1; i++) {
/*  110 */         for (int j = i0; j <= i1; j++) {
/*  111 */           set(j, i, value);
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*      */     public int get(int i, int j) {
/*  117 */       return (i >= 0 && i < this.n && j >= 0 && j < this.m) ? this.array[i][j] : this.fallback;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void update(int i, int j, int expected, int newValue) {
/*  125 */       if (get(i, j) == expected) {
/*  126 */         set(i, j, newValue);
/*      */       }
/*      */     }
/*      */     
/*      */     public boolean anyMatchAround(int i, int j, int value) {
/*  131 */       return (get(i - 1, j) == value || get(i + 1, j) == value || get(i, j + 1) == value || get(i, j - 1) == value);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static class LayoutGenerator
/*      */   {
/*      */     private final StructureTemplateManager manager;
/*      */ 
/*      */     
/*      */     private final Random random;
/*      */ 
/*      */     
/*      */     private int entranceI;
/*      */ 
/*      */     
/*      */     private int entranceJ;
/*      */ 
/*      */     
/*      */     public LayoutGenerator(StructureTemplateManager manager, Random random) {
/*  152 */       this.manager = manager;
/*  153 */       this.random = random;
/*      */     }
/*      */     
/*      */     public void generate(BlockPos pos, BlockRotation rotation, List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.MansionParameters parameters) {
/*  157 */       WoodlandMansionGenerator.GenerationPiece generationPiece = new WoodlandMansionGenerator.GenerationPiece();
/*  158 */       generationPiece.position = pos;
/*  159 */       generationPiece.rotation = rotation;
/*  160 */       generationPiece.template = "wall_flat";
/*  161 */       WoodlandMansionGenerator.GenerationPiece generationPiece2 = new WoodlandMansionGenerator.GenerationPiece();
/*  162 */       addEntrance(pieces, generationPiece);
/*  163 */       generationPiece2.position = generationPiece.position.up(8);
/*  164 */       generationPiece2.rotation = generationPiece.rotation;
/*  165 */       generationPiece2.template = "wall_window";
/*  166 */       if (!pieces.isEmpty());
/*      */ 
/*      */       
/*  169 */       WoodlandMansionGenerator.FlagMatrix flagMatrix = parameters.baseLayout;
/*  170 */       WoodlandMansionGenerator.FlagMatrix flagMatrix2 = parameters.thirdFloorLayout;
/*  171 */       this.entranceI = parameters.entranceI + 1;
/*  172 */       this.entranceJ = parameters.entranceJ + 1;
/*  173 */       int i = parameters.entranceI + 1;
/*  174 */       int j = parameters.entranceJ;
/*  175 */       addOuterWall(pieces, generationPiece, flagMatrix, Direction.SOUTH, this.entranceI, this.entranceJ, i, j);
/*  176 */       addOuterWall(pieces, generationPiece2, flagMatrix, Direction.SOUTH, this.entranceI, this.entranceJ, i, j);
/*  177 */       WoodlandMansionGenerator.GenerationPiece generationPiece3 = new WoodlandMansionGenerator.GenerationPiece();
/*  178 */       generationPiece3.position = generationPiece.position.up(19);
/*  179 */       generationPiece3.rotation = generationPiece.rotation;
/*  180 */       generationPiece3.template = "wall_window";
/*  181 */       boolean bl = false;
/*      */       
/*  183 */       for (int k = 0; k < flagMatrix2.m && !bl; k++) {
/*  184 */         for (int m = flagMatrix2.n - 1; m >= 0 && !bl; m--) {
/*  185 */           if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix2, m, k)) {
/*  186 */             generationPiece3.position = generationPiece3.position.offset(rotation.rotate(Direction.SOUTH), 8 + (k - this.entranceJ) * 8);
/*  187 */             generationPiece3.position = generationPiece3.position.offset(rotation.rotate(Direction.EAST), (m - this.entranceI) * 8);
/*  188 */             addWallPiece(pieces, generationPiece3);
/*  189 */             addOuterWall(pieces, generationPiece3, flagMatrix2, Direction.SOUTH, m, k, m, k);
/*  190 */             bl = true;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  195 */       addRoof(pieces, pos.up(16), rotation, flagMatrix, flagMatrix2);
/*  196 */       addRoof(pieces, pos.up(27), rotation, flagMatrix2, null);
/*  197 */       if (!pieces.isEmpty());
/*      */ 
/*      */       
/*  200 */       WoodlandMansionGenerator.RoomPool[] roomPools = new WoodlandMansionGenerator.RoomPool[3]; roomPools[0] = new WoodlandMansionGenerator.FirstFloorRoomPool(); roomPools[1] = new WoodlandMansionGenerator.SecondFloorRoomPool(); roomPools[2] = new WoodlandMansionGenerator.ThirdFloorRoomPool();
/*      */ 
/*      */ 
/*      */       
/*  204 */       for (int l = 0; l < 3; l++) {
/*  205 */         BlockPos blockPos = pos.up(8 * l + ((l == 2) ? 3 : 0));
/*  206 */         WoodlandMansionGenerator.FlagMatrix flagMatrix3 = parameters.roomFlagsByFloor[l];
/*  207 */         WoodlandMansionGenerator.FlagMatrix flagMatrix4 = (l == 2) ? flagMatrix2 : flagMatrix;
/*  208 */         String string = (l == 0) ? "carpet_south_1" : "carpet_south_2";
/*  209 */         String string2 = (l == 0) ? "carpet_west_1" : "carpet_west_2";
/*      */         
/*  211 */         for (int m = 0; m < flagMatrix4.m; m++) {
/*  212 */           for (int n = 0; n < flagMatrix4.n; n++) {
/*  213 */             if (flagMatrix4.get(n, m) == 1) {
/*  214 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (m - this.entranceJ) * 8);
/*  215 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.EAST), (n - this.entranceI) * 8);
/*  216 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "corridor_floor", blockPos2, rotation));
/*  217 */               if (flagMatrix4.get(n, m - 1) == 1 || (flagMatrix3.get(n, m - 1) & 0x800000) == 8388608) {
/*  218 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "carpet_north", blockPos2.offset(rotation.rotate(Direction.EAST), 1).up(), rotation));
/*      */               }
/*      */               
/*  221 */               if (flagMatrix4.get(n + 1, m) == 1 || (flagMatrix3.get(n + 1, m) & 0x800000) == 8388608) {
/*  222 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "carpet_east", blockPos2.offset(rotation.rotate(Direction.SOUTH), 1).offset(rotation.rotate(Direction.EAST), 5).up(), rotation));
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  229 */               if (flagMatrix4.get(n, m + 1) == 1 || (flagMatrix3.get(n, m + 1) & 0x800000) == 8388608) {
/*  230 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string, blockPos2.offset(rotation.rotate(Direction.SOUTH), 5).offset(rotation.rotate(Direction.WEST), 1), rotation));
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  237 */               if (flagMatrix4.get(n - 1, m) == 1 || (flagMatrix3.get(n - 1, m) & 0x800000) == 8388608) {
/*  238 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string2, blockPos2.offset(rotation.rotate(Direction.WEST), 1).offset(rotation.rotate(Direction.NORTH), 1), rotation));
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  248 */         String string3 = (l == 0) ? "indoors_wall_1" : "indoors_wall_2";
/*  249 */         String string4 = (l == 0) ? "indoors_door_1" : "indoors_door_2";
/*  250 */         List<Direction> list = Lists.newArrayList();
/*      */         
/*  252 */         for (int o = 0; o < flagMatrix4.m; o++) {
/*  253 */           for (int p = 0; p < flagMatrix4.n; p++) {
/*  254 */             boolean bl2 = (l == 2 && flagMatrix4.get(p, o) == 3);
/*  255 */             if (flagMatrix4.get(p, o) == 2 || bl2) {
/*  256 */               int q = flagMatrix3.get(p, o);
/*  257 */               int r = q & 0xF0000;
/*  258 */               int s = q & 0xFFFF;
/*  259 */               bl2 = (bl2 && (q & 0x800000) == 8388608);
/*  260 */               list.clear();
/*  261 */               if ((q & 0x200000) == 2097152) {
/*  262 */                 for (Direction direction : Direction.Type.HORIZONTAL) {
/*  263 */                   if (flagMatrix4.get(p + direction.getOffsetX(), o + direction.getOffsetZ()) == 1) {
/*  264 */                     list.add(direction);
/*      */                   }
/*      */                 } 
/*      */               }
/*      */               
/*  269 */               Direction direction2 = null;
/*  270 */               if (!list.isEmpty()) {
/*  271 */                 direction2 = list.get(this.random.nextInt(list.size()));
/*  272 */               } else if ((q & 0x100000) == 1048576) {
/*  273 */                 direction2 = Direction.UP;
/*      */               } 
/*      */               
/*  276 */               BlockPos blockPos3 = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (o - this.entranceJ) * 8);
/*  277 */               blockPos3 = blockPos3.offset(rotation.rotate(Direction.EAST), -1 + (p - this.entranceI) * 8);
/*  278 */               if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix4, p - 1, o) && !parameters.isRoomId(flagMatrix4, p - 1, o, l, s)) {
/*  279 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.WEST) ? string4 : string3, blockPos3, rotation));
/*      */               }
/*      */               
/*  282 */               if (flagMatrix4.get(p + 1, o) == 1 && !bl2) {
/*  283 */                 BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.EAST), 8);
/*  284 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.EAST) ? string4 : string3, blockPos4, rotation));
/*      */               } 
/*      */               
/*  287 */               if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix4, p, o + 1) && !parameters.isRoomId(flagMatrix4, p, o + 1, l, s)) {
/*  288 */                 BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.SOUTH), 7);
/*  289 */                 blockPos4 = blockPos4.offset(rotation.rotate(Direction.EAST), 7);
/*  290 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.SOUTH) ? string4 : string3, blockPos4, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  297 */               if (flagMatrix4.get(p, o - 1) == 1 && !bl2) {
/*  298 */                 BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.NORTH), 1);
/*  299 */                 blockPos4 = blockPos4.offset(rotation.rotate(Direction.EAST), 7);
/*  300 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.NORTH) ? string4 : string3, blockPos4, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  307 */               if (r == 65536) {
/*  308 */                 addSmallRoom(pieces, blockPos3, rotation, direction2, roomPools[l]);
/*  309 */               } else if (r == 131072 && direction2 != null) {
/*  310 */                 Direction direction3 = parameters.findConnectedRoomDirection(flagMatrix4, p, o, l, s);
/*  311 */                 boolean bl3 = ((q & 0x400000) == 4194304);
/*  312 */                 addMediumRoom(pieces, blockPos3, rotation, direction3, direction2, roomPools[l], bl3);
/*  313 */               } else if (r == 262144 && direction2 != null && direction2 != Direction.UP) {
/*  314 */                 Direction direction3 = direction2.rotateYClockwise();
/*  315 */                 if (!parameters.isRoomId(flagMatrix4, p + direction3.getOffsetX(), o + direction3.getOffsetZ(), l, s)) {
/*  316 */                   direction3 = direction3.getOpposite();
/*      */                 }
/*      */                 
/*  319 */                 addBigRoom(pieces, blockPos3, rotation, direction3, direction2, roomPools[l]);
/*  320 */               } else if (r == 262144 && direction2 == Direction.UP) {
/*  321 */                 addBigSecretRoom(pieces, blockPos3, rotation, roomPools[l]);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void addOuterWall(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece, WoodlandMansionGenerator.FlagMatrix layout, Direction direction, int startI, int startJ, int endI, int endJ) {
/*  339 */       int i = startI;
/*  340 */       int j = startJ;
/*  341 */       Direction direction2 = direction;
/*      */       
/*      */       do {
/*  344 */         if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX(), j + direction.getOffsetZ())) {
/*  345 */           turnLeft(pieces, wallPiece);
/*  346 */           direction = direction.rotateYClockwise();
/*  347 */           if (i != endI || j != endJ || direction2 != direction) {
/*  348 */             addWallPiece(pieces, wallPiece);
/*      */           }
/*  350 */         } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX(), j + direction.getOffsetZ()) && WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX() + direction.rotateYCounterclockwise().getOffsetX(), j + direction.getOffsetZ() + direction.rotateYCounterclockwise().getOffsetZ())) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  356 */           turnRight(pieces, wallPiece);
/*  357 */           i += direction.getOffsetX();
/*  358 */           j += direction.getOffsetZ();
/*  359 */           direction = direction.rotateYCounterclockwise();
/*      */         } else {
/*  361 */           i += direction.getOffsetX();
/*  362 */           j += direction.getOffsetZ();
/*  363 */           if (i != endI || j != endJ || direction2 != direction) {
/*  364 */             addWallPiece(pieces, wallPiece);
/*      */           }
/*      */         } 
/*  367 */       } while (i != endI || j != endJ || direction2 != direction);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void addRoof(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.FlagMatrix layout, @Nullable WoodlandMansionGenerator.FlagMatrix nextFloorLayout) {
/*      */       int i;
/*  377 */       for (i = 0; i < layout.m; i++) {
/*  378 */         for (int j = 0; j < layout.n; j++) {
/*  379 */           BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/*  380 */           blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/*  381 */           boolean bl = (nextFloorLayout != null && WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i));
/*  382 */           if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && !bl) {
/*  383 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof", blockPos.up(3), rotation));
/*  384 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/*  385 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/*  386 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation));
/*      */             } 
/*      */             
/*  389 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/*  390 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 0);
/*  391 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/*  392 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */             } 
/*      */             
/*  395 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  396 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/*  397 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */             } 
/*      */             
/*  400 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  401 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/*  402 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/*  403 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  409 */       if (nextFloorLayout != null) {
/*  410 */         for (i = 0; i < layout.m; i++) {
/*  411 */           for (int j = 0; j < layout.n; j++) {
/*  412 */             BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/*  413 */             blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/*  414 */             boolean bl = WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i);
/*  415 */             if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && bl) {
/*  416 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/*  417 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 7);
/*  418 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation));
/*      */               } 
/*      */               
/*  421 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/*  422 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/*  423 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/*  424 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */               } 
/*      */               
/*  427 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  428 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 0);
/*  429 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 1);
/*  430 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */               } 
/*      */               
/*  433 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  434 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/*  435 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/*  436 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */               } 
/*      */               
/*  439 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/*  440 */                 if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  441 */                   BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 7);
/*  442 */                   blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 2);
/*  443 */                   pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation));
/*      */                 } 
/*      */                 
/*  446 */                 if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  447 */                   BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 8);
/*  448 */                   blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/*  449 */                   pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */                 } 
/*      */               } 
/*      */               
/*  453 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/*  454 */                 if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  455 */                   BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 2);
/*  456 */                   blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 1);
/*  457 */                   pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */                 } 
/*      */                 
/*  460 */                 if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  461 */                   BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/*  462 */                   blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 8);
/*  463 */                   pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*      */       
/*  471 */       for (i = 0; i < layout.m; i++) {
/*  472 */         for (int j = 0; j < layout.n; j++) {
/*  473 */           BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/*  474 */           blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/*  475 */           boolean bl = (nextFloorLayout != null && WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i));
/*  476 */           if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && !bl) {
/*  477 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/*  478 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/*  479 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  480 */                 BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/*  481 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos3, rotation));
/*  482 */               } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i + 1)) {
/*  483 */                 BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 5);
/*  484 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation));
/*      */               } 
/*      */               
/*  487 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  488 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*  489 */               } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i - 1)) {
/*  490 */                 BlockPos blockPos3 = blockPos.offset(rotation.rotate(Direction.EAST), 9);
/*  491 */                 blockPos3 = blockPos3.offset(rotation.rotate(Direction.NORTH), 2);
/*  492 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */               } 
/*      */             } 
/*      */             
/*  496 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/*  497 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 0);
/*  498 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 0);
/*  499 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/*  500 */                 BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/*  501 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*  502 */               } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i + 1)) {
/*  503 */                 BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 8);
/*  504 */                 blockPos3 = blockPos3.offset(rotation.rotate(Direction.WEST), 3);
/*  505 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */               } 
/*      */               
/*  508 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/*  509 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*  510 */               } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i - 1)) {
/*  511 */                 BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 1);
/*  512 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*      */     private void addEntrance(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/*  521 */       Direction direction = wallPiece.rotation.rotate(Direction.WEST);
/*  522 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "entrance", wallPiece.position.offset(direction, 9), wallPiece.rotation));
/*  523 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 16);
/*      */     }
/*      */     
/*      */     private void addWallPiece(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/*  527 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, wallPiece.template, wallPiece.position.offset(wallPiece.rotation.rotate(Direction.EAST), 7), wallPiece.rotation));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  532 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 8);
/*      */     }
/*      */     
/*      */     private void turnLeft(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/*  536 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), -1);
/*  537 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "wall_corner", wallPiece.position, wallPiece.rotation));
/*  538 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), -7);
/*  539 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.WEST), -6);
/*  540 */       wallPiece.rotation = wallPiece.rotation.rotate(BlockRotation.CLOCKWISE_90);
/*      */     }
/*      */     
/*      */     private void turnRight(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/*  544 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 6);
/*  545 */       wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.EAST), 8);
/*  546 */       wallPiece.rotation = wallPiece.rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     private void addSmallRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction direction, WoodlandMansionGenerator.RoomPool pool) {
/*  552 */       BlockRotation blockRotation = BlockRotation.NONE;
/*  553 */       String string = pool.getSmallRoom(this.random);
/*  554 */       if (direction != Direction.EAST) {
/*  555 */         if (direction == Direction.NORTH) {
/*  556 */           blockRotation = blockRotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/*  557 */         } else if (direction == Direction.WEST) {
/*  558 */           blockRotation = blockRotation.rotate(BlockRotation.CLOCKWISE_180);
/*  559 */         } else if (direction == Direction.SOUTH) {
/*  560 */           blockRotation = blockRotation.rotate(BlockRotation.CLOCKWISE_90);
/*      */         } else {
/*  562 */           string = pool.getSmallSecretRoom(this.random);
/*      */         } 
/*      */       }
/*      */       
/*  566 */       BlockPos blockPos = StructureTemplate.applyTransformedOffset(new BlockPos(1, 0, 0), BlockMirror.NONE, blockRotation, 7, 7);
/*  567 */       blockRotation = blockRotation.rotate(rotation);
/*  568 */       blockPos = blockPos.rotate(rotation);
/*  569 */       BlockPos blockPos2 = pos.add(blockPos.getX(), 0, blockPos.getZ());
/*  570 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string, blockPos2, blockRotation));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void addMediumRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool, boolean staircase) {
/*  582 */       if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.SOUTH) {
/*  583 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  584 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation));
/*  585 */       } else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.NORTH) {
/*  586 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  587 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/*  588 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation, BlockMirror.LEFT_RIGHT));
/*      */       
/*      */       }
/*  591 */       else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.NORTH) {
/*  592 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/*  593 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/*  594 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  599 */       else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.SOUTH) {
/*  600 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/*  601 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation, BlockMirror.FRONT_BACK));
/*      */       
/*      */       }
/*  604 */       else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.EAST) {
/*  605 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  606 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90), BlockMirror.LEFT_RIGHT));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  611 */       else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.WEST) {
/*  612 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/*  613 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  618 */       else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.WEST) {
/*  619 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/*  620 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/*  621 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90), BlockMirror.FRONT_BACK));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  626 */       else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.EAST) {
/*  627 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  628 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/*  629 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  634 */       else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.NORTH) {
/*  635 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  636 */         blockPos = blockPos.offset(rotation.rotate(Direction.NORTH), 8);
/*  637 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation));
/*  638 */       } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.SOUTH) {
/*  639 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/*  640 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 14);
/*  641 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*      */       
/*      */       }
/*  644 */       else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.EAST) {
/*  645 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 15);
/*  646 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*      */       
/*      */       }
/*  649 */       else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.WEST) {
/*  650 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.WEST), 7);
/*  651 */         blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/*  652 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  657 */       else if (entranceDirection == Direction.UP && connectedRoomDirection == Direction.EAST) {
/*  658 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 15);
/*  659 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumSecretRoom(this.random), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*  660 */       } else if (entranceDirection == Direction.UP && connectedRoomDirection == Direction.SOUTH) {
/*  661 */         BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  662 */         blockPos = blockPos.offset(rotation.rotate(Direction.NORTH), 0);
/*  663 */         pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumSecretRoom(this.random), blockPos, rotation));
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void addBigRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool) {
/*  675 */       int i = 0;
/*  676 */       int j = 0;
/*  677 */       BlockRotation blockRotation = rotation;
/*  678 */       BlockMirror blockMirror = BlockMirror.NONE;
/*  679 */       if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.SOUTH) {
/*  680 */         i = -7;
/*  681 */       } else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.NORTH) {
/*  682 */         i = -7;
/*  683 */         j = 6;
/*  684 */         blockMirror = BlockMirror.LEFT_RIGHT;
/*  685 */       } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.EAST) {
/*  686 */         i = 1;
/*  687 */         j = 14;
/*  688 */         blockRotation = rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/*  689 */       } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.WEST) {
/*  690 */         i = 7;
/*  691 */         j = 14;
/*  692 */         blockRotation = rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/*  693 */         blockMirror = BlockMirror.LEFT_RIGHT;
/*  694 */       } else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.WEST) {
/*  695 */         i = 7;
/*  696 */         j = -8;
/*  697 */         blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_90);
/*  698 */       } else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.EAST) {
/*  699 */         i = 1;
/*  700 */         j = -8;
/*  701 */         blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_90);
/*  702 */         blockMirror = BlockMirror.LEFT_RIGHT;
/*  703 */       } else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.NORTH) {
/*  704 */         i = 15;
/*  705 */         j = 6;
/*  706 */         blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_180);
/*  707 */       } else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.SOUTH) {
/*  708 */         i = 15;
/*  709 */         blockMirror = BlockMirror.FRONT_BACK;
/*      */       } 
/*      */       
/*  712 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), i);
/*  713 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), j);
/*  714 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getBigRoom(this.random), blockPos, blockRotation, blockMirror));
/*      */     }
/*      */     
/*      */     private void addBigSecretRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.RoomPool pool) {
/*  718 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/*  719 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getBigSecretRoom(this.random), blockPos, rotation, BlockMirror.NONE));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static class MansionParameters
/*      */   {
/*      */     private static final int SIZE = 11;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int UNSET = 0;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int CORRIDOR = 1;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int ROOM = 2;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int STAIRCASE = 3;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int UNUSED = 4;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int OUTSIDE = 5;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int SMALL_ROOM_FLAG = 65536;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int MEDIUM_ROOM_FLAG = 131072;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int BIG_ROOM_FLAG = 262144;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int ORIGIN_CELL_FLAG = 1048576;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int ENTRANCE_CELL_FLAG = 2097152;
/*      */ 
/*      */ 
/*      */     
/*      */     private static final int STAIRCASE_CELL_FLAG = 4194304;
/*      */ 
/*      */     
/*      */     private static final int CARPET_CELL_FLAG = 8388608;
/*      */ 
/*      */     
/*      */     private static final int ROOM_SIZE_MASK = 983040;
/*      */ 
/*      */     
/*      */     private static final int ROOM_ID_MASK = 65535;
/*      */ 
/*      */     
/*      */     private final Random random;
/*      */ 
/*      */     
/*      */     final WoodlandMansionGenerator.FlagMatrix baseLayout;
/*      */ 
/*      */     
/*      */     final WoodlandMansionGenerator.FlagMatrix thirdFloorLayout;
/*      */ 
/*      */     
/*      */     final WoodlandMansionGenerator.FlagMatrix[] roomFlagsByFloor;
/*      */ 
/*      */     
/*      */     final int entranceI;
/*      */ 
/*      */     
/*      */     final int entranceJ;
/*      */ 
/*      */ 
/*      */     
/*      */     public MansionParameters(Random random) {
/*  808 */       this.random = random;
/*  809 */       int i = 11;
/*  810 */       this.entranceI = 7;
/*  811 */       this.entranceJ = 4;
/*  812 */       this.baseLayout = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  813 */       this.baseLayout.fill(this.entranceI, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 3);
/*  814 */       this.baseLayout.fill(this.entranceI - 1, this.entranceJ, this.entranceI - 1, this.entranceJ + 1, 2);
/*  815 */       this.baseLayout.fill(this.entranceI + 2, this.entranceJ - 2, this.entranceI + 3, this.entranceJ + 3, 5);
/*  816 */       this.baseLayout.fill(this.entranceI + 1, this.entranceJ - 2, this.entranceI + 1, this.entranceJ - 1, 1);
/*  817 */       this.baseLayout.fill(this.entranceI + 1, this.entranceJ + 2, this.entranceI + 1, this.entranceJ + 3, 1);
/*  818 */       this.baseLayout.set(this.entranceI - 1, this.entranceJ - 1, 1);
/*  819 */       this.baseLayout.set(this.entranceI - 1, this.entranceJ + 2, 1);
/*  820 */       this.baseLayout.fill(0, 0, 11, 1, 5);
/*  821 */       this.baseLayout.fill(0, 9, 11, 11, 5);
/*  822 */       layoutCorridor(this.baseLayout, this.entranceI, this.entranceJ - 2, Direction.WEST, 6);
/*  823 */       layoutCorridor(this.baseLayout, this.entranceI, this.entranceJ + 3, Direction.WEST, 6);
/*  824 */       layoutCorridor(this.baseLayout, this.entranceI - 2, this.entranceJ - 1, Direction.WEST, 3);
/*  825 */       layoutCorridor(this.baseLayout, this.entranceI - 2, this.entranceJ + 2, Direction.WEST, 3);
/*      */       
/*  827 */       while (adjustLayoutWithRooms(this.baseLayout));
/*      */ 
/*      */       
/*  830 */       this.roomFlagsByFloor = new WoodlandMansionGenerator.FlagMatrix[3];
/*  831 */       this.roomFlagsByFloor[0] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  832 */       this.roomFlagsByFloor[1] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  833 */       this.roomFlagsByFloor[2] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  834 */       updateRoomFlags(this.baseLayout, this.roomFlagsByFloor[0]);
/*  835 */       updateRoomFlags(this.baseLayout, this.roomFlagsByFloor[1]);
/*  836 */       this.roomFlagsByFloor[0].fill(this.entranceI + 1, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 8388608);
/*  837 */       this.roomFlagsByFloor[1].fill(this.entranceI + 1, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 8388608);
/*  838 */       this.thirdFloorLayout = new WoodlandMansionGenerator.FlagMatrix(this.baseLayout.n, this.baseLayout.m, 5);
/*  839 */       layoutThirdFloor();
/*  840 */       updateRoomFlags(this.thirdFloorLayout, this.roomFlagsByFloor[2]);
/*      */     }
/*      */     
/*      */     public static boolean isInsideMansion(WoodlandMansionGenerator.FlagMatrix layout, int i, int j) {
/*  844 */       int k = layout.get(i, j);
/*  845 */       return (k == 1 || k == 2 || k == 3 || k == 4);
/*      */     }
/*      */     
/*      */     public boolean isRoomId(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) {
/*  849 */       return ((this.roomFlagsByFloor[floor].get(i, j) & 0xFFFF) == roomId);
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public Direction findConnectedRoomDirection(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) {
/*  854 */       for (Direction direction : Direction.Type.HORIZONTAL) {
/*  855 */         if (isRoomId(layout, i + direction.getOffsetX(), j + direction.getOffsetZ(), floor, roomId)) {
/*  856 */           return direction;
/*      */         }
/*      */       } 
/*      */       
/*  860 */       return null;
/*      */     }
/*      */     
/*      */     private void layoutCorridor(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, Direction direction, int length) {
/*  864 */       if (length <= 0)
/*  865 */         return;  layout.set(i, j, 1);
/*  866 */       layout.update(i + direction.getOffsetX(), j + direction.getOffsetZ(), 0, 1);
/*      */       
/*  868 */       for (int k = 0; k < 8; k++) {
/*  869 */         Direction direction1 = Direction.fromHorizontalQuarterTurns(this.random.nextInt(4));
/*  870 */         if (direction1 != direction.getOpposite() && (direction1 != Direction.EAST || !this.random.nextBoolean())) {
/*  871 */           int l = i + direction.getOffsetX();
/*  872 */           int m = j + direction.getOffsetZ();
/*  873 */           if (layout.get(l + direction1.getOffsetX(), m + direction1.getOffsetZ()) == 0 && layout.get(l + direction1.getOffsetX() * 2, m + direction1.getOffsetZ() * 2) == 0) {
/*      */             
/*  875 */             layoutCorridor(layout, i + direction.getOffsetX() + direction1.getOffsetX(), j + direction.getOffsetZ() + direction1.getOffsetZ(), direction1, length - 1);
/*      */ 
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  883 */       Direction direction3 = direction.rotateYClockwise();
/*  884 */       Direction direction2 = direction.rotateYCounterclockwise();
/*  885 */       layout.update(i + direction3.getOffsetX(), j + direction3.getOffsetZ(), 0, 2);
/*  886 */       layout.update(i + direction2.getOffsetX(), j + direction2.getOffsetZ(), 0, 2);
/*  887 */       layout.update(i + direction.getOffsetX() + direction3.getOffsetX(), j + direction.getOffsetZ() + direction3.getOffsetZ(), 0, 2);
/*  888 */       layout.update(i + direction.getOffsetX() + direction2.getOffsetX(), j + direction.getOffsetZ() + direction2.getOffsetZ(), 0, 2);
/*  889 */       layout.update(i + direction.getOffsetX() * 2, j + direction.getOffsetZ() * 2, 0, 2);
/*  890 */       layout.update(i + direction3.getOffsetX() * 2, j + direction3.getOffsetZ() * 2, 0, 2);
/*  891 */       layout.update(i + direction2.getOffsetX() * 2, j + direction2.getOffsetZ() * 2, 0, 2);
/*      */     }
/*      */ 
/*      */     
/*      */     private boolean adjustLayoutWithRooms(WoodlandMansionGenerator.FlagMatrix layout) {
/*  896 */       boolean bl = false;
/*      */       
/*  898 */       for (int i = 0; i < layout.m; i++) {
/*  899 */         for (int j = 0; j < layout.n; j++) {
/*  900 */           if (layout.get(j, i) == 0) {
/*  901 */             int k = 0;
/*  902 */             k += isInsideMansion(layout, j + 1, i) ? 1 : 0;
/*  903 */             k += isInsideMansion(layout, j - 1, i) ? 1 : 0;
/*  904 */             k += isInsideMansion(layout, j, i + 1) ? 1 : 0;
/*  905 */             k += isInsideMansion(layout, j, i - 1) ? 1 : 0;
/*  906 */             if (k >= 3) {
/*  907 */               layout.set(j, i, 2);
/*  908 */               bl = true;
/*  909 */             } else if (k == 2) {
/*  910 */               int l = 0;
/*  911 */               l += isInsideMansion(layout, j + 1, i + 1) ? 1 : 0;
/*  912 */               l += isInsideMansion(layout, j - 1, i + 1) ? 1 : 0;
/*  913 */               l += isInsideMansion(layout, j + 1, i - 1) ? 1 : 0;
/*  914 */               l += isInsideMansion(layout, j - 1, i - 1) ? 1 : 0;
/*  915 */               if (l <= 1) {
/*  916 */                 layout.set(j, i, 2);
/*  917 */                 bl = true;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  924 */       return bl;
/*      */     }
/*      */     
/*      */     private void layoutThirdFloor() {
/*  928 */       List<Pair<Integer, Integer>> list = Lists.newArrayList();
/*  929 */       WoodlandMansionGenerator.FlagMatrix flagMatrix = this.roomFlagsByFloor[1];
/*      */       
/*  931 */       for (int i = 0; i < this.thirdFloorLayout.m; i++) {
/*  932 */         for (int k = 0; k < this.thirdFloorLayout.n; k++) {
/*  933 */           int i1 = flagMatrix.get(k, i);
/*  934 */           int i2 = i1 & 0xF0000;
/*  935 */           if (i2 == 131072 && (i1 & 0x200000) == 2097152) {
/*  936 */             list.add(new Pair(Integer.valueOf(k), Integer.valueOf(i)));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  941 */       if (list.isEmpty()) {
/*  942 */         this.thirdFloorLayout.fill(0, 0, this.thirdFloorLayout.n, this.thirdFloorLayout.m, 5); return;
/*      */       } 
/*  944 */       Pair<Integer, Integer> pair = list.get(this.random.nextInt(list.size()));
/*  945 */       int j = flagMatrix.get(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue());
/*  946 */       flagMatrix.set(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), j | 0x400000);
/*  947 */       Direction direction = findConnectedRoomDirection(this.baseLayout, ((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), 1, j & 0xFFFF);
/*  948 */       int l = ((Integer)pair.getLeft()).intValue() + direction.getOffsetX();
/*  949 */       int m = ((Integer)pair.getRight()).intValue() + direction.getOffsetZ();
/*      */       
/*  951 */       for (int n = 0; n < this.thirdFloorLayout.m; n++) {
/*  952 */         for (int o = 0; o < this.thirdFloorLayout.n; o++) {
/*  953 */           if (!isInsideMansion(this.baseLayout, o, n)) {
/*  954 */             this.thirdFloorLayout.set(o, n, 5);
/*  955 */           } else if (o == ((Integer)pair.getLeft()).intValue() && n == ((Integer)pair.getRight()).intValue()) {
/*  956 */             this.thirdFloorLayout.set(o, n, 3);
/*  957 */           } else if (o == l && n == m) {
/*  958 */             this.thirdFloorLayout.set(o, n, 3);
/*  959 */             this.roomFlagsByFloor[2].set(o, n, 8388608);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  964 */       List<Direction> list2 = Lists.newArrayList();
/*      */       
/*  966 */       for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  967 */         if (this.thirdFloorLayout.get(l + direction2.getOffsetX(), m + direction2.getOffsetZ()) == 0) {
/*  968 */           list2.add(direction2);
/*      */         }
/*      */       } 
/*      */       
/*  972 */       if (list2.isEmpty()) {
/*  973 */         this.thirdFloorLayout.fill(0, 0, this.thirdFloorLayout.n, this.thirdFloorLayout.m, 5);
/*  974 */         flagMatrix.set(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), j); return;
/*      */       } 
/*  976 */       Direction direction3 = list2.get(this.random.nextInt(list2.size()));
/*  977 */       layoutCorridor(this.thirdFloorLayout, l + direction3.getOffsetX(), m + direction3.getOffsetZ(), direction3, 4);
/*      */       
/*  979 */       while (adjustLayoutWithRooms(this.thirdFloorLayout));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void updateRoomFlags(WoodlandMansionGenerator.FlagMatrix layout, WoodlandMansionGenerator.FlagMatrix roomFlags) {
/*  986 */       ObjectArrayList<Pair<Integer, Integer>> objectArrayList = new ObjectArrayList();
/*      */       int i;
/*  988 */       for (i = 0; i < layout.m; i++) {
/*  989 */         for (int j = 0; j < layout.n; j++) {
/*  990 */           if (layout.get(j, i) == 2) {
/*  991 */             objectArrayList.add(new Pair(Integer.valueOf(j), Integer.valueOf(i)));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  996 */       Util.shuffle((List)objectArrayList, this.random);
/*  997 */       i = 10;
/*      */       
/*  999 */       for (ObjectListIterator<Pair<Integer, Integer>> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { Pair<Integer, Integer> pair = objectListIterator.next();
/* 1000 */         int k = ((Integer)pair.getLeft()).intValue();
/* 1001 */         int l = ((Integer)pair.getRight()).intValue();
/* 1002 */         if (roomFlags.get(k, l) == 0) {
/* 1003 */           int m = k;
/* 1004 */           int n = k;
/* 1005 */           int o = l;
/* 1006 */           int p = l;
/* 1007 */           int q = 65536;
/* 1008 */           if (roomFlags.get(k + 1, l) == 0 && roomFlags.get(k, l + 1) == 0 && roomFlags.get(k + 1, l + 1) == 0 && layout
/*      */ 
/*      */             
/* 1011 */             .get(k + 1, l) == 2 && layout.get(k, l + 1) == 2 && layout.get(k + 1, l + 1) == 2) {
/*      */ 
/*      */             
/* 1014 */             n++;
/* 1015 */             p++;
/* 1016 */             q = 262144;
/* 1017 */           } else if (roomFlags.get(k - 1, l) == 0 && roomFlags.get(k, l + 1) == 0 && roomFlags.get(k - 1, l + 1) == 0 && layout
/*      */ 
/*      */             
/* 1020 */             .get(k - 1, l) == 2 && layout.get(k, l + 1) == 2 && layout.get(k - 1, l + 1) == 2) {
/*      */ 
/*      */             
/* 1023 */             m--;
/* 1024 */             p++;
/* 1025 */             q = 262144;
/* 1026 */           } else if (roomFlags.get(k - 1, l) == 0 && roomFlags.get(k, l - 1) == 0 && roomFlags.get(k - 1, l - 1) == 0 && layout
/*      */ 
/*      */             
/* 1029 */             .get(k - 1, l) == 2 && layout.get(k, l - 1) == 2 && layout.get(k - 1, l - 1) == 2) {
/*      */ 
/*      */             
/* 1032 */             m--;
/* 1033 */             o--;
/* 1034 */             q = 262144;
/* 1035 */           } else if (roomFlags.get(k + 1, l) == 0 && layout.get(k + 1, l) == 2) {
/* 1036 */             n++;
/* 1037 */             q = 131072;
/* 1038 */           } else if (roomFlags.get(k, l + 1) == 0 && layout.get(k, l + 1) == 2) {
/* 1039 */             p++;
/* 1040 */             q = 131072;
/* 1041 */           } else if (roomFlags.get(k - 1, l) == 0 && layout.get(k - 1, l) == 2) {
/* 1042 */             m--;
/* 1043 */             q = 131072;
/* 1044 */           } else if (roomFlags.get(k, l - 1) == 0 && layout.get(k, l - 1) == 2) {
/* 1045 */             o--;
/* 1046 */             q = 131072;
/*      */           } 
/*      */           
/* 1049 */           int r = this.random.nextBoolean() ? m : n;
/* 1050 */           int s = this.random.nextBoolean() ? o : p;
/* 1051 */           int t = 2097152;
/* 1052 */           if (!layout.anyMatchAround(r, s, 1)) {
/* 1053 */             r = (r == m) ? n : m;
/* 1054 */             s = (s == o) ? p : o;
/* 1055 */             if (!layout.anyMatchAround(r, s, 1)) {
/* 1056 */               s = (s == o) ? p : o;
/* 1057 */               if (!layout.anyMatchAround(r, s, 1)) {
/* 1058 */                 r = (r == m) ? n : m;
/* 1059 */                 s = (s == o) ? p : o;
/* 1060 */                 if (!layout.anyMatchAround(r, s, 1)) {
/* 1061 */                   t = 0;
/* 1062 */                   r = m;
/* 1063 */                   s = o;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           
/* 1069 */           for (int u = o; u <= p; u++) {
/* 1070 */             for (int v = m; v <= n; v++) {
/* 1071 */               if (v == r && u == s) {
/* 1072 */                 roomFlags.set(v, u, 0x100000 | t | q | i);
/*      */               } else {
/* 1074 */                 roomFlags.set(v, u, q | i);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           
/* 1079 */           i++;
/*      */         }  }
/*      */     
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Piece extends SimpleStructurePiece {
/*      */     public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation) {
/* 1087 */       this(manager, template, pos, rotation, BlockMirror.NONE);
/*      */     }
/*      */     
/*      */     public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation, BlockMirror mirror) {
/* 1091 */       super(StructurePieceType.WOODLAND_MANSION, 0, manager, getId(template), template, createPlacementData(mirror, rotation), pos);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/* 1100 */       super(StructurePieceType.WOODLAND_MANSION, nbt, manager, id -> createPlacementData(nbtCompound.get("Mi", BlockMirror.ENUM_NAME_CODEC).orElseThrow(), nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected Identifier getId() {
/* 1107 */       return getId(this.templateIdString);
/*      */     }
/*      */     
/*      */     private static Identifier getId(String identifier) {
/* 1111 */       return Identifier.ofVanilla("woodland_mansion/" + identifier);
/*      */     }
/*      */ 
/*      */     
/*      */     private static StructurePlacementData createPlacementData(BlockMirror mirror, BlockRotation rotation) {
/* 1116 */       return (new StructurePlacementData()).setIgnoreEntities(true).setRotation(rotation).setMirror(mirror).addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1124 */       super.writeNbt(context, nbt);
/* 1125 */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/* 1126 */       nbt.put("Mi", BlockMirror.ENUM_NAME_CODEC, this.placementData.getMirror());
/*      */     }
/*      */ 
/*      */     
/*      */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 1131 */       if (metadata.startsWith("Chest")) {
/* 1132 */         BlockRotation blockRotation = this.placementData.getRotation();
/* 1133 */         BlockState blockState = Blocks.CHEST.getDefaultState();
/* 1134 */         if ("ChestWest".equals(metadata)) {
/* 1135 */           blockState = (BlockState)blockState.with((Property)ChestBlock.FACING, (Comparable)blockRotation.rotate(Direction.WEST));
/* 1136 */         } else if ("ChestEast".equals(metadata)) {
/* 1137 */           blockState = (BlockState)blockState.with((Property)ChestBlock.FACING, (Comparable)blockRotation.rotate(Direction.EAST));
/* 1138 */         } else if ("ChestSouth".equals(metadata)) {
/* 1139 */           blockState = (BlockState)blockState.with((Property)ChestBlock.FACING, (Comparable)blockRotation.rotate(Direction.SOUTH));
/* 1140 */         } else if ("ChestNorth".equals(metadata)) {
/* 1141 */           blockState = (BlockState)blockState.with((Property)ChestBlock.FACING, (Comparable)blockRotation.rotate(Direction.NORTH));
/*      */         } 
/*      */         
/* 1144 */         addChest(world, boundingBox, random, pos, LootTables.WOODLAND_MANSION_CHEST, blockState);
/*      */       } else {
/* 1146 */         int i, j; List<MobEntity> list = new ArrayList<>();
/* 1147 */         switch (metadata) {
/*      */           case "Mage":
/* 1149 */             list.add((MobEntity)EntityType.EVOKER.create((World)world.toServerWorld(), SpawnReason.STRUCTURE));
/*      */             break;
/*      */           case "Warrior":
/* 1152 */             list.add((MobEntity)EntityType.VINDICATOR.create((World)world.toServerWorld(), SpawnReason.STRUCTURE));
/*      */             break;
/*      */           case "Group of Allays":
/* 1155 */             i = world.getRandom().nextInt(3) + 1;
/*      */             
/* 1157 */             for (j = 0; j < i; j++) {
/* 1158 */               list.add((MobEntity)EntityType.ALLAY.create((World)world.toServerWorld(), SpawnReason.STRUCTURE));
/*      */             }
/*      */             break;
/*      */           
/*      */           default:
/*      */             return;
/*      */         } 
/* 1165 */         for (MobEntity mobEntity : list) {
/* 1166 */           if (mobEntity == null)
/* 1167 */             continue;  mobEntity.setPersistent();
/* 1168 */           mobEntity.refreshPositionAndAngles(pos, 0.0F, 0.0F);
/* 1169 */           mobEntity.initialize(world, world.getLocalDifficulty(mobEntity.getBlockPos()), SpawnReason.STRUCTURE, null);
/* 1170 */           world.spawnEntityAndPassengers((Entity)mobEntity);
/* 1171 */           world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static class SecondFloorRoomPool
/*      */     extends RoomPool
/*      */   {
/*      */     public String getSmallRoom(Random random) {
/* 1203 */       return "1x1_b" + random.nextInt(5) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getSmallSecretRoom(Random random) {
/* 1208 */       return "1x1_as" + random.nextInt(4) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumFunctionalRoom(Random random, boolean staircase) {
/* 1213 */       if (staircase) return "1x2_c_stairs";  return "1x2_c" + random.nextInt(4) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumGenericRoom(Random random, boolean staircase) {
/* 1218 */       if (staircase) return "1x2_d_stairs";  return "1x2_d" + random.nextInt(5) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getMediumSecretRoom(Random random) {
/* 1223 */       return "1x2_se" + random.nextInt(1) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getBigRoom(Random random) {
/* 1228 */       return "2x2_b" + random.nextInt(5) + 1;
/*      */     }
/*      */ 
/*      */     
/*      */     public String getBigSecretRoom(Random random) {
/* 1233 */       return "2x2_s1";
/*      */     }
/*      */   }
/*      */   
/*      */   private static class ThirdFloorRoomPool extends SecondFloorRoomPool {}
/*      */   
/*      */   private static abstract class RoomPool {
/*      */     public abstract String getSmallRoom(Random param1Random);
/*      */     
/*      */     public abstract String getSmallSecretRoom(Random param1Random);
/*      */     
/*      */     public abstract String getMediumFunctionalRoom(Random param1Random, boolean param1Boolean);
/*      */     
/*      */     public abstract String getMediumGenericRoom(Random param1Random, boolean param1Boolean);
/*      */     
/*      */     public abstract String getMediumSecretRoom(Random param1Random);
/*      */     
/*      */     public abstract String getBigRoom(Random param1Random);
/*      */     
/*      */     public abstract String getBigSecretRoom(Random param1Random);
/*      */   }
/*      */   
/*      */   private static class GenerationPiece {
/*      */     public BlockRotation rotation;
/*      */     public BlockPos position;
/*      */     public String template;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
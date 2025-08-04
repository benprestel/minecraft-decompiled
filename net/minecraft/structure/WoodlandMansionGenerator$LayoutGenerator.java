/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ class LayoutGenerator
/*     */ {
/*     */   private final StructureTemplateManager manager;
/*     */   private final Random random;
/*     */   private int entranceI;
/*     */   private int entranceJ;
/*     */   
/*     */   public LayoutGenerator(StructureTemplateManager manager, Random random) {
/* 152 */     this.manager = manager;
/* 153 */     this.random = random;
/*     */   }
/*     */   
/*     */   public void generate(BlockPos pos, BlockRotation rotation, List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.MansionParameters parameters) {
/* 157 */     WoodlandMansionGenerator.GenerationPiece generationPiece = new WoodlandMansionGenerator.GenerationPiece();
/* 158 */     generationPiece.position = pos;
/* 159 */     generationPiece.rotation = rotation;
/* 160 */     generationPiece.template = "wall_flat";
/* 161 */     WoodlandMansionGenerator.GenerationPiece generationPiece2 = new WoodlandMansionGenerator.GenerationPiece();
/* 162 */     addEntrance(pieces, generationPiece);
/* 163 */     generationPiece2.position = generationPiece.position.up(8);
/* 164 */     generationPiece2.rotation = generationPiece.rotation;
/* 165 */     generationPiece2.template = "wall_window";
/* 166 */     if (!pieces.isEmpty());
/*     */ 
/*     */     
/* 169 */     WoodlandMansionGenerator.FlagMatrix flagMatrix = parameters.baseLayout;
/* 170 */     WoodlandMansionGenerator.FlagMatrix flagMatrix2 = parameters.thirdFloorLayout;
/* 171 */     this.entranceI = parameters.entranceI + 1;
/* 172 */     this.entranceJ = parameters.entranceJ + 1;
/* 173 */     int i = parameters.entranceI + 1;
/* 174 */     int j = parameters.entranceJ;
/* 175 */     addOuterWall(pieces, generationPiece, flagMatrix, Direction.SOUTH, this.entranceI, this.entranceJ, i, j);
/* 176 */     addOuterWall(pieces, generationPiece2, flagMatrix, Direction.SOUTH, this.entranceI, this.entranceJ, i, j);
/* 177 */     WoodlandMansionGenerator.GenerationPiece generationPiece3 = new WoodlandMansionGenerator.GenerationPiece();
/* 178 */     generationPiece3.position = generationPiece.position.up(19);
/* 179 */     generationPiece3.rotation = generationPiece.rotation;
/* 180 */     generationPiece3.template = "wall_window";
/* 181 */     boolean bl = false;
/*     */     
/* 183 */     for (int k = 0; k < flagMatrix2.m && !bl; k++) {
/* 184 */       for (int m = flagMatrix2.n - 1; m >= 0 && !bl; m--) {
/* 185 */         if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix2, m, k)) {
/* 186 */           generationPiece3.position = generationPiece3.position.offset(rotation.rotate(Direction.SOUTH), 8 + (k - this.entranceJ) * 8);
/* 187 */           generationPiece3.position = generationPiece3.position.offset(rotation.rotate(Direction.EAST), (m - this.entranceI) * 8);
/* 188 */           addWallPiece(pieces, generationPiece3);
/* 189 */           addOuterWall(pieces, generationPiece3, flagMatrix2, Direction.SOUTH, m, k, m, k);
/* 190 */           bl = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 195 */     addRoof(pieces, pos.up(16), rotation, flagMatrix, flagMatrix2);
/* 196 */     addRoof(pieces, pos.up(27), rotation, flagMatrix2, null);
/* 197 */     if (!pieces.isEmpty());
/*     */ 
/*     */     
/* 200 */     WoodlandMansionGenerator.RoomPool[] roomPools = new WoodlandMansionGenerator.RoomPool[3]; roomPools[0] = new WoodlandMansionGenerator.FirstFloorRoomPool(); roomPools[1] = new WoodlandMansionGenerator.SecondFloorRoomPool(); roomPools[2] = new WoodlandMansionGenerator.ThirdFloorRoomPool();
/*     */ 
/*     */ 
/*     */     
/* 204 */     for (int l = 0; l < 3; l++) {
/* 205 */       BlockPos blockPos = pos.up(8 * l + ((l == 2) ? 3 : 0));
/* 206 */       WoodlandMansionGenerator.FlagMatrix flagMatrix3 = parameters.roomFlagsByFloor[l];
/* 207 */       WoodlandMansionGenerator.FlagMatrix flagMatrix4 = (l == 2) ? flagMatrix2 : flagMatrix;
/* 208 */       String string = (l == 0) ? "carpet_south_1" : "carpet_south_2";
/* 209 */       String string2 = (l == 0) ? "carpet_west_1" : "carpet_west_2";
/*     */       
/* 211 */       for (int m = 0; m < flagMatrix4.m; m++) {
/* 212 */         for (int n = 0; n < flagMatrix4.n; n++) {
/* 213 */           if (flagMatrix4.get(n, m) == 1) {
/* 214 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (m - this.entranceJ) * 8);
/* 215 */             blockPos2 = blockPos2.offset(rotation.rotate(Direction.EAST), (n - this.entranceI) * 8);
/* 216 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "corridor_floor", blockPos2, rotation));
/* 217 */             if (flagMatrix4.get(n, m - 1) == 1 || (flagMatrix3.get(n, m - 1) & 0x800000) == 8388608) {
/* 218 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "carpet_north", blockPos2.offset(rotation.rotate(Direction.EAST), 1).up(), rotation));
/*     */             }
/*     */             
/* 221 */             if (flagMatrix4.get(n + 1, m) == 1 || (flagMatrix3.get(n + 1, m) & 0x800000) == 8388608) {
/* 222 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "carpet_east", blockPos2.offset(rotation.rotate(Direction.SOUTH), 1).offset(rotation.rotate(Direction.EAST), 5).up(), rotation));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 229 */             if (flagMatrix4.get(n, m + 1) == 1 || (flagMatrix3.get(n, m + 1) & 0x800000) == 8388608) {
/* 230 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string, blockPos2.offset(rotation.rotate(Direction.SOUTH), 5).offset(rotation.rotate(Direction.WEST), 1), rotation));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 237 */             if (flagMatrix4.get(n - 1, m) == 1 || (flagMatrix3.get(n - 1, m) & 0x800000) == 8388608) {
/* 238 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string2, blockPos2.offset(rotation.rotate(Direction.WEST), 1).offset(rotation.rotate(Direction.NORTH), 1), rotation));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 248 */       String string3 = (l == 0) ? "indoors_wall_1" : "indoors_wall_2";
/* 249 */       String string4 = (l == 0) ? "indoors_door_1" : "indoors_door_2";
/* 250 */       List<Direction> list = Lists.newArrayList();
/*     */       
/* 252 */       for (int o = 0; o < flagMatrix4.m; o++) {
/* 253 */         for (int p = 0; p < flagMatrix4.n; p++) {
/* 254 */           boolean bl2 = (l == 2 && flagMatrix4.get(p, o) == 3);
/* 255 */           if (flagMatrix4.get(p, o) == 2 || bl2) {
/* 256 */             int q = flagMatrix3.get(p, o);
/* 257 */             int r = q & 0xF0000;
/* 258 */             int s = q & 0xFFFF;
/* 259 */             bl2 = (bl2 && (q & 0x800000) == 8388608);
/* 260 */             list.clear();
/* 261 */             if ((q & 0x200000) == 2097152) {
/* 262 */               for (Direction direction : Direction.Type.HORIZONTAL) {
/* 263 */                 if (flagMatrix4.get(p + direction.getOffsetX(), o + direction.getOffsetZ()) == 1) {
/* 264 */                   list.add(direction);
/*     */                 }
/*     */               } 
/*     */             }
/*     */             
/* 269 */             Direction direction2 = null;
/* 270 */             if (!list.isEmpty()) {
/* 271 */               direction2 = list.get(this.random.nextInt(list.size()));
/* 272 */             } else if ((q & 0x100000) == 1048576) {
/* 273 */               direction2 = Direction.UP;
/*     */             } 
/*     */             
/* 276 */             BlockPos blockPos3 = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (o - this.entranceJ) * 8);
/* 277 */             blockPos3 = blockPos3.offset(rotation.rotate(Direction.EAST), -1 + (p - this.entranceI) * 8);
/* 278 */             if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix4, p - 1, o) && !parameters.isRoomId(flagMatrix4, p - 1, o, l, s)) {
/* 279 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.WEST) ? string4 : string3, blockPos3, rotation));
/*     */             }
/*     */             
/* 282 */             if (flagMatrix4.get(p + 1, o) == 1 && !bl2) {
/* 283 */               BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.EAST), 8);
/* 284 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.EAST) ? string4 : string3, blockPos4, rotation));
/*     */             } 
/*     */             
/* 287 */             if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(flagMatrix4, p, o + 1) && !parameters.isRoomId(flagMatrix4, p, o + 1, l, s)) {
/* 288 */               BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.SOUTH), 7);
/* 289 */               blockPos4 = blockPos4.offset(rotation.rotate(Direction.EAST), 7);
/* 290 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.SOUTH) ? string4 : string3, blockPos4, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 297 */             if (flagMatrix4.get(p, o - 1) == 1 && !bl2) {
/* 298 */               BlockPos blockPos4 = blockPos3.offset(rotation.rotate(Direction.NORTH), 1);
/* 299 */               blockPos4 = blockPos4.offset(rotation.rotate(Direction.EAST), 7);
/* 300 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, (direction2 == Direction.NORTH) ? string4 : string3, blockPos4, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 307 */             if (r == 65536) {
/* 308 */               addSmallRoom(pieces, blockPos3, rotation, direction2, roomPools[l]);
/* 309 */             } else if (r == 131072 && direction2 != null) {
/* 310 */               Direction direction3 = parameters.findConnectedRoomDirection(flagMatrix4, p, o, l, s);
/* 311 */               boolean bl3 = ((q & 0x400000) == 4194304);
/* 312 */               addMediumRoom(pieces, blockPos3, rotation, direction3, direction2, roomPools[l], bl3);
/* 313 */             } else if (r == 262144 && direction2 != null && direction2 != Direction.UP) {
/* 314 */               Direction direction3 = direction2.rotateYClockwise();
/* 315 */               if (!parameters.isRoomId(flagMatrix4, p + direction3.getOffsetX(), o + direction3.getOffsetZ(), l, s)) {
/* 316 */                 direction3 = direction3.getOpposite();
/*     */               }
/*     */               
/* 319 */               addBigRoom(pieces, blockPos3, rotation, direction3, direction2, roomPools[l]);
/* 320 */             } else if (r == 262144 && direction2 == Direction.UP) {
/* 321 */               addBigSecretRoom(pieces, blockPos3, rotation, roomPools[l]);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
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
/*     */   private void addOuterWall(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece, WoodlandMansionGenerator.FlagMatrix layout, Direction direction, int startI, int startJ, int endI, int endJ) {
/* 339 */     int i = startI;
/* 340 */     int j = startJ;
/* 341 */     Direction direction2 = direction;
/*     */     
/*     */     do {
/* 344 */       if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX(), j + direction.getOffsetZ())) {
/* 345 */         turnLeft(pieces, wallPiece);
/* 346 */         direction = direction.rotateYClockwise();
/* 347 */         if (i != endI || j != endJ || direction2 != direction) {
/* 348 */           addWallPiece(pieces, wallPiece);
/*     */         }
/* 350 */       } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX(), j + direction.getOffsetZ()) && WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, i + direction.getOffsetX() + direction.rotateYCounterclockwise().getOffsetX(), j + direction.getOffsetZ() + direction.rotateYCounterclockwise().getOffsetZ())) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 356 */         turnRight(pieces, wallPiece);
/* 357 */         i += direction.getOffsetX();
/* 358 */         j += direction.getOffsetZ();
/* 359 */         direction = direction.rotateYCounterclockwise();
/*     */       } else {
/* 361 */         i += direction.getOffsetX();
/* 362 */         j += direction.getOffsetZ();
/* 363 */         if (i != endI || j != endJ || direction2 != direction) {
/* 364 */           addWallPiece(pieces, wallPiece);
/*     */         }
/*     */       } 
/* 367 */     } while (i != endI || j != endJ || direction2 != direction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addRoof(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.FlagMatrix layout, @Nullable WoodlandMansionGenerator.FlagMatrix nextFloorLayout) {
/*     */     int i;
/* 377 */     for (i = 0; i < layout.m; i++) {
/* 378 */       for (int j = 0; j < layout.n; j++) {
/* 379 */         BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/* 380 */         blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/* 381 */         boolean bl = (nextFloorLayout != null && WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i));
/* 382 */         if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && !bl) {
/* 383 */           pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof", blockPos.up(3), rotation));
/* 384 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/* 385 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/* 386 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation));
/*     */           } 
/*     */           
/* 389 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/* 390 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 0);
/* 391 */             blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/* 392 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */           } 
/*     */           
/* 395 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 396 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/* 397 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */           } 
/*     */           
/* 400 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 401 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/* 402 */             blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/* 403 */             pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_front", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 409 */     if (nextFloorLayout != null) {
/* 410 */       for (i = 0; i < layout.m; i++) {
/* 411 */         for (int j = 0; j < layout.n; j++) {
/* 412 */           BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/* 413 */           blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/* 414 */           boolean bl = WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i);
/* 415 */           if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && bl) {
/* 416 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/* 417 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 7);
/* 418 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation));
/*     */             } 
/*     */             
/* 421 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/* 422 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/* 423 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/* 424 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */             } 
/*     */             
/* 427 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 428 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 0);
/* 429 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 1);
/* 430 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */             } 
/*     */             
/* 433 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 434 */               BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/* 435 */               blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/* 436 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */             } 
/*     */             
/* 439 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/* 440 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 441 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 7);
/* 442 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 2);
/* 443 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation));
/*     */               } 
/*     */               
/* 446 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 447 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 8);
/* 448 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 7);
/* 449 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */               } 
/*     */             } 
/*     */             
/* 453 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/* 454 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 455 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 2);
/* 456 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.NORTH), 1);
/* 457 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */               } 
/*     */               
/* 460 */               if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 461 */                 BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.WEST), 1);
/* 462 */                 blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 8);
/* 463 */                 pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "small_wall_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 471 */     for (i = 0; i < layout.m; i++) {
/* 472 */       for (int j = 0; j < layout.n; j++) {
/* 473 */         BlockPos blockPos = pos; blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 8 + (i - this.entranceJ) * 8);
/* 474 */         blockPos = blockPos.offset(rotation.rotate(Direction.EAST), (j - this.entranceI) * 8);
/* 475 */         boolean bl = (nextFloorLayout != null && WoodlandMansionGenerator.MansionParameters.isInsideMansion(nextFloorLayout, j, i));
/* 476 */         if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i) && !bl) {
/* 477 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i)) {
/* 478 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 6);
/* 479 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 480 */               BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/* 481 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos3, rotation));
/* 482 */             } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i + 1)) {
/* 483 */               BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 5);
/* 484 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation));
/*     */             } 
/*     */             
/* 487 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 488 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos2, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/* 489 */             } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j + 1, i - 1)) {
/* 490 */               BlockPos blockPos3 = blockPos.offset(rotation.rotate(Direction.EAST), 9);
/* 491 */               blockPos3 = blockPos3.offset(rotation.rotate(Direction.NORTH), 2);
/* 492 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */             } 
/*     */           } 
/*     */           
/* 496 */           if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i)) {
/* 497 */             BlockPos blockPos2 = blockPos.offset(rotation.rotate(Direction.EAST), 0);
/* 498 */             blockPos2 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 0);
/* 499 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i + 1)) {
/* 500 */               BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 6);
/* 501 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/* 502 */             } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i + 1)) {
/* 503 */               BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 8);
/* 504 */               blockPos3 = blockPos3.offset(rotation.rotate(Direction.WEST), 3);
/* 505 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */             } 
/*     */             
/* 508 */             if (!WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j, i - 1)) {
/* 509 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_corner", blockPos2, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/* 510 */             } else if (WoodlandMansionGenerator.MansionParameters.isInsideMansion(layout, j - 1, i - 1)) {
/* 511 */               BlockPos blockPos3 = blockPos2.offset(rotation.rotate(Direction.SOUTH), 1);
/* 512 */               pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "roof_inner_corner", blockPos3, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addEntrance(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/* 521 */     Direction direction = wallPiece.rotation.rotate(Direction.WEST);
/* 522 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "entrance", wallPiece.position.offset(direction, 9), wallPiece.rotation));
/* 523 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 16);
/*     */   }
/*     */   
/*     */   private void addWallPiece(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/* 527 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, wallPiece.template, wallPiece.position.offset(wallPiece.rotation.rotate(Direction.EAST), 7), wallPiece.rotation));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 532 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 8);
/*     */   }
/*     */   
/*     */   private void turnLeft(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/* 536 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), -1);
/* 537 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, "wall_corner", wallPiece.position, wallPiece.rotation));
/* 538 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), -7);
/* 539 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.WEST), -6);
/* 540 */     wallPiece.rotation = wallPiece.rotation.rotate(BlockRotation.CLOCKWISE_90);
/*     */   }
/*     */   
/*     */   private void turnRight(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) {
/* 544 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.SOUTH), 6);
/* 545 */     wallPiece.position = wallPiece.position.offset(wallPiece.rotation.rotate(Direction.EAST), 8);
/* 546 */     wallPiece.rotation = wallPiece.rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addSmallRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction direction, WoodlandMansionGenerator.RoomPool pool) {
/* 552 */     BlockRotation blockRotation = BlockRotation.NONE;
/* 553 */     String string = pool.getSmallRoom(this.random);
/* 554 */     if (direction != Direction.EAST) {
/* 555 */       if (direction == Direction.NORTH) {
/* 556 */         blockRotation = blockRotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/* 557 */       } else if (direction == Direction.WEST) {
/* 558 */         blockRotation = blockRotation.rotate(BlockRotation.CLOCKWISE_180);
/* 559 */       } else if (direction == Direction.SOUTH) {
/* 560 */         blockRotation = blockRotation.rotate(BlockRotation.CLOCKWISE_90);
/*     */       } else {
/* 562 */         string = pool.getSmallSecretRoom(this.random);
/*     */       } 
/*     */     }
/*     */     
/* 566 */     BlockPos blockPos = StructureTemplate.applyTransformedOffset(new BlockPos(1, 0, 0), BlockMirror.NONE, blockRotation, 7, 7);
/* 567 */     blockRotation = blockRotation.rotate(rotation);
/* 568 */     blockPos = blockPos.rotate(rotation);
/* 569 */     BlockPos blockPos2 = pos.add(blockPos.getX(), 0, blockPos.getZ());
/* 570 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, string, blockPos2, blockRotation));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addMediumRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool, boolean staircase) {
/* 582 */     if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.SOUTH) {
/* 583 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 584 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation));
/* 585 */     } else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.NORTH) {
/* 586 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 587 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/* 588 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation, BlockMirror.LEFT_RIGHT));
/*     */     
/*     */     }
/* 591 */     else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.NORTH) {
/* 592 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/* 593 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/* 594 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 599 */     else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.SOUTH) {
/* 600 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/* 601 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation, BlockMirror.FRONT_BACK));
/*     */     
/*     */     }
/* 604 */     else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.EAST) {
/* 605 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 606 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90), BlockMirror.LEFT_RIGHT));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 611 */     else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.WEST) {
/* 612 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/* 613 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 618 */     else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.WEST) {
/* 619 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/* 620 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/* 621 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90), BlockMirror.FRONT_BACK));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 626 */     else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.EAST) {
/* 627 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 628 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/* 629 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumFunctionalRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 634 */     else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.NORTH) {
/* 635 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 636 */       blockPos = blockPos.offset(rotation.rotate(Direction.NORTH), 8);
/* 637 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation));
/* 638 */     } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.SOUTH) {
/* 639 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 7);
/* 640 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 14);
/* 641 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_180)));
/*     */     
/*     */     }
/* 644 */     else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.EAST) {
/* 645 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 15);
/* 646 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/*     */     
/*     */     }
/* 649 */     else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.WEST) {
/* 650 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.WEST), 7);
/* 651 */       blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), 6);
/* 652 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumGenericRoom(this.random, staircase), blockPos, rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90)));
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 657 */     else if (entranceDirection == Direction.UP && connectedRoomDirection == Direction.EAST) {
/* 658 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 15);
/* 659 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumSecretRoom(this.random), blockPos, rotation.rotate(BlockRotation.CLOCKWISE_90)));
/* 660 */     } else if (entranceDirection == Direction.UP && connectedRoomDirection == Direction.SOUTH) {
/* 661 */       BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 662 */       blockPos = blockPos.offset(rotation.rotate(Direction.NORTH), 0);
/* 663 */       pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getMediumSecretRoom(this.random), blockPos, rotation));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addBigRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool) {
/* 675 */     int i = 0;
/* 676 */     int j = 0;
/* 677 */     BlockRotation blockRotation = rotation;
/* 678 */     BlockMirror blockMirror = BlockMirror.NONE;
/* 679 */     if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.SOUTH) {
/* 680 */       i = -7;
/* 681 */     } else if (entranceDirection == Direction.EAST && connectedRoomDirection == Direction.NORTH) {
/* 682 */       i = -7;
/* 683 */       j = 6;
/* 684 */       blockMirror = BlockMirror.LEFT_RIGHT;
/* 685 */     } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.EAST) {
/* 686 */       i = 1;
/* 687 */       j = 14;
/* 688 */       blockRotation = rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/* 689 */     } else if (entranceDirection == Direction.NORTH && connectedRoomDirection == Direction.WEST) {
/* 690 */       i = 7;
/* 691 */       j = 14;
/* 692 */       blockRotation = rotation.rotate(BlockRotation.COUNTERCLOCKWISE_90);
/* 693 */       blockMirror = BlockMirror.LEFT_RIGHT;
/* 694 */     } else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.WEST) {
/* 695 */       i = 7;
/* 696 */       j = -8;
/* 697 */       blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_90);
/* 698 */     } else if (entranceDirection == Direction.SOUTH && connectedRoomDirection == Direction.EAST) {
/* 699 */       i = 1;
/* 700 */       j = -8;
/* 701 */       blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_90);
/* 702 */       blockMirror = BlockMirror.LEFT_RIGHT;
/* 703 */     } else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.NORTH) {
/* 704 */       i = 15;
/* 705 */       j = 6;
/* 706 */       blockRotation = rotation.rotate(BlockRotation.CLOCKWISE_180);
/* 707 */     } else if (entranceDirection == Direction.WEST && connectedRoomDirection == Direction.SOUTH) {
/* 708 */       i = 15;
/* 709 */       blockMirror = BlockMirror.FRONT_BACK;
/*     */     } 
/*     */     
/* 712 */     BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), i);
/* 713 */     blockPos = blockPos.offset(rotation.rotate(Direction.SOUTH), j);
/* 714 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getBigRoom(this.random), blockPos, blockRotation, blockMirror));
/*     */   }
/*     */   
/*     */   private void addBigSecretRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.RoomPool pool) {
/* 718 */     BlockPos blockPos = pos.offset(rotation.rotate(Direction.EAST), 1);
/* 719 */     pieces.add(new WoodlandMansionGenerator.Piece(this.manager, pool.getBigSecretRoom(this.random), blockPos, rotation, BlockMirror.NONE));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator$LayoutGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
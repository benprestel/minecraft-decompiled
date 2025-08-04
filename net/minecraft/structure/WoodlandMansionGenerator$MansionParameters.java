/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*      */ import java.util.List;
/*      */ import net.minecraft.util.Pair;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import org.jetbrains.annotations.Nullable;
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
/*      */ class MansionParameters
/*      */ {
/*      */   private static final int SIZE = 11;
/*      */   private static final int UNSET = 0;
/*      */   private static final int CORRIDOR = 1;
/*      */   private static final int ROOM = 2;
/*      */   private static final int STAIRCASE = 3;
/*      */   private static final int UNUSED = 4;
/*      */   private static final int OUTSIDE = 5;
/*      */   private static final int SMALL_ROOM_FLAG = 65536;
/*      */   private static final int MEDIUM_ROOM_FLAG = 131072;
/*      */   private static final int BIG_ROOM_FLAG = 262144;
/*      */   private static final int ORIGIN_CELL_FLAG = 1048576;
/*      */   private static final int ENTRANCE_CELL_FLAG = 2097152;
/*      */   private static final int STAIRCASE_CELL_FLAG = 4194304;
/*      */   private static final int CARPET_CELL_FLAG = 8388608;
/*      */   private static final int ROOM_SIZE_MASK = 983040;
/*      */   private static final int ROOM_ID_MASK = 65535;
/*      */   private final Random random;
/*      */   final WoodlandMansionGenerator.FlagMatrix baseLayout;
/*      */   final WoodlandMansionGenerator.FlagMatrix thirdFloorLayout;
/*      */   final WoodlandMansionGenerator.FlagMatrix[] roomFlagsByFloor;
/*      */   final int entranceI;
/*      */   final int entranceJ;
/*      */   
/*      */   public MansionParameters(Random random) {
/*  808 */     this.random = random;
/*  809 */     int i = 11;
/*  810 */     this.entranceI = 7;
/*  811 */     this.entranceJ = 4;
/*  812 */     this.baseLayout = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  813 */     this.baseLayout.fill(this.entranceI, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 3);
/*  814 */     this.baseLayout.fill(this.entranceI - 1, this.entranceJ, this.entranceI - 1, this.entranceJ + 1, 2);
/*  815 */     this.baseLayout.fill(this.entranceI + 2, this.entranceJ - 2, this.entranceI + 3, this.entranceJ + 3, 5);
/*  816 */     this.baseLayout.fill(this.entranceI + 1, this.entranceJ - 2, this.entranceI + 1, this.entranceJ - 1, 1);
/*  817 */     this.baseLayout.fill(this.entranceI + 1, this.entranceJ + 2, this.entranceI + 1, this.entranceJ + 3, 1);
/*  818 */     this.baseLayout.set(this.entranceI - 1, this.entranceJ - 1, 1);
/*  819 */     this.baseLayout.set(this.entranceI - 1, this.entranceJ + 2, 1);
/*  820 */     this.baseLayout.fill(0, 0, 11, 1, 5);
/*  821 */     this.baseLayout.fill(0, 9, 11, 11, 5);
/*  822 */     layoutCorridor(this.baseLayout, this.entranceI, this.entranceJ - 2, Direction.WEST, 6);
/*  823 */     layoutCorridor(this.baseLayout, this.entranceI, this.entranceJ + 3, Direction.WEST, 6);
/*  824 */     layoutCorridor(this.baseLayout, this.entranceI - 2, this.entranceJ - 1, Direction.WEST, 3);
/*  825 */     layoutCorridor(this.baseLayout, this.entranceI - 2, this.entranceJ + 2, Direction.WEST, 3);
/*      */     
/*  827 */     while (adjustLayoutWithRooms(this.baseLayout));
/*      */ 
/*      */     
/*  830 */     this.roomFlagsByFloor = new WoodlandMansionGenerator.FlagMatrix[3];
/*  831 */     this.roomFlagsByFloor[0] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  832 */     this.roomFlagsByFloor[1] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  833 */     this.roomFlagsByFloor[2] = new WoodlandMansionGenerator.FlagMatrix(11, 11, 5);
/*  834 */     updateRoomFlags(this.baseLayout, this.roomFlagsByFloor[0]);
/*  835 */     updateRoomFlags(this.baseLayout, this.roomFlagsByFloor[1]);
/*  836 */     this.roomFlagsByFloor[0].fill(this.entranceI + 1, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 8388608);
/*  837 */     this.roomFlagsByFloor[1].fill(this.entranceI + 1, this.entranceJ, this.entranceI + 1, this.entranceJ + 1, 8388608);
/*  838 */     this.thirdFloorLayout = new WoodlandMansionGenerator.FlagMatrix(this.baseLayout.n, this.baseLayout.m, 5);
/*  839 */     layoutThirdFloor();
/*  840 */     updateRoomFlags(this.thirdFloorLayout, this.roomFlagsByFloor[2]);
/*      */   }
/*      */   
/*      */   public static boolean isInsideMansion(WoodlandMansionGenerator.FlagMatrix layout, int i, int j) {
/*  844 */     int k = layout.get(i, j);
/*  845 */     return (k == 1 || k == 2 || k == 3 || k == 4);
/*      */   }
/*      */   
/*      */   public boolean isRoomId(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) {
/*  849 */     return ((this.roomFlagsByFloor[floor].get(i, j) & 0xFFFF) == roomId);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Direction findConnectedRoomDirection(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) {
/*  854 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  855 */       if (isRoomId(layout, i + direction.getOffsetX(), j + direction.getOffsetZ(), floor, roomId)) {
/*  856 */         return direction;
/*      */       }
/*      */     } 
/*      */     
/*  860 */     return null;
/*      */   }
/*      */   
/*      */   private void layoutCorridor(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, Direction direction, int length) {
/*  864 */     if (length <= 0)
/*  865 */       return;  layout.set(i, j, 1);
/*  866 */     layout.update(i + direction.getOffsetX(), j + direction.getOffsetZ(), 0, 1);
/*      */     
/*  868 */     for (int k = 0; k < 8; k++) {
/*  869 */       Direction direction1 = Direction.fromHorizontalQuarterTurns(this.random.nextInt(4));
/*  870 */       if (direction1 != direction.getOpposite() && (direction1 != Direction.EAST || !this.random.nextBoolean())) {
/*  871 */         int l = i + direction.getOffsetX();
/*  872 */         int m = j + direction.getOffsetZ();
/*  873 */         if (layout.get(l + direction1.getOffsetX(), m + direction1.getOffsetZ()) == 0 && layout.get(l + direction1.getOffsetX() * 2, m + direction1.getOffsetZ() * 2) == 0) {
/*      */           
/*  875 */           layoutCorridor(layout, i + direction.getOffsetX() + direction1.getOffsetX(), j + direction.getOffsetZ() + direction1.getOffsetZ(), direction1, length - 1);
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  883 */     Direction direction3 = direction.rotateYClockwise();
/*  884 */     Direction direction2 = direction.rotateYCounterclockwise();
/*  885 */     layout.update(i + direction3.getOffsetX(), j + direction3.getOffsetZ(), 0, 2);
/*  886 */     layout.update(i + direction2.getOffsetX(), j + direction2.getOffsetZ(), 0, 2);
/*  887 */     layout.update(i + direction.getOffsetX() + direction3.getOffsetX(), j + direction.getOffsetZ() + direction3.getOffsetZ(), 0, 2);
/*  888 */     layout.update(i + direction.getOffsetX() + direction2.getOffsetX(), j + direction.getOffsetZ() + direction2.getOffsetZ(), 0, 2);
/*  889 */     layout.update(i + direction.getOffsetX() * 2, j + direction.getOffsetZ() * 2, 0, 2);
/*  890 */     layout.update(i + direction3.getOffsetX() * 2, j + direction3.getOffsetZ() * 2, 0, 2);
/*  891 */     layout.update(i + direction2.getOffsetX() * 2, j + direction2.getOffsetZ() * 2, 0, 2);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean adjustLayoutWithRooms(WoodlandMansionGenerator.FlagMatrix layout) {
/*  896 */     boolean bl = false;
/*      */     
/*  898 */     for (int i = 0; i < layout.m; i++) {
/*  899 */       for (int j = 0; j < layout.n; j++) {
/*  900 */         if (layout.get(j, i) == 0) {
/*  901 */           int k = 0;
/*  902 */           k += isInsideMansion(layout, j + 1, i) ? 1 : 0;
/*  903 */           k += isInsideMansion(layout, j - 1, i) ? 1 : 0;
/*  904 */           k += isInsideMansion(layout, j, i + 1) ? 1 : 0;
/*  905 */           k += isInsideMansion(layout, j, i - 1) ? 1 : 0;
/*  906 */           if (k >= 3) {
/*  907 */             layout.set(j, i, 2);
/*  908 */             bl = true;
/*  909 */           } else if (k == 2) {
/*  910 */             int l = 0;
/*  911 */             l += isInsideMansion(layout, j + 1, i + 1) ? 1 : 0;
/*  912 */             l += isInsideMansion(layout, j - 1, i + 1) ? 1 : 0;
/*  913 */             l += isInsideMansion(layout, j + 1, i - 1) ? 1 : 0;
/*  914 */             l += isInsideMansion(layout, j - 1, i - 1) ? 1 : 0;
/*  915 */             if (l <= 1) {
/*  916 */               layout.set(j, i, 2);
/*  917 */               bl = true;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  924 */     return bl;
/*      */   }
/*      */   
/*      */   private void layoutThirdFloor() {
/*  928 */     List<Pair<Integer, Integer>> list = Lists.newArrayList();
/*  929 */     WoodlandMansionGenerator.FlagMatrix flagMatrix = this.roomFlagsByFloor[1];
/*      */     
/*  931 */     for (int i = 0; i < this.thirdFloorLayout.m; i++) {
/*  932 */       for (int k = 0; k < this.thirdFloorLayout.n; k++) {
/*  933 */         int i1 = flagMatrix.get(k, i);
/*  934 */         int i2 = i1 & 0xF0000;
/*  935 */         if (i2 == 131072 && (i1 & 0x200000) == 2097152) {
/*  936 */           list.add(new Pair(Integer.valueOf(k), Integer.valueOf(i)));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  941 */     if (list.isEmpty()) {
/*  942 */       this.thirdFloorLayout.fill(0, 0, this.thirdFloorLayout.n, this.thirdFloorLayout.m, 5); return;
/*      */     } 
/*  944 */     Pair<Integer, Integer> pair = list.get(this.random.nextInt(list.size()));
/*  945 */     int j = flagMatrix.get(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue());
/*  946 */     flagMatrix.set(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), j | 0x400000);
/*  947 */     Direction direction = findConnectedRoomDirection(this.baseLayout, ((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), 1, j & 0xFFFF);
/*  948 */     int l = ((Integer)pair.getLeft()).intValue() + direction.getOffsetX();
/*  949 */     int m = ((Integer)pair.getRight()).intValue() + direction.getOffsetZ();
/*      */     
/*  951 */     for (int n = 0; n < this.thirdFloorLayout.m; n++) {
/*  952 */       for (int o = 0; o < this.thirdFloorLayout.n; o++) {
/*  953 */         if (!isInsideMansion(this.baseLayout, o, n)) {
/*  954 */           this.thirdFloorLayout.set(o, n, 5);
/*  955 */         } else if (o == ((Integer)pair.getLeft()).intValue() && n == ((Integer)pair.getRight()).intValue()) {
/*  956 */           this.thirdFloorLayout.set(o, n, 3);
/*  957 */         } else if (o == l && n == m) {
/*  958 */           this.thirdFloorLayout.set(o, n, 3);
/*  959 */           this.roomFlagsByFloor[2].set(o, n, 8388608);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  964 */     List<Direction> list2 = Lists.newArrayList();
/*      */     
/*  966 */     for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  967 */       if (this.thirdFloorLayout.get(l + direction2.getOffsetX(), m + direction2.getOffsetZ()) == 0) {
/*  968 */         list2.add(direction2);
/*      */       }
/*      */     } 
/*      */     
/*  972 */     if (list2.isEmpty()) {
/*  973 */       this.thirdFloorLayout.fill(0, 0, this.thirdFloorLayout.n, this.thirdFloorLayout.m, 5);
/*  974 */       flagMatrix.set(((Integer)pair.getLeft()).intValue(), ((Integer)pair.getRight()).intValue(), j); return;
/*      */     } 
/*  976 */     Direction direction3 = list2.get(this.random.nextInt(list2.size()));
/*  977 */     layoutCorridor(this.thirdFloorLayout, l + direction3.getOffsetX(), m + direction3.getOffsetZ(), direction3, 4);
/*      */     
/*  979 */     while (adjustLayoutWithRooms(this.thirdFloorLayout));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateRoomFlags(WoodlandMansionGenerator.FlagMatrix layout, WoodlandMansionGenerator.FlagMatrix roomFlags) {
/*  986 */     ObjectArrayList<Pair<Integer, Integer>> objectArrayList = new ObjectArrayList();
/*      */     int i;
/*  988 */     for (i = 0; i < layout.m; i++) {
/*  989 */       for (int j = 0; j < layout.n; j++) {
/*  990 */         if (layout.get(j, i) == 2) {
/*  991 */           objectArrayList.add(new Pair(Integer.valueOf(j), Integer.valueOf(i)));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  996 */     Util.shuffle((List)objectArrayList, this.random);
/*  997 */     i = 10;
/*      */     
/*  999 */     for (ObjectListIterator<Pair<Integer, Integer>> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { Pair<Integer, Integer> pair = objectListIterator.next();
/* 1000 */       int k = ((Integer)pair.getLeft()).intValue();
/* 1001 */       int l = ((Integer)pair.getRight()).intValue();
/* 1002 */       if (roomFlags.get(k, l) == 0) {
/* 1003 */         int m = k;
/* 1004 */         int n = k;
/* 1005 */         int o = l;
/* 1006 */         int p = l;
/* 1007 */         int q = 65536;
/* 1008 */         if (roomFlags.get(k + 1, l) == 0 && roomFlags.get(k, l + 1) == 0 && roomFlags.get(k + 1, l + 1) == 0 && layout
/*      */ 
/*      */           
/* 1011 */           .get(k + 1, l) == 2 && layout.get(k, l + 1) == 2 && layout.get(k + 1, l + 1) == 2) {
/*      */ 
/*      */           
/* 1014 */           n++;
/* 1015 */           p++;
/* 1016 */           q = 262144;
/* 1017 */         } else if (roomFlags.get(k - 1, l) == 0 && roomFlags.get(k, l + 1) == 0 && roomFlags.get(k - 1, l + 1) == 0 && layout
/*      */ 
/*      */           
/* 1020 */           .get(k - 1, l) == 2 && layout.get(k, l + 1) == 2 && layout.get(k - 1, l + 1) == 2) {
/*      */ 
/*      */           
/* 1023 */           m--;
/* 1024 */           p++;
/* 1025 */           q = 262144;
/* 1026 */         } else if (roomFlags.get(k - 1, l) == 0 && roomFlags.get(k, l - 1) == 0 && roomFlags.get(k - 1, l - 1) == 0 && layout
/*      */ 
/*      */           
/* 1029 */           .get(k - 1, l) == 2 && layout.get(k, l - 1) == 2 && layout.get(k - 1, l - 1) == 2) {
/*      */ 
/*      */           
/* 1032 */           m--;
/* 1033 */           o--;
/* 1034 */           q = 262144;
/* 1035 */         } else if (roomFlags.get(k + 1, l) == 0 && layout.get(k + 1, l) == 2) {
/* 1036 */           n++;
/* 1037 */           q = 131072;
/* 1038 */         } else if (roomFlags.get(k, l + 1) == 0 && layout.get(k, l + 1) == 2) {
/* 1039 */           p++;
/* 1040 */           q = 131072;
/* 1041 */         } else if (roomFlags.get(k - 1, l) == 0 && layout.get(k - 1, l) == 2) {
/* 1042 */           m--;
/* 1043 */           q = 131072;
/* 1044 */         } else if (roomFlags.get(k, l - 1) == 0 && layout.get(k, l - 1) == 2) {
/* 1045 */           o--;
/* 1046 */           q = 131072;
/*      */         } 
/*      */         
/* 1049 */         int r = this.random.nextBoolean() ? m : n;
/* 1050 */         int s = this.random.nextBoolean() ? o : p;
/* 1051 */         int t = 2097152;
/* 1052 */         if (!layout.anyMatchAround(r, s, 1)) {
/* 1053 */           r = (r == m) ? n : m;
/* 1054 */           s = (s == o) ? p : o;
/* 1055 */           if (!layout.anyMatchAround(r, s, 1)) {
/* 1056 */             s = (s == o) ? p : o;
/* 1057 */             if (!layout.anyMatchAround(r, s, 1)) {
/* 1058 */               r = (r == m) ? n : m;
/* 1059 */               s = (s == o) ? p : o;
/* 1060 */               if (!layout.anyMatchAround(r, s, 1)) {
/* 1061 */                 t = 0;
/* 1062 */                 r = m;
/* 1063 */                 s = o;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 1069 */         for (int u = o; u <= p; u++) {
/* 1070 */           for (int v = m; v <= n; v++) {
/* 1071 */             if (v == r && u == s) {
/* 1072 */               roomFlags.set(v, u, 0x100000 | t | q | i);
/*      */             } else {
/* 1074 */               roomFlags.set(v, u, q | i);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 1079 */         i++;
/*      */       }  }
/*      */   
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator$MansionParameters.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
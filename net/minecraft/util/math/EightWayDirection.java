/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Arrays;
/*    */ import java.util.Set;
/*    */ 
/*    */ public enum EightWayDirection
/*    */ {
/*    */   NORTH(new Direction[] { Direction.NORTH }),
/*    */   NORTH_EAST(new Direction[] { Direction.NORTH, Direction.EAST }),
/*    */   EAST(new Direction[] { Direction.EAST }),
/*    */   SOUTH_EAST(new Direction[] { Direction.SOUTH, Direction.EAST }),
/*    */   SOUTH(new Direction[] { Direction.SOUTH }),
/*    */   SOUTH_WEST(new Direction[] { Direction.SOUTH, Direction.WEST }),
/*    */   WEST(new Direction[] { Direction.WEST }),
/*    */   NORTH_WEST(new Direction[] { Direction.NORTH, Direction.WEST });
/*    */   private final Set<Direction> directions;
/*    */   private final Vec3i offset;
/*    */   
/*    */   EightWayDirection(Direction... directions) {
/* 21 */     this.directions = (Set<Direction>)Sets.immutableEnumSet(Arrays.asList(directions));
/* 22 */     this.offset = new Vec3i(0, 0, 0);
/*    */     
/* 24 */     for (Direction direction : directions) {
/* 25 */       this.offset.setX(this.offset.getX() + direction.getOffsetX()).setY(this.offset.getY() + direction.getOffsetY()).setZ(this.offset.getZ() + direction.getOffsetZ());
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Set<Direction> getDirections() {
/* 33 */     return this.directions;
/*    */   }
/*    */   
/*    */   public int getOffsetX() {
/* 37 */     return this.offset.getX();
/*    */   }
/*    */   
/*    */   public int getOffsetZ() {
/* 41 */     return this.offset.getZ();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\EightWayDirection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
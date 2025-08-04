/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Orientation
/*    */   implements StringIdentifiable
/*    */ {
/*    */   DOWN_EAST("down_east", Direction.DOWN, Direction.EAST),
/*    */   DOWN_NORTH("down_north", Direction.DOWN, Direction.NORTH),
/*    */   DOWN_SOUTH("down_south", Direction.DOWN, Direction.SOUTH),
/*    */   DOWN_WEST("down_west", Direction.DOWN, Direction.WEST),
/*    */   UP_EAST("up_east", Direction.UP, Direction.EAST),
/*    */   UP_NORTH("up_north", Direction.UP, Direction.NORTH),
/*    */   UP_SOUTH("up_south", Direction.UP, Direction.SOUTH),
/*    */   UP_WEST("up_west", Direction.UP, Direction.WEST),
/*    */   WEST_UP("west_up", Direction.WEST, Direction.UP),
/*    */   EAST_UP("east_up", Direction.EAST, Direction.UP),
/*    */   NORTH_UP("north_up", Direction.NORTH, Direction.UP),
/*    */   SOUTH_UP("south_up", Direction.SOUTH, Direction.UP);
/*    */   private static final int DIRECTIONS;
/*    */   private static final Orientation[] VALUES;
/*    */   private final String name;
/*    */   private final Direction rotation;
/*    */   private final Direction facing;
/*    */   
/*    */   private static int getIndex(Direction facing, Direction rotation) {
/* 32 */     return facing.ordinal() * DIRECTIONS + rotation.ordinal();
/*    */   }
/*    */   
/*    */   Orientation(String name, Direction facing, Direction rotation) {
/* 36 */     this.name = name;
/* 37 */     this.facing = facing;
/* 38 */     this.rotation = rotation;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 43 */     return this.name;
/*    */   }
/*    */   
/*    */   public static Orientation byDirections(Direction facing, Direction rotation) {
/* 47 */     return VALUES[getIndex(facing, rotation)];
/*    */   }
/*    */   
/*    */   public Direction getFacing() {
/* 51 */     return this.facing;
/*    */   }
/*    */   
/*    */   public Direction getRotation() {
/* 55 */     return this.rotation;
/*    */   }
/*    */   
/*    */   static {
/*    */     DIRECTIONS = (Direction.values()).length;
/*    */     VALUES = (Orientation[])Util.make(new Orientation[DIRECTIONS * DIRECTIONS], values -> {
/*    */           for (Orientation orientation : values())
/*    */             values[getIndex(orientation.facing, orientation.rotation)] = orientation; 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\Orientation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
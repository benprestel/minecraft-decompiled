/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
/*     */ import it.unimi.dsi.fastutil.booleans.BooleanList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.enums.Orientation;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix3f;
/*     */ import org.joml.Matrix3fc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum DirectionTransformation
/*     */   implements StringIdentifiable
/*     */ {
/* 102 */   IDENTITY("identity", AxisTransformation.P123, false, false, false), ROT_180_FACE_XY("rot_180_face_xy", AxisTransformation.P123, true, true, false), ROT_180_FACE_XZ("rot_180_face_xz", AxisTransformation.P123, true, false, true), ROT_180_FACE_YZ("rot_180_face_yz", AxisTransformation.P123, false, true, true), ROT_120_NNN("rot_120_nnn", AxisTransformation.P231, false, false, false), ROT_120_NNP("rot_120_nnp", AxisTransformation.P312, true, false, true), ROT_120_NPN("rot_120_npn", AxisTransformation.P312, false, true, true), ROT_120_NPP("rot_120_npp", AxisTransformation.P231, true, false, true), ROT_120_PNN("rot_120_pnn", AxisTransformation.P312, true, true, false), ROT_120_PNP("rot_120_pnp", AxisTransformation.P231, true, true, false), ROT_120_PPN("rot_120_ppn", AxisTransformation.P231, false, true, true), ROT_120_PPP("rot_120_ppp", AxisTransformation.P312, false, false, false), ROT_180_EDGE_XY_NEG("rot_180_edge_xy_neg", AxisTransformation.P213, true, true, true), ROT_180_EDGE_XY_POS("rot_180_edge_xy_pos", AxisTransformation.P213, false, false, true), ROT_180_EDGE_XZ_NEG("rot_180_edge_xz_neg", AxisTransformation.P321, true, true, true), ROT_180_EDGE_XZ_POS("rot_180_edge_xz_pos", AxisTransformation.P321, false, true, false), ROT_180_EDGE_YZ_NEG("rot_180_edge_yz_neg", AxisTransformation.P132, true, true, true), ROT_180_EDGE_YZ_POS("rot_180_edge_yz_pos", AxisTransformation.P132, true, false, false), ROT_90_X_NEG("rot_90_x_neg", AxisTransformation.P132, false, false, true), ROT_90_X_POS("rot_90_x_pos", AxisTransformation.P132, false, true, false), ROT_90_Y_NEG("rot_90_y_neg", AxisTransformation.P321, true, false, false), ROT_90_Y_POS("rot_90_y_pos", AxisTransformation.P321, false, false, true), ROT_90_Z_NEG("rot_90_z_neg", AxisTransformation.P213, false, true, false), ROT_90_Z_POS("rot_90_z_pos", AxisTransformation.P213, true, false, false), INVERSION("inversion", AxisTransformation.P123, true, true, true), INVERT_X("invert_x", AxisTransformation.P123, true, false, false), INVERT_Y("invert_y", AxisTransformation.P123, false, true, false), INVERT_Z("invert_z", AxisTransformation.P123, false, false, true), ROT_60_REF_NNN("rot_60_ref_nnn", AxisTransformation.P312, true, true, true), ROT_60_REF_NNP("rot_60_ref_nnp", AxisTransformation.P231, true, false, false), ROT_60_REF_NPN("rot_60_ref_npn", AxisTransformation.P231, false, false, true), ROT_60_REF_NPP("rot_60_ref_npp", AxisTransformation.P312, false, false, true), ROT_60_REF_PNN("rot_60_ref_pnn", AxisTransformation.P231, false, true, false), ROT_60_REF_PNP("rot_60_ref_pnp", AxisTransformation.P312, true, false, false), ROT_60_REF_PPN("rot_60_ref_ppn", AxisTransformation.P312, false, true, false), ROT_60_REF_PPP("rot_60_ref_ppp", AxisTransformation.P231, true, true, true), SWAP_XY("swap_xy", AxisTransformation.P213, false, false, false), SWAP_YZ("swap_yz", AxisTransformation.P132, false, false, false), SWAP_XZ("swap_xz", AxisTransformation.P321, false, false, false), SWAP_NEG_XY("swap_neg_xy", AxisTransformation.P213, true, true, false), SWAP_NEG_YZ("swap_neg_yz", AxisTransformation.P132, false, true, true), SWAP_NEG_XZ("swap_neg_xz", AxisTransformation.P321, true, false, true), ROT_90_REF_X_NEG("rot_90_ref_x_neg", AxisTransformation.P132, true, false, true), ROT_90_REF_X_POS("rot_90_ref_x_pos", AxisTransformation.P132, true, true, false), ROT_90_REF_Y_NEG("rot_90_ref_y_neg", AxisTransformation.P321, true, true, false), ROT_90_REF_Y_POS("rot_90_ref_y_pos", AxisTransformation.P321, false, true, true), ROT_90_REF_Z_NEG("rot_90_ref_z_neg", AxisTransformation.P213, false, true, true), ROT_90_REF_Z_POS("rot_90_ref_z_pos", AxisTransformation.P213, true, false, true); private static final Direction.Axis[] AXES; private final Matrix3fc matrix; private final String name; @Nullable private Map<Direction, Direction> mappings; private final boolean flipX; static { AXES = Direction.Axis.values(); COMBINATIONS = (DirectionTransformation[][])Util.make(new DirectionTransformation[(values()).length][(values()).length], combinations -> { Map<Pair<AxisTransformation, BooleanList>, DirectionTransformation> map = (Map<Pair<AxisTransformation, BooleanList>, DirectionTransformation>)Arrays.<DirectionTransformation>stream(values()).collect(Collectors.toMap((), ())); for (DirectionTransformation directionTransformation : values()) { for (DirectionTransformation directionTransformation2 : values()) { BooleanList booleanList = directionTransformation.getAxisFlips(); BooleanList booleanList2 = directionTransformation2.getAxisFlips(); AxisTransformation axisTransformation = directionTransformation2.axisTransformation.prepend(directionTransformation.axisTransformation); BooleanArrayList booleanArrayList = new BooleanArrayList(3); for (int i = 0; i < 3; i++) booleanArrayList.add(booleanList.getBoolean(i) ^ booleanList2.getBoolean(directionTransformation.axisTransformation.map(i)));  combinations[directionTransformation.ordinal()][directionTransformation2.ordinal()] = map.get(Pair.of(axisTransformation, booleanArrayList)); }  }  }); INVERSES = (DirectionTransformation[])Arrays.<DirectionTransformation>stream(values()).map(a -> (DirectionTransformation)Arrays.<DirectionTransformation>stream(values()).filter(()).findAny().get()).toArray(i -> new DirectionTransformation[i]); BY_ROTATIONS = (DirectionTransformation[][])Util.make(new DirectionTransformation[(AxisRotation.values()).length][(AxisRotation.values()).length], byRotations -> {
/*     */           for (AxisRotation axisRotation : AxisRotation.values()) {
/*     */             for (AxisRotation axisRotation2 : AxisRotation.values()) {
/*     */               DirectionTransformation directionTransformation = IDENTITY;
/*     */               int i;
/*     */               for (i = 0; i < axisRotation2.index; i++)
/*     */                 directionTransformation = directionTransformation.prepend(ROT_90_Y_NEG); 
/*     */               for (i = 0; i < axisRotation.index; i++)
/*     */                 directionTransformation = directionTransformation.prepend(ROT_90_X_NEG); 
/*     */               byRotations[axisRotation.ordinal()][axisRotation2.ordinal()] = directionTransformation;
/*     */             } 
/*     */           } 
/*     */         }); }
/*     */ 
/*     */   
/*     */   private final boolean flipY;
/*     */   private final boolean flipZ;
/*     */   private final AxisTransformation axisTransformation;
/*     */   private static final DirectionTransformation[][] COMBINATIONS;
/*     */   private static final DirectionTransformation[] INVERSES;
/*     */   private static final DirectionTransformation[][] BY_ROTATIONS;
/*     */   
/*     */   DirectionTransformation(String name, AxisTransformation axisTransformation, boolean flipX, boolean flipY, boolean flipZ) {
/* 125 */     this.name = name;
/* 126 */     this.flipX = flipX;
/* 127 */     this.flipY = flipY;
/* 128 */     this.flipZ = flipZ;
/* 129 */     this.axisTransformation = axisTransformation;
/* 130 */     Matrix3f matrix3f = (new Matrix3f()).scaling(flipX ? -1.0F : 1.0F, flipY ? -1.0F : 1.0F, flipZ ? -1.0F : 1.0F);
/* 131 */     matrix3f.mul(axisTransformation.getMatrix());
/* 132 */     this.matrix = (Matrix3fc)matrix3f;
/*     */   }
/*     */   
/*     */   private BooleanList getAxisFlips() {
/* 136 */     return (BooleanList)new BooleanArrayList(new boolean[] { this.flipX, this.flipY, this.flipZ });
/*     */   }
/*     */   
/*     */   public DirectionTransformation prepend(DirectionTransformation transformation) {
/* 140 */     return COMBINATIONS[ordinal()][transformation.ordinal()];
/*     */   }
/*     */   
/*     */   public DirectionTransformation inverse() {
/* 144 */     return INVERSES[ordinal()];
/*     */   }
/*     */   
/*     */   public Matrix3fc getMatrix() {
/* 148 */     return this.matrix;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 152 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 157 */     return this.name;
/*     */   }
/*     */   
/*     */   public Direction map(Direction direction) {
/* 161 */     if (this.mappings == null) {
/* 162 */       this.mappings = Util.mapEnum(Direction.class, direction -> {
/*     */             Direction.Axis axis = direction.getAxis();
/*     */             
/*     */             Direction.AxisDirection axisDirection = direction.getDirection();
/*     */             Direction.Axis axis2 = map(axis);
/*     */             Direction.AxisDirection axisDirection2 = shouldFlipDirection(axis2) ? axisDirection.getOpposite() : axisDirection;
/*     */             return Direction.from(axis2, axisDirection2);
/*     */           });
/*     */     }
/* 171 */     return this.mappings.get(direction);
/*     */   }
/*     */   
/*     */   public boolean shouldFlipDirection(Direction.Axis axis) {
/* 175 */     switch (null.field_23324[axis.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*     */ 
/*     */       
/* 178 */       this.flipZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction.Axis map(Direction.Axis axis) {
/* 183 */     return AXES[this.axisTransformation.map(axis.ordinal())];
/*     */   }
/*     */   
/*     */   public Orientation mapJigsawOrientation(Orientation orientation) {
/* 187 */     return Orientation.byDirections(map(orientation.getFacing()), map(orientation.getRotation()));
/*     */   }
/*     */   
/*     */   public static DirectionTransformation fromRotations(AxisRotation x, AxisRotation y) {
/* 191 */     return BY_ROTATIONS[x.ordinal()][y.ordinal()];
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\DirectionTransformation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
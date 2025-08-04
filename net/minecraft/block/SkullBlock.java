/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.RotationPropertyHelper;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ 
/*    */ public class SkullBlock extends AbstractSkullBlock {
/* 23 */   public static final int MAX_ROTATION_INDEX = RotationPropertyHelper.getMax(); public static final MapCodec<SkullBlock> CODEC; private static final int MAX_ROTATIONS = MAX_ROTATION_INDEX + 1; public static final IntProperty ROTATION = Properties.ROTATION; private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 8.0D), PIGLIN_SHAPE = Block.createColumnShape(10.0D, 0.0D, 8.0D); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SkullType.CODEC.fieldOf("kind").forGetter(AbstractSkullBlock::getSkullType), (App)createSettingsCodec()).apply((Applicative)instance, SkullBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<? extends SkullBlock> getCodec() {
/* 34 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SkullBlock(SkullType skullType, AbstractBlock.Settings settings) {
/* 38 */     super(skullType, settings);
/* 39 */     setDefaultState((BlockState)getDefaultState().with((Property)ROTATION, Integer.valueOf(0)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 44 */     return (getSkullType() == Type.PIGLIN) ? PIGLIN_SHAPE : SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCullingShape(BlockState state) {
/* 49 */     return VoxelShapes.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 54 */     return (BlockState)super.getPlacementState(ctx).with((Property)ROTATION, Integer.valueOf(RotationPropertyHelper.fromYaw(ctx.getPlayerYaw())));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 59 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(rotation.rotate(((Integer)state.get((Property)ROTATION)).intValue(), MAX_ROTATIONS)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 64 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(mirror.mirror(((Integer)state.get((Property)ROTATION)).intValue(), MAX_ROTATIONS)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 69 */     super.appendProperties(builder);
/* 70 */     builder.add(new Property[] { (Property)ROTATION });
/*    */   }
/*    */   public static interface SkullType extends StringIdentifiable {
/*    */     public static final Map<String, SkullType> TYPES = (Map<String, SkullType>)new Object2ObjectArrayMap();
/*    */     public static final Codec<SkullType> CODEC = Codec.stringResolver(StringIdentifiable::asString, TYPES::get);
/*    */     
/*    */     static {
/*    */       Objects.requireNonNull(TYPES);
/*    */     } }
/*    */   
/*    */   public enum Type implements SkullType { SKELETON("skeleton"),
/*    */     WITHER_SKELETON("wither_skeleton"),
/*    */     PLAYER("player"),
/*    */     ZOMBIE("zombie"),
/*    */     CREEPER("creeper"),
/*    */     PIGLIN("piglin"),
/*    */     DRAGON("dragon");
/*    */     private final String id;
/*    */     
/*    */     Type(String id) {
/* 90 */       this.id = id;
/* 91 */       TYPES.put(id, this);
/*    */     }
/*    */ 
/*    */     
/*    */     public String asString() {
/* 96 */       return this.id;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SkullBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
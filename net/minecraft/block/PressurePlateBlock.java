/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class PressurePlateBlock extends AbstractPressurePlateBlock {
/*    */   public static final MapCodec<PressurePlateBlock> CODEC;
/* 15 */   public static final BooleanProperty POWERED = Properties.POWERED; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, PressurePlateBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<PressurePlateBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public PressurePlateBlock(BlockSetType type, AbstractBlock.Settings settings) {
/* 26 */     super(settings, type);
/* 27 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWERED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getRedstoneOutput(BlockState state) {
/* 32 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState setRedstoneOutput(BlockState state, int rsOut) {
/* 37 */     return (BlockState)state.with((Property)POWERED, Boolean.valueOf((rsOut > 0)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getRedstoneOutput(World world, BlockPos pos) {
/* 42 */     switch (null.field_11360[this.blockSetType.pressurePlateSensitivity().ordinal()]) { default: throw new MatchException(null, null);
/*    */       case 1: 
/* 44 */       case 2: break; }  Class<LivingEntity> clazz = LivingEntity.class;
/*    */     
/* 46 */     return (getEntityCount(world, BOX.offset(pos), (Class)clazz) > 0) ? 15 : 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 51 */     builder.add(new Property[] { (Property)POWERED });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PressurePlateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
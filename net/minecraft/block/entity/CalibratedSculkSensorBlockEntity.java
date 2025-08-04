/*    */ package net.minecraft.block.entity;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.CalibratedSculkSensorBlock;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import net.minecraft.world.event.Vibrations;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CalibratedSculkSensorBlockEntity extends SculkSensorBlockEntity {
/*    */   public CalibratedSculkSensorBlockEntity(BlockPos blockPos, BlockState blockState) {
/* 16 */     super(BlockEntityType.CALIBRATED_SCULK_SENSOR, blockPos, blockState);
/*    */   }
/*    */ 
/*    */   
/*    */   public Vibrations.Callback createCallback() {
/* 21 */     return new Callback(this, getPos());
/*    */   }
/*    */   
/*    */   protected class Callback extends SculkSensorBlockEntity.VibrationCallback {
/*    */     public Callback(CalibratedSculkSensorBlockEntity calibratedSculkSensorBlockEntity, BlockPos pos) {
/* 26 */       super(calibratedSculkSensorBlockEntity, pos);
/*    */     }
/*    */ 
/*    */     
/*    */     public int getRange() {
/* 31 */       return 16;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable GameEvent.Emitter emitter) {
/* 36 */       int i = getCalibrationFrequency((World)world, this.pos, this.field_44609.getCachedState());
/* 37 */       return (i != 0 && Vibrations.getFrequency(event) != i) ? false : super.accepts(world, pos, event, emitter);
/*    */     }
/*    */     
/*    */     private int getCalibrationFrequency(World world, BlockPos pos, BlockState state) {
/* 41 */       Direction direction = ((Direction)state.get((Property)CalibratedSculkSensorBlock.FACING)).getOpposite();
/* 42 */       return world.getEmittedRedstonePower(pos.offset(direction), direction);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CalibratedSculkSensorBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
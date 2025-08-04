/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class ComparatorBlockEntity extends BlockEntity {
/*    */   private static final int DEFAULT_OUTPUT_SIGNAL = 0;
/*    */   private int outputSignal;
/*    */   
/*    */   public ComparatorBlockEntity(BlockPos pos, BlockState state) {
/* 13 */     super(BlockEntityType.COMPARATOR, pos, state); this.outputSignal = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeData(WriteView view) {
/* 18 */     super.writeData(view);
/* 19 */     view.putInt("OutputSignal", this.outputSignal);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readData(ReadView view) {
/* 24 */     super.readData(view);
/* 25 */     this.outputSignal = view.getInt("OutputSignal", 0);
/*    */   }
/*    */   
/*    */   public int getOutputSignal() {
/* 29 */     return this.outputSignal;
/*    */   }
/*    */   
/*    */   public void setOutputSignal(int outputSignal) {
/* 33 */     this.outputSignal = outputSignal;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ComparatorBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
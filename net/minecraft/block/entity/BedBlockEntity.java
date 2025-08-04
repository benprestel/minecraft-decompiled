/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BedBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BedBlockEntity
/*    */   extends BlockEntity {
/*    */   public BedBlockEntity(BlockPos pos, BlockState state) {
/* 13 */     this(pos, state, ((BedBlock)state.getBlock()).getColor());
/*    */   }
/*    */   private final DyeColor color;
/*    */   public BedBlockEntity(BlockPos pos, BlockState state, DyeColor color) {
/* 17 */     super(BlockEntityType.BED, pos, state);
/* 18 */     this.color = color;
/*    */   }
/*    */   
/*    */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 22 */     return BlockEntityUpdateS2CPacket.create(this);
/*    */   }
/*    */   
/*    */   public DyeColor getColor() {
/* 26 */     return this.color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BedBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
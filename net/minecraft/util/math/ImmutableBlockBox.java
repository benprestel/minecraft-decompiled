/*    */ package net.minecraft.util.math;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public final class ImmutableBlockBox extends Record implements Iterable<BlockPos> {
/*    */   private final BlockPos min;
/*    */   private final BlockPos max;
/*    */   
/*    */   public static final PacketCodec<ByteBuf, ImmutableBlockBox> PACKET_CODEC = new PacketCodec<ByteBuf, ImmutableBlockBox>() {
/*    */       public ImmutableBlockBox decode(ByteBuf byteBuf) {
/* 11 */         return new ImmutableBlockBox(PacketByteBuf.readBlockPos(byteBuf), PacketByteBuf.readBlockPos(byteBuf));
/*    */       }
/*    */       
/*    */       public void encode(ByteBuf byteBuf, ImmutableBlockBox immutableBlockBox) {
/* 15 */         PacketByteBuf.writeBlockPos(byteBuf, immutableBlockBox.min());
/* 16 */         PacketByteBuf.writeBlockPos(byteBuf, immutableBlockBox.max());
/*    */       }
/*    */     };
/*    */   
/*    */   public ImmutableBlockBox(BlockPos first, BlockPos second) {
/* 21 */     this.min = BlockPos.min(first, second);
/* 22 */     this.max = BlockPos.max(first, second);
/*    */   }
/*    */   
/*    */   public static ImmutableBlockBox of(BlockPos pos) {
/* 26 */     return new ImmutableBlockBox(pos, pos);
/*    */   }
/*    */   
/*    */   public static ImmutableBlockBox of(BlockPos first, BlockPos second) {
/* 30 */     return new ImmutableBlockBox(first, second);
/*    */   }
/*    */   
/*    */   public ImmutableBlockBox encompass(BlockPos pos) {
/* 34 */     return new ImmutableBlockBox(BlockPos.min(this.min, pos), BlockPos.max(this.max, pos));
/*    */   }
/*    */   
/*    */   public boolean isSingleBlock() {
/* 38 */     return this.min.equals(this.max);
/*    */   }
/*    */   
/*    */   public boolean includes(BlockPos pos) {
/* 42 */     return (pos.getX() >= this.min.getX() && pos.getY() >= this.min.getY() && pos.getZ() >= this.min.getZ() && pos
/*    */ 
/*    */       
/* 45 */       .getX() <= this.max.getX() && pos.getY() <= this.max.getY() && pos.getZ() <= this.max.getZ());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Box enclosingBox() {
/* 51 */     return Box.enclosing(this.min, this.max);
/*    */   }
/*    */   
/*    */   public Iterator<BlockPos> iterator() {
/* 55 */     return BlockPos.iterate(this.min, this.max).iterator();
/*    */   }
/*    */   
/*    */   public int getBlockCountX() {
/* 59 */     return this.max.getX() - this.min.getX() + 1;
/*    */   }
/*    */   
/*    */   public int getBlockCountY() {
/* 63 */     return this.max.getY() - this.min.getY() + 1;
/*    */   }
/*    */   
/*    */   public int getBlockCountZ() {
/* 67 */     return this.max.getZ() - this.min.getZ() + 1;
/*    */   }
/*    */   
/*    */   public ImmutableBlockBox expand(Direction direction, int offset) {
/* 71 */     if (offset == 0) {
/* 72 */       return this;
/*    */     }
/* 74 */     if (direction.getDirection() == Direction.AxisDirection.POSITIVE)
/* 75 */       return of(this.min, BlockPos.max(this.min, this.max.offset(direction, offset))); 
/* 76 */     return of(BlockPos.min(this.min.offset(direction, offset), this.max), this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public ImmutableBlockBox move(Direction direction, int offset) {
/* 81 */     return (offset == 0) ? this : new ImmutableBlockBox(this.min.offset(direction, offset), this.max.offset(direction, offset));
/*    */   }
/*    */   
/*    */   public ImmutableBlockBox move(Vec3i offset) {
/* 85 */     return new ImmutableBlockBox(this.min.add(offset), this.max.add(offset));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/ImmutableBlockBox;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/ImmutableBlockBox;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/ImmutableBlockBox;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/ImmutableBlockBox;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/ImmutableBlockBox;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/ImmutableBlockBox;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos min() {
/*    */     return this.min;
/*    */   }
/*    */   
/*    */   public BlockPos max() {
/*    */     return this.max;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ImmutableBlockBox.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
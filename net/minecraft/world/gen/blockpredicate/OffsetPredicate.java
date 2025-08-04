/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ 
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ public abstract class OffsetPredicate implements BlockPredicate {
/*    */   protected final Vec3i offset;
/*    */   
/*    */   protected static <P extends OffsetPredicate> Products.P1<RecordCodecBuilder.Mu<P>, Vec3i> registerOffsetField(RecordCodecBuilder.Instance<P> instance) {
/* 15 */     return instance.group((App)Vec3i.createOffsetCodec(16).optionalFieldOf("offset", Vec3i.ZERO).forGetter(predicate -> predicate.offset));
/*    */   }
/*    */   
/*    */   protected OffsetPredicate(Vec3i offset) {
/* 19 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public final boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 23 */     return test(structureWorldAccess.getBlockState(blockPos.add(this.offset)));
/*    */   }
/*    */   
/*    */   protected abstract boolean test(BlockState paramBlockState);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\OffsetPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
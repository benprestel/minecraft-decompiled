/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ public class HasSturdyFacePredicate implements BlockPredicate {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3i.createOffsetCodec(16).optionalFieldOf("offset", Vec3i.ZERO).forGetter(()), (App)Direction.CODEC.fieldOf("direction").forGetter(())).apply((Applicative)instance, HasSturdyFacePredicate::new));
/*    */   }
/*    */   
/*    */   private final Vec3i offset;
/*    */   private final Direction face;
/*    */   public static final MapCodec<HasSturdyFacePredicate> CODEC;
/*    */   
/*    */   public HasSturdyFacePredicate(Vec3i offset, Direction face) {
/* 22 */     this.offset = offset;
/* 23 */     this.face = face;
/*    */   }
/*    */   
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 27 */     BlockPos blockPos2 = blockPos.add(this.offset);
/* 28 */     return structureWorldAccess.getBlockState(blockPos2).isSideSolidFullSquare((BlockView)structureWorldAccess, blockPos2, this.face);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 33 */     return BlockPredicateType.HAS_STURDY_FACE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\HasSturdyFacePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
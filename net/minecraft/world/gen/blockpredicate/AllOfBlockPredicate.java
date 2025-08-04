/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ class AllOfBlockPredicate
/*    */   extends CombinedBlockPredicate {
/*    */   public AllOfBlockPredicate(List<BlockPredicate> list) {
/* 12 */     super(list);
/*    */   }
/*    */   public static final MapCodec<AllOfBlockPredicate> CODEC = buildCodec(AllOfBlockPredicate::new);
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 16 */     for (BlockPredicate blockPredicate : this.predicates) {
/* 17 */       if (!blockPredicate.test(structureWorldAccess, blockPos)) {
/* 18 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 22 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 27 */     return BlockPredicateType.ALL_OF;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\AllOfBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
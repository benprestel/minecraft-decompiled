/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ class NotBlockPredicate implements BlockPredicate {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockPredicate.BASE_CODEC.fieldOf("predicate").forGetter(())).apply((Applicative)instance, NotBlockPredicate::new));
/*    */   }
/*    */   public static final MapCodec<NotBlockPredicate> CODEC;
/*    */   private final BlockPredicate predicate;
/*    */   
/*    */   public NotBlockPredicate(BlockPredicate predicate) {
/* 16 */     this.predicate = predicate;
/*    */   }
/*    */   
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 20 */     return !this.predicate.test(structureWorldAccess, blockPos);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 25 */     return BlockPredicateType.NOT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\NotBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
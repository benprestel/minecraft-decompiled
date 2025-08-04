/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ abstract class CombinedBlockPredicate implements BlockPredicate {
/*    */   protected CombinedBlockPredicate(List<BlockPredicate> predicates) {
/* 12 */     this.predicates = predicates;
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T extends CombinedBlockPredicate> MapCodec<T> buildCodec(Function<List<BlockPredicate>, T> combiner) {
/* 17 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockPredicate.BASE_CODEC.listOf().fieldOf("predicates").forGetter(())).apply((Applicative)instance, function));
/*    */   }
/*    */   
/*    */   protected final List<BlockPredicate> predicates;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\CombinedBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
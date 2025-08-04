/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ class MatchingBlocksBlockPredicate extends OffsetPredicate {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> registerOffsetField(instance).and((App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("blocks").forGetter(())).apply((Applicative)instance, MatchingBlocksBlockPredicate::new));
/*    */   }
/*    */   private final RegistryEntryList<Block> blocks;
/*    */   public static final MapCodec<MatchingBlocksBlockPredicate> CODEC;
/*    */   
/*    */   public MatchingBlocksBlockPredicate(Vec3i offset, RegistryEntryList<Block> blocks) {
/* 21 */     super(offset);
/* 22 */     this.blocks = blocks;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean test(BlockState state) {
/* 27 */     return state.isIn(this.blocks);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 32 */     return BlockPredicateType.MATCHING_BLOCKS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\MatchingBlocksBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
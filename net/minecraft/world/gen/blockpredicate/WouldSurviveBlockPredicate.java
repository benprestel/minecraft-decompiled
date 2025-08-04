/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ public class WouldSurviveBlockPredicate implements BlockPredicate {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3i.createOffsetCodec(16).optionalFieldOf("offset", Vec3i.ZERO).forGetter(()), (App)BlockState.CODEC.fieldOf("state").forGetter(())).apply((Applicative)instance, WouldSurviveBlockPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<WouldSurviveBlockPredicate> CODEC;
/*    */   
/*    */   private final Vec3i offset;
/*    */   private final BlockState state;
/*    */   
/*    */   protected WouldSurviveBlockPredicate(Vec3i offset, BlockState state) {
/* 22 */     this.offset = offset;
/* 23 */     this.state = state;
/*    */   }
/*    */   
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 27 */     return this.state.canPlaceAt((WorldView)structureWorldAccess, blockPos.add(this.offset));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 32 */     return BlockPredicateType.WOULD_SURVIVE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\WouldSurviveBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
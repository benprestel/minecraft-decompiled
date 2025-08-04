/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ public class InsideWorldBoundsBlockPredicate implements BlockPredicate {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3i.createOffsetCodec(16).optionalFieldOf("offset", BlockPos.ORIGIN).forGetter(())).apply((Applicative)instance, InsideWorldBoundsBlockPredicate::new));
/*    */   }
/*    */   public static final MapCodec<InsideWorldBoundsBlockPredicate> CODEC;
/*    */   private final Vec3i offset;
/*    */   
/*    */   public InsideWorldBoundsBlockPredicate(Vec3i offset) {
/* 17 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 21 */     return !structureWorldAccess.isOutOfHeightLimit(blockPos.add(this.offset));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 26 */     return BlockPredicateType.INSIDE_WORLD_BOUNDS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\InsideWorldBoundsBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
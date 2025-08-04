/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ @Deprecated
/*    */ public class SolidBlockPredicate extends OffsetPredicate {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> registerOffsetField(instance).apply((Applicative)instance, SolidBlockPredicate::new));
/*    */   }
/*    */   public static final MapCodec<SolidBlockPredicate> CODEC;
/*    */   public SolidBlockPredicate(Vec3i vec3i) {
/* 15 */     super(vec3i);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean test(BlockState state) {
/* 20 */     return state.isSolid();
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 25 */     return BlockPredicateType.SOLID;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\SolidBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
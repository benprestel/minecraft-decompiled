/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityCollisionHandler;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class CobwebBlock extends Block {
/*    */   public static final MapCodec<CobwebBlock> CODEC = createCodec(CobwebBlock::new);
/*    */   
/*    */   public MapCodec<CobwebBlock> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */   
/*    */   public CobwebBlock(AbstractBlock.Settings settings) {
/* 21 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 26 */     Vec3d vec3d = new Vec3d(0.25D, 0.05000000074505806D, 0.25D);
/* 27 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (livingEntity.hasStatusEffect(StatusEffects.WEAVING)) {
/* 28 */         vec3d = new Vec3d(0.5D, 0.25D, 0.5D);
/*    */       } }
/*    */     
/* 31 */     entity.slowMovement(state, vec3d);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CobwebBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
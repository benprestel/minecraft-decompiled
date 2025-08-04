/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SlimeBlock
/*    */   extends TranslucentBlock {
/*    */   public static final MapCodec<SlimeBlock> CODEC = createCodec(SlimeBlock::new);
/*    */   
/*    */   public MapCodec<SlimeBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SlimeBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 25 */     if (!entity.bypassesLandingEffects()) {
/* 26 */       entity.handleFallDamage(fallDistance, 0.0F, world.getDamageSources().fall());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void onEntityLand(BlockView world, Entity entity) {
/* 32 */     if (entity.bypassesLandingEffects()) {
/* 33 */       super.onEntityLand(world, entity);
/*    */     } else {
/* 35 */       bounce(entity);
/*    */     } 
/*    */   }
/*    */   
/*    */   private void bounce(Entity entity) {
/* 40 */     Vec3d vec3d = entity.getVelocity();
/* 41 */     if (vec3d.y < 0.0D) {
/* 42 */       double d = (entity instanceof net.minecraft.entity.LivingEntity) ? 1.0D : 0.8D;
/* 43 */       entity.setVelocity(vec3d.x, -vec3d.y * d, vec3d.z);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/* 49 */     double d = Math.abs((entity.getVelocity()).y);
/* 50 */     if (d < 0.1D && !entity.bypassesSteppingEffects()) {
/* 51 */       double e = 0.4D + d * 0.2D;
/* 52 */       entity.setVelocity(entity.getVelocity().multiply(e, 1.0D, e));
/*    */     } 
/*    */     
/* 55 */     super.onSteppedOn(world, pos, state, entity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SlimeBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
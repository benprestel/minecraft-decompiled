/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ConjureFangsGoal
/*     */   extends SpellcastingIllagerEntity.CastSpellGoal
/*     */ {
/*     */   ConjureFangsGoal(EvokerEntity evokerEntity) {
/*     */     super(evokerEntity);
/*     */   }
/*     */   
/*     */   protected int getSpellTicks() {
/* 126 */     return 40;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int startTimeDelay() {
/* 131 */     return 100;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void castSpell() {
/* 136 */     LivingEntity livingEntity = this.field_7265.getTarget();
/* 137 */     double d = Math.min(livingEntity.getY(), this.field_7265.getY());
/* 138 */     double e = Math.max(livingEntity.getY(), this.field_7265.getY()) + 1.0D;
/* 139 */     float f = (float)MathHelper.atan2(livingEntity.getZ() - this.field_7265.getZ(), livingEntity.getX() - this.field_7265.getX());
/* 140 */     if (this.field_7265.squaredDistanceTo((Entity)livingEntity) < 9.0D) {
/* 141 */       int i; for (i = 0; i < 5; i++) {
/* 142 */         float g = f + i * 3.1415927F * 0.4F;
/* 143 */         conjureFangs(this.field_7265.getX() + MathHelper.cos(g) * 1.5D, this.field_7265.getZ() + MathHelper.sin(g) * 1.5D, d, e, g, 0);
/*     */       } 
/*     */       
/* 146 */       for (i = 0; i < 8; i++) {
/* 147 */         float g = f + i * 3.1415927F * 2.0F / 8.0F + 1.2566371F;
/* 148 */         conjureFangs(this.field_7265.getX() + MathHelper.cos(g) * 2.5D, this.field_7265.getZ() + MathHelper.sin(g) * 2.5D, d, e, g, 3);
/*     */       } 
/*     */     } else {
/* 151 */       for (int i = 0; i < 16; i++) {
/* 152 */         double h = 1.25D * (i + 1);
/* 153 */         int j = 1 * i;
/* 154 */         conjureFangs(this.field_7265.getX() + MathHelper.cos(f) * h, this.field_7265.getZ() + MathHelper.sin(f) * h, d, e, f, j);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void conjureFangs(double x, double z, double maxY, double y, float yaw, int warmup) {
/* 160 */     BlockPos blockPos = BlockPos.ofFloored(x, y, z);
/* 161 */     boolean bl = false;
/* 162 */     double d = 0.0D;
/*     */     
/*     */     do {
/* 165 */       BlockPos blockPos2 = blockPos.down();
/* 166 */       BlockState blockState = this.field_7265.getWorld().getBlockState(blockPos2);
/* 167 */       if (blockState.isSideSolidFullSquare((BlockView)this.field_7265.getWorld(), blockPos2, Direction.UP)) {
/* 168 */         if (!this.field_7265.getWorld().isAir(blockPos)) {
/* 169 */           BlockState blockState2 = this.field_7265.getWorld().getBlockState(blockPos);
/* 170 */           VoxelShape voxelShape = blockState2.getCollisionShape((BlockView)this.field_7265.getWorld(), blockPos);
/* 171 */           if (!voxelShape.isEmpty()) {
/* 172 */             d = voxelShape.getMax(Direction.Axis.Y);
/*     */           }
/*     */         } 
/*     */         
/* 176 */         bl = true;
/*     */         
/*     */         break;
/*     */       } 
/* 180 */       blockPos = blockPos.down();
/* 181 */     } while (blockPos.getY() >= MathHelper.floor(maxY) - 1);
/*     */     
/* 183 */     if (bl) {
/* 184 */       this.field_7265.getWorld().spawnEntity(new EvokerFangsEntity(this.field_7265.getWorld(), x, blockPos.getY() + d, z, yaw, warmup, (LivingEntity)this.field_7265));
/* 185 */       this.field_7265.getWorld().emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, new Vec3d(x, blockPos.getY() + d, z), GameEvent.Emitter.of((Entity)this.field_7265));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSoundPrepare() {
/* 191 */     return SoundEvents.ENTITY_EVOKER_PREPARE_ATTACK;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SpellcastingIllagerEntity.Spell getSpell() {
/* 196 */     return SpellcastingIllagerEntity.Spell.FANGS;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EvokerEntity$ConjureFangsGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
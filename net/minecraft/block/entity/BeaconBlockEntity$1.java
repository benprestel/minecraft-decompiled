/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.screen.BeaconScreenHandler;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.sound.SoundEvents;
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
/*     */ class null
/*     */   implements PropertyDelegate
/*     */ {
/*     */   null(BeaconBlockEntity beaconBlockEntity) {}
/*     */   
/*     */   public int get(int index) {
/*  84 */     switch (index) { case 0: case 1: case 2:  }  return 
/*     */ 
/*     */ 
/*     */       
/*  88 */       0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(int index, int value) {
/*  94 */     switch (index) {
/*     */       case 0:
/*  96 */         this.field_17379.level = value;
/*     */         break;
/*     */       case 1:
/*  99 */         if (!this.field_17379.world.isClient && !this.field_17379.beamSegments.isEmpty()) {
/* 100 */           BeaconBlockEntity.playSound(this.field_17379.world, this.field_17379.pos, SoundEvents.BLOCK_BEACON_POWER_SELECT);
/*     */         }
/*     */         
/* 103 */         this.field_17379.primary = BeaconBlockEntity.getEffectOrNull(BeaconScreenHandler.getStatusEffectForRawId(value));
/*     */         break;
/*     */       case 2:
/* 106 */         this.field_17379.secondary = BeaconBlockEntity.getEffectOrNull(BeaconScreenHandler.getStatusEffectForRawId(value));
/*     */         break;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int size() {
/* 112 */     return 3;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BeaconBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
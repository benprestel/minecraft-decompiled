/*     */ package net.minecraft.world.gen.feature.util;
/*     */ 
/*     */ import java.util.OptionalInt;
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
/*     */ public final class Bounded
/*     */   extends CaveSurface
/*     */ {
/*     */   private final int floor;
/*     */   private final int ceiling;
/*     */   
/*     */   protected Bounded(int floor, int ceiling) {
/*  93 */     this.floor = floor;
/*  94 */     this.ceiling = ceiling;
/*  95 */     if (getHeight() < 0) {
/*  96 */       throw new IllegalArgumentException("Column of negative height: " + String.valueOf(this));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public OptionalInt getCeilingHeight() {
/* 102 */     return OptionalInt.of(this.ceiling);
/*     */   }
/*     */ 
/*     */   
/*     */   public OptionalInt getFloorHeight() {
/* 107 */     return OptionalInt.of(this.floor);
/*     */   }
/*     */ 
/*     */   
/*     */   public OptionalInt getOptionalHeight() {
/* 112 */     return OptionalInt.of(getHeight());
/*     */   }
/*     */   
/*     */   public int getCeiling() {
/* 116 */     return this.ceiling;
/*     */   }
/*     */   
/*     */   public int getFloor() {
/* 120 */     return this.floor;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 124 */     return this.ceiling - this.floor - 1;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 128 */     return "C(" + this.ceiling + "-" + this.floor + ")";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\CaveSurface$Bounded.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
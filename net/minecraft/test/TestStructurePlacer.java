/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TestStructurePlacer
/*    */   implements TestRunContext.TestStructureSpawner
/*    */ {
/*    */   private static final int MARGIN_X = 5;
/*    */   private static final int MARGIN_Z = 6;
/*    */   private final int testsPerRow;
/*    */   private int testsInCurrentRow;
/*    */   private Box box;
/*    */   
/*    */   public TestStructurePlacer(BlockPos origin, int testsPerRow, boolean clearBeforeBatch) {
/* 24 */     this.maxX = -1.0F; this.statesToClear = new ArrayList<>(); this.testsPerRow = testsPerRow;
/* 25 */     this.mutablePos = origin.mutableCopy();
/* 26 */     this.box = new Box((BlockPos)this.mutablePos);
/* 27 */     this.origin = origin;
/* 28 */     this.clearBeforeBatch = clearBeforeBatch;
/*    */   }
/*    */   private final BlockPos.Mutable mutablePos; private final BlockPos origin; private final boolean clearBeforeBatch; private float maxX; private final Collection<GameTestState> statesToClear;
/*    */   
/*    */   public void onBatch(ServerWorld world) {
/* 33 */     if (this.clearBeforeBatch) {
/* 34 */       this.statesToClear.forEach(state -> {
/*    */             BlockBox blockBox = state.getTestInstanceBlockEntity().getBlockBox();
/*    */             TestInstanceUtil.clearArea(blockBox, serverWorld);
/*    */           });
/* 38 */       this.statesToClear.clear();
/* 39 */       this.box = new Box(this.origin);
/* 40 */       this.mutablePos.set((Vec3i)this.origin);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<GameTestState> spawnStructure(GameTestState gameTestState) {
/* 46 */     BlockPos blockPos = new BlockPos((Vec3i)this.mutablePos);
/* 47 */     gameTestState.setTestBlockPos(blockPos);
/* 48 */     GameTestState gameTestState2 = gameTestState.init();
/* 49 */     if (gameTestState2 == null) {
/* 50 */       return Optional.empty();
/*    */     }
/* 52 */     gameTestState2.startCountdown(1);
/* 53 */     Box box = gameTestState.getTestInstanceBlockEntity().getBox();
/* 54 */     this.box = this.box.union(box);
/* 55 */     this.mutablePos.move((int)box.getLengthX() + 5, 0, 0);
/* 56 */     if (this.mutablePos.getX() > this.maxX) {
/* 57 */       this.maxX = this.mutablePos.getX();
/*    */     }
/*    */     
/* 60 */     if (++this.testsInCurrentRow >= this.testsPerRow) {
/* 61 */       this.testsInCurrentRow = 0;
/* 62 */       this.mutablePos.move(0, 0, (int)this.box.getLengthZ() + 6);
/* 63 */       this.mutablePos.setX(this.origin.getX());
/* 64 */       this.box = new Box((BlockPos)this.mutablePos);
/*    */     } 
/*    */     
/* 67 */     this.statesToClear.add(gameTestState);
/* 68 */     return Optional.of(gameTestState);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestStructurePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
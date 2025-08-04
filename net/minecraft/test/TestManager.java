/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.util.Util;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TestManager
/*    */ {
/*    */   public static final TestManager INSTANCE = new TestManager();
/*    */   @Nullable
/*    */   private TestRunContext runContext;
/* 17 */   private final Collection<GameTestState> tests = Lists.newCopyOnWriteArrayList(); private State state = State.IDLE; private volatile boolean shouldTick = false;
/*    */   
/*    */   public void start(GameTestState test) {
/* 20 */     this.tests.add(test);
/*    */   }
/*    */   
/*    */   public void clear() {
/* 24 */     if (this.state != State.IDLE) {
/* 25 */       this.state = State.HALTING; return;
/*    */     } 
/* 27 */     this.tests.clear();
/* 28 */     if (this.runContext != null) {
/* 29 */       this.runContext.clear();
/* 30 */       this.runContext = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void setRunContext(TestRunContext runContext) {
/* 36 */     if (this.runContext != null) {
/* 37 */       Util.logErrorOrPause("The runner was already set in GameTestTicker");
/*    */     }
/*    */     
/* 40 */     this.runContext = runContext;
/*    */   }
/*    */   
/*    */   public void startTicking() {
/* 44 */     this.shouldTick = true;
/*    */   }
/*    */   
/*    */   public void tick() {
/* 48 */     if (this.runContext == null || !this.shouldTick)
/* 49 */       return;  this.state = State.RUNNING;
/* 50 */     this.tests.forEach(test -> test.tick(this.runContext));
/* 51 */     this.tests.removeIf(GameTestState::isCompleted);
/* 52 */     State state = this.state;
/* 53 */     this.state = State.IDLE;
/* 54 */     if (state == State.HALTING)
/* 55 */       clear(); 
/*    */   }
/*    */   
/*    */   private enum State {
/*    */     IDLE, RUNNING, HALTING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
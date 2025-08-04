/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Collectors;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TestSet
/*     */ {
/*     */   private static final char NOT_STARTED = ' ';
/*     */   private static final char RUNNING = '_';
/*     */   private static final char PASS = '+';
/*     */   
/*     */   public TestSet() {
/*  18 */     this.tests = Lists.newArrayList(); this.listeners = Lists.newArrayList();
/*     */   } private static final char OPTIONAL_FAIL = 'x'; private static final char REQUIRED_FAIL = 'X'; private final Collection<GameTestState> tests; private final Collection<TestListener> listeners;
/*     */   public TestSet(Collection<GameTestState> tests) {
/*  21 */     this.tests = Lists.newArrayList(); this.listeners = Lists.newArrayList(); this.tests.addAll(tests);
/*     */   }
/*     */   
/*     */   public void add(GameTestState test) {
/*  25 */     this.tests.add(test);
/*  26 */     Objects.requireNonNull(test); this.listeners.forEach(test::addListener);
/*     */   }
/*     */   
/*     */   public void addListener(TestListener listener) {
/*  30 */     this.listeners.add(listener);
/*  31 */     this.tests.forEach(test -> test.addListener(testListener));
/*     */   }
/*     */   
/*     */   public void addListener(Consumer<GameTestState> onFailed) {
/*  35 */     addListener(new TestListener(this, onFailed)
/*     */         {
/*     */           public void onStarted(GameTestState test) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public void onPassed(GameTestState test, TestRunContext context) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public void onFailed(GameTestState test, TestRunContext context) {
/*  46 */             this.field_25304.accept(test);
/*     */           }
/*     */ 
/*     */           
/*     */           public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {}
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFailedRequiredTestCount() {
/*  56 */     return (int)this.tests.stream().filter(GameTestState::isFailed).filter(GameTestState::isRequired).count();
/*     */   }
/*     */   
/*     */   public int getFailedOptionalTestCount() {
/*  60 */     return (int)this.tests.stream().filter(GameTestState::isFailed).filter(GameTestState::isOptional).count();
/*     */   }
/*     */   
/*     */   public int getCompletedTestCount() {
/*  64 */     return (int)this.tests.stream().filter(GameTestState::isCompleted).count();
/*     */   }
/*     */   
/*     */   public boolean failed() {
/*  68 */     return (getFailedRequiredTestCount() > 0);
/*     */   }
/*     */   
/*     */   public boolean hasFailedOptionalTests() {
/*  72 */     return (getFailedOptionalTestCount() > 0);
/*     */   }
/*     */   
/*     */   public Collection<GameTestState> getRequiredTests() {
/*  76 */     return (Collection<GameTestState>)this.tests.stream().filter(GameTestState::isFailed).filter(GameTestState::isRequired).collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public Collection<GameTestState> getOptionalTests() {
/*  80 */     return (Collection<GameTestState>)this.tests.stream().filter(GameTestState::isFailed).filter(GameTestState::isOptional).collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public int getTestCount() {
/*  84 */     return this.tests.size();
/*     */   }
/*     */   
/*     */   public boolean isDone() {
/*  88 */     return (getCompletedTestCount() == getTestCount());
/*     */   }
/*     */   
/*     */   public String getResultString() {
/*  92 */     StringBuffer stringBuffer = new StringBuffer();
/*  93 */     stringBuffer.append('[');
/*  94 */     this.tests.forEach(test -> {
/*     */           if (!test.isStarted()) {
/*     */             stringBuffer.append(' ');
/*     */           } else if (test.isPassed()) {
/*     */             stringBuffer.append('+');
/*     */           } else if (test.isFailed()) {
/*     */             stringBuffer.append(test.isRequired() ? 88 : 120);
/*     */           } else {
/*     */             stringBuffer.append('_');
/*     */           } 
/*     */         });
/* 105 */     stringBuffer.append(']');
/* 106 */     return stringBuffer.toString();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 110 */     return getResultString();
/*     */   }
/*     */   
/*     */   public void remove(GameTestState state) {
/* 114 */     this.tests.remove(state);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
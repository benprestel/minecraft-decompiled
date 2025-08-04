/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.apache.commons.lang3.exception.ExceptionUtils;
/*     */ 
/*     */ class StructureTestListener
/*     */   implements TestListener
/*     */ {
/*  20 */   private int attempt = 0, successes = 0;
/*     */ 
/*     */   
/*     */   public void onStarted(GameTestState test) {
/*  24 */     this.attempt++;
/*     */   }
/*     */   
/*     */   private void retry(GameTestState state, TestRunContext context, boolean lastPassed) {
/*  28 */     TestAttemptConfig testAttemptConfig = state.getTestAttemptConfig();
/*  29 */     String string = String.format("[Run: %4d, Ok: %4d, Fail: %4d", new Object[] { Integer.valueOf(this.attempt), Integer.valueOf(this.successes), Integer.valueOf(this.attempt - this.successes) });
/*  30 */     if (!testAttemptConfig.isDisabled()) {
/*  31 */       string = string + string;
/*     */     }
/*     */     
/*  34 */     string = string + "]";
/*  35 */     String string2 = String.valueOf(state.getId()) + " " + String.valueOf(state.getId()) + "! " + (lastPassed ? "passed" : "failed") + "ms";
/*  36 */     String string3 = String.format("%-53s%s", new Object[] { string, string2 });
/*  37 */     if (lastPassed) {
/*  38 */       passTest(state, string3);
/*     */     } else {
/*  40 */       sendMessageToAllPlayers(state.getWorld(), Formatting.RED, string3);
/*     */     } 
/*     */     
/*  43 */     if (testAttemptConfig.shouldTestAgain(this.attempt, this.successes)) {
/*  44 */       context.retry(state);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPassed(GameTestState test, TestRunContext context) {
/*  50 */     this.successes++;
/*  51 */     if (test.getTestAttemptConfig().needsMultipleAttempts()) {
/*  52 */       retry(test, context, true); return;
/*  53 */     }  if (!test.isFlaky()) {
/*  54 */       passTest(test, String.valueOf(test.getId()) + " passed! (" + String.valueOf(test.getId()) + "ms)"); return;
/*     */     } 
/*  56 */     if (this.successes >= test.getRequiredSuccesses()) {
/*  57 */       passTest(test, String.valueOf(test) + " passed " + String.valueOf(test) + " times of " + this.successes + " attempts.");
/*     */     } else {
/*  59 */       sendMessageToAllPlayers(test.getWorld(), Formatting.GREEN, "Flaky test " + String.valueOf(test) + " succeeded, attempt: " + this.attempt + " successes: " + this.successes);
/*  60 */       context.retry(test);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onFailed(GameTestState test, TestRunContext context) {
/*  67 */     if (!test.isFlaky()) {
/*  68 */       failTest(test, test.getThrowable());
/*  69 */       if (test.getTestAttemptConfig().needsMultipleAttempts())
/*  70 */         retry(test, context, false); 
/*     */       return;
/*     */     } 
/*  73 */     TestInstance testInstance = test.getInstance();
/*  74 */     String string = "Flaky test " + String.valueOf(test) + " failed, attempt: " + this.attempt + "/" + testInstance.getMaxAttempts();
/*  75 */     if (testInstance.getRequiredSuccesses() > 1) {
/*  76 */       string = string + ", successes: " + string + " (" + this.successes + " required)";
/*     */     }
/*     */     
/*  79 */     sendMessageToAllPlayers(test.getWorld(), Formatting.YELLOW, string);
/*  80 */     if (test.getMaxAttempts() - this.attempt + this.successes >= test.getRequiredSuccesses()) {
/*  81 */       context.retry(test);
/*     */     } else {
/*  83 */       failTest(test, new NotEnoughSuccessesError(this.attempt, this.successes, test));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {
/*  90 */     nextState.addListener(this);
/*     */   }
/*     */   
/*     */   public static void passTest(GameTestState test, String output) {
/*  94 */     getTestInstanceBlockEntity(test).ifPresent(testInstanceBlockEntity -> testInstanceBlockEntity.setFinished());
/*  95 */     finishPassedTest(test, output);
/*     */   }
/*     */   
/*     */   private static void finishPassedTest(GameTestState test, String output) {
/*  99 */     sendMessageToAllPlayers(test.getWorld(), Formatting.GREEN, output);
/* 100 */     TestFailureLogger.passTest(test);
/*     */   }
/*     */   
/*     */   protected static void failTest(GameTestState test, Throwable output) {
/*     */     MutableText mutableText;
/* 105 */     if (output instanceof GameTestException) { GameTestException gameTestException = (GameTestException)output;
/* 106 */       Text text = gameTestException.getText(); }
/*     */     else
/* 108 */     { mutableText = Text.literal(Util.getInnermostMessage(output)); }
/*     */ 
/*     */     
/* 111 */     getTestInstanceBlockEntity(test).ifPresent(testInstanceBlockEntity -> testInstanceBlockEntity.setErrorMessage(text));
/* 112 */     finishFailedTest(test, output);
/*     */   }
/*     */   
/*     */   protected static void finishFailedTest(GameTestState test, Throwable output) {
/* 116 */     String string = output.getMessage() + output.getMessage();
/* 117 */     String string2 = (test.isRequired() ? "" : "(optional) ") + (test.isRequired() ? "" : "(optional) ") + " failed! " + String.valueOf(test.getId());
/* 118 */     sendMessageToAllPlayers(test.getWorld(), test.isRequired() ? Formatting.RED : Formatting.YELLOW, string2);
/* 119 */     Throwable throwable = (Throwable)MoreObjects.firstNonNull(ExceptionUtils.getRootCause(output), output);
/* 120 */     if (throwable instanceof PositionedException) { PositionedException positionedException = (PositionedException)throwable;
/* 121 */       addGameTestMarker(test.getWorld(), positionedException.getPos(), positionedException.getDebugMessage()); }
/*     */ 
/*     */     
/* 124 */     TestFailureLogger.failTest(test);
/*     */   }
/*     */   
/*     */   private static Optional<TestInstanceBlockEntity> getTestInstanceBlockEntity(GameTestState state) {
/* 128 */     ServerWorld serverWorld = state.getWorld();
/* 129 */     Optional<BlockPos> optional = Optional.ofNullable(state.getPos());
/* 130 */     return optional.flatMap(pos -> serverWorld.getBlockEntity(pos, BlockEntityType.TEST_INSTANCE_BLOCK));
/*     */   }
/*     */   
/*     */   protected static void sendMessageToAllPlayers(ServerWorld world, Formatting formatting, String message) {
/* 134 */     world.getPlayers(player -> true).forEach(player -> player.sendMessage((Text)Text.literal(string).formatted(formatting)));
/*     */   }
/*     */   
/*     */   private static void addGameTestMarker(ServerWorld world, BlockPos pos, String message) {
/* 138 */     DebugInfoSender.addGameTestMarker(world, pos, message, -2130771968, 2147483647);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\StructureTestListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.CommandFunctionManager;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.slf4j.Logger;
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
/*     */ public final class Function
/*     */   extends Record
/*     */   implements TestEnvironmentDefinition
/*     */ {
/*     */   private final Optional<Identifier> setupFunction;
/*     */   private final Optional<Identifier> teardownFunction;
/*  73 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.optionalFieldOf("setup").forGetter(Function::setupFunction), (App)Identifier.CODEC.optionalFieldOf("teardown").forGetter(Function::teardownFunction)).apply((Applicative)instance, Function::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<Function> CODEC;
/*     */ 
/*     */   
/*     */   public void setup(ServerWorld world) {
/*  82 */     this.setupFunction.ifPresent(functionId -> executeFunction(serverWorld, functionId));
/*     */   }
/*     */ 
/*     */   
/*     */   public void teardown(ServerWorld world) {
/*  87 */     this.teardownFunction.ifPresent(functionId -> executeFunction(serverWorld, functionId));
/*     */   }
/*     */   
/*     */   private static void executeFunction(ServerWorld world, Identifier functionId) {
/*  91 */     MinecraftServer minecraftServer = world.getServer();
/*  92 */     CommandFunctionManager commandFunctionManager = minecraftServer.getCommandFunctionManager();
/*  93 */     Optional<CommandFunction<ServerCommandSource>> optional = commandFunctionManager.getFunction(functionId);
/*  94 */     if (optional.isPresent()) {
/*  95 */       ServerCommandSource serverCommandSource = minecraftServer.getCommandSource().withLevel(2).withSilent().withWorld(world);
/*  96 */       commandFunctionManager.execute(optional.get(), serverCommandSource);
/*     */     } else {
/*  98 */       LOGGER.error("Test Batch failed for non-existent function {}", functionId);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MapCodec<Function> getCodec() {
/* 104 */     return CODEC;
/*     */   }
/*     */   
/*     */   public Function(Optional<Identifier> optional, Optional<Identifier> optional2) {
/*     */     this.setupFunction = optional;
/*     */     this.teardownFunction = optional2;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Optional<Identifier> setupFunction() {
/*     */     return this.setupFunction;
/*     */   }
/*     */   
/*     */   public Optional<Identifier> teardownFunction() {
/*     */     return this.teardownFunction;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestEnvironmentDefinition$Function.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
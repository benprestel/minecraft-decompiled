/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.BlockStateArgument;
/*     */ import net.minecraft.command.argument.BlockStateArgumentType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ public class SetBlockCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  23 */     Predicate<CachedBlockPosition> predicate = pos -> pos.getWorld().isAir(pos.getBlockPos());
/*  24 */     dispatcher.register(
/*  25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("setblock")
/*  26 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  27 */         .then(
/*  28 */           CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  29 */           .then((
/*  30 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("block", (ArgumentType<T>)BlockStateArgumentType.blockState(commandRegistryAccess))
/*     */ 
/*     */             
/*  33 */             .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, null, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  41 */             .then(
/*  42 */               CommandManager.literal("destroy")
/*     */ 
/*     */               
/*  45 */               .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockStateArgumentType.getBlockState(context, "block"), Mode.DESTROY, null, false))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  54 */             .then(
/*  55 */               CommandManager.literal("keep")
/*     */ 
/*     */               
/*  58 */               .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, predicate, false))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  67 */             .then(
/*  68 */               CommandManager.literal("replace")
/*     */ 
/*     */               
/*  71 */               .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, null, false))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  80 */             .then(
/*  81 */               CommandManager.literal("strict")
/*     */ 
/*     */               
/*  84 */               .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, null, true))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.setblock.failed"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, BlockPos pos, BlockStateArgument block, Mode mode, @Nullable Predicate<CachedBlockPosition> condition, boolean strict) throws CommandSyntaxException {
/*     */     boolean bl;
/* 106 */     ServerWorld serverWorld = source.getWorld();
/* 107 */     if (serverWorld.isDebugWorld())
/* 108 */       throw FAILED_EXCEPTION.create(); 
/* 109 */     if (condition != null && !condition.test(new CachedBlockPosition((WorldView)serverWorld, pos, true))) {
/* 110 */       throw FAILED_EXCEPTION.create();
/*     */     }
/*     */     
/* 113 */     if (mode == Mode.DESTROY) {
/* 114 */       serverWorld.breakBlock(pos, true);
/* 115 */       bl = (!block.getBlockState().isAir() || !serverWorld.getBlockState(pos).isAir());
/*     */     } else {
/* 117 */       bl = true;
/*     */     } 
/*     */     
/* 120 */     BlockState blockState = serverWorld.getBlockState(pos);
/* 121 */     if (bl && !block.setBlockState(serverWorld, pos, 0x2 | (strict ? 816 : 256)))
/*     */     {
/*     */ 
/*     */       
/* 125 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 127 */     if (!strict) {
/* 128 */       serverWorld.onStateReplacedWithCommands(pos, blockState);
/*     */     }
/*     */     
/* 131 */     source.sendFeedback(() -> Text.translatable("commands.setblock.success", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }), true);
/* 132 */     return 1; } public enum Mode { REPLACE, DESTROY; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SetBlockCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
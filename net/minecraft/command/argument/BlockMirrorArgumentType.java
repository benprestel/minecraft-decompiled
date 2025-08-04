/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ 
/*    */ public class BlockMirrorArgumentType extends EnumArgumentType<BlockMirror> {
/*    */   private BlockMirrorArgumentType() {
/*  9 */     super(BlockMirror.CODEC, BlockMirror::values);
/*    */   }
/*    */   
/*    */   public static EnumArgumentType<BlockMirror> blockMirror() {
/* 13 */     return new BlockMirrorArgumentType();
/*    */   }
/*    */   
/*    */   public static BlockMirror getBlockMirror(CommandContext<ServerCommandSource> context, String id) {
/* 17 */     return (BlockMirror)context.getArgument(id, BlockMirror.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockMirrorArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
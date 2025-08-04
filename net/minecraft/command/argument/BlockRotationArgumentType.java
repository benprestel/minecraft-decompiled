/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ 
/*    */ public class BlockRotationArgumentType extends EnumArgumentType<BlockRotation> {
/*    */   private BlockRotationArgumentType() {
/*  9 */     super(BlockRotation.CODEC, BlockRotation::values);
/*    */   }
/*    */   
/*    */   public static BlockRotationArgumentType blockRotation() {
/* 13 */     return new BlockRotationArgumentType();
/*    */   }
/*    */   
/*    */   public static BlockRotation getBlockRotation(CommandContext<ServerCommandSource> context, String id) {
/* 17 */     return (BlockRotation)context.getArgument(id, BlockRotation.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockRotationArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
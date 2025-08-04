/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec2f;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public interface PosArgument
/*    */ {
/*    */   Vec3d getPos(ServerCommandSource paramServerCommandSource);
/*    */   
/*    */   default BlockPos toAbsoluteBlockPos(ServerCommandSource source) {
/* 14 */     return BlockPos.ofFloored((Position)getPos(source));
/*    */   }
/*    */   
/*    */   Vec2f getRotation(ServerCommandSource paramServerCommandSource);
/*    */   
/*    */   boolean isXRelative();
/*    */   
/*    */   boolean isYRelative();
/*    */   
/*    */   boolean isZRelative();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\PosArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
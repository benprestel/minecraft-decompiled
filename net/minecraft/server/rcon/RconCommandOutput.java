/*    */ package net.minecraft.server.rcon;
/*    */ 
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.command.CommandOutput;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.Vec2f;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ public class RconCommandOutput
/*    */   implements CommandOutput {
/*    */   private static final String RCON_NAME = "Rcon";
/*    */   private static final Text RCON_NAME_TEXT = (Text)Text.literal("Rcon");
/*    */   
/*    */   public RconCommandOutput(MinecraftServer server) {
/* 18 */     this.buffer = new StringBuffer(); this.server = server;
/*    */   }
/*    */   private final StringBuffer buffer; private final MinecraftServer server;
/*    */   public void clear() {
/* 22 */     this.buffer.setLength(0);
/*    */   }
/*    */   
/*    */   public String asString() {
/* 26 */     return this.buffer.toString();
/*    */   }
/*    */   
/*    */   public ServerCommandSource createRconCommandSource() {
/* 30 */     ServerWorld serverWorld = this.server.getOverworld();
/* 31 */     return new ServerCommandSource(this, Vec3d.of((Vec3i)serverWorld.getSpawnPos()), Vec2f.ZERO, serverWorld, 4, "Rcon", RCON_NAME_TEXT, this.server, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public void sendMessage(Text message) {
/* 36 */     this.buffer.append(message.getString());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldReceiveFeedback() {
/* 41 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldTrackOutput() {
/* 46 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldBroadcastConsoleToOps() {
/* 51 */     return this.server.shouldBroadcastRconToOps();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\RconCommandOutput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
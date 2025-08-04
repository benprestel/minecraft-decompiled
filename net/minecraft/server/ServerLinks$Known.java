/*    */ package net.minecraft.server;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.net.URI;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Known
/*    */ {
/* 60 */   BUG_REPORT(0, "report_bug"), COMMUNITY_GUIDELINES(1, "community_guidelines"), SUPPORT(2, "support"), STATUS(3, "status"), FEEDBACK(4, "feedback"), COMMUNITY(5, "community"), WEBSITE(6, "website"), FORUMS(7, "forums"), NEWS(8, "news"), ANNOUNCEMENTS(9, "announcements"); private static final IntFunction<Known> FROM_ID; public static final PacketCodec<ByteBuf, Known> CODEC; static { FROM_ID = ValueLists.createIndexToValueFunction(known -> known.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     
/* 62 */     CODEC = PacketCodecs.indexed(FROM_ID, known -> known.id); }
/*    */   
/*    */   private final int id; private final String name;
/*    */   
/*    */   Known(int id, String name) {
/* 67 */     this.id = id;
/* 68 */     this.name = name;
/*    */   }
/*    */   
/*    */   private Text getText() {
/* 72 */     return (Text)Text.translatable("known_server_link." + this.name);
/*    */   }
/*    */   
/*    */   public ServerLinks.Entry createEntry(URI link) {
/* 76 */     return ServerLinks.Entry.create(this, link);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerLinks$Known.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
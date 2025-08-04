/*    */ package net.minecraft.server.filter;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ 
/*    */ public interface TextStream
/*    */ {
/*    */   public static final TextStream UNFILTERED = new TextStream() {
/*    */       public CompletableFuture<FilteredMessage> filterText(String text) {
/* 11 */         return CompletableFuture.completedFuture(FilteredMessage.permitted(text));
/*    */       }
/*    */ 
/*    */       
/*    */       public CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts) {
/* 16 */         return CompletableFuture.completedFuture((List<FilteredMessage>)texts.stream().map(FilteredMessage::permitted).collect(ImmutableList.toImmutableList()));
/*    */       }
/*    */     };
/*    */   
/*    */   default void onConnect() {}
/*    */   
/*    */   default void onDisconnect() {}
/*    */   
/*    */   CompletableFuture<FilteredMessage> filterText(String paramString);
/*    */   
/*    */   CompletableFuture<List<FilteredMessage>> filterTexts(List<String> paramList);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\filter\TextStream.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
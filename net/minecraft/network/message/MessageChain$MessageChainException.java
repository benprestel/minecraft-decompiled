/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.TextifiedException;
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
/*     */ public class MessageChainException
/*     */   extends TextifiedException
/*     */ {
/*     */   static final Text MISSING_PROFILE_KEY_EXCEPTION = (Text)Text.translatable("chat.disabled.missingProfileKey");
/*     */   static final Text CHAIN_BROKEN_EXCEPTION = (Text)Text.translatable("chat.disabled.chain_broken");
/*     */   static final Text EXPIRED_PROFILE_KEY_EXCEPTION = (Text)Text.translatable("chat.disabled.expiredProfileKey");
/*     */   static final Text INVALID_SIGNATURE_EXCEPTION = (Text)Text.translatable("chat.disabled.invalid_signature");
/*     */   static final Text OUT_OF_ORDER_CHAT_EXCEPTION = (Text)Text.translatable("chat.disabled.out_of_order_chat");
/*     */   
/*     */   public MessageChainException(Text message) {
/* 100 */     super(message);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageChain$MessageChainException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
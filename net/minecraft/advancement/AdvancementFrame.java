/*    */ package net.minecraft.advancement;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum AdvancementFrame
/*    */   implements StringIdentifiable {
/*    */   TASK("task", Formatting.GREEN),
/*    */   CHALLENGE("challenge", Formatting.DARK_PURPLE),
/*    */   GOAL("goal", Formatting.GREEN);
/*    */   public static final Codec<AdvancementFrame> CODEC;
/*    */   private final String id;
/*    */   private final Formatting titleFormat;
/*    */   private final Text toastText;
/*    */   
/*    */   AdvancementFrame(String id, Formatting titleFormat) {
/* 21 */     this.id = id;
/* 22 */     this.titleFormat = titleFormat;
/* 23 */     this.toastText = (Text)Text.translatable("advancements.toast." + id);
/*    */   }
/*    */   
/*    */   public Formatting getTitleFormat() {
/* 27 */     return this.titleFormat;
/*    */   }
/*    */   
/*    */   public Text getToastText() {
/* 31 */     return this.toastText;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 36 */     return this.id;
/*    */   }
/*    */   
/*    */   public MutableText getChatAnnouncementText(AdvancementEntry advancementEntry, ServerPlayerEntity player) {
/* 40 */     return Text.translatable("chat.type.advancement." + this.id, new Object[] { player.getDisplayName(), Advancement.getNameFromIdentity(advancementEntry) });
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<AdvancementFrame>)StringIdentifiable.createCodec(AdvancementFrame::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementFrame.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
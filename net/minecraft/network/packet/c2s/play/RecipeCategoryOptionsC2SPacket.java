/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.recipe.book.RecipeBookType;
/*    */ 
/*    */ public class RecipeCategoryOptionsC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, RecipeCategoryOptionsC2SPacket> CODEC = Packet.createCodec(RecipeCategoryOptionsC2SPacket::write, RecipeCategoryOptionsC2SPacket::new);
/*    */   private final RecipeBookType category;
/*    */   private final boolean guiOpen;
/*    */   private final boolean filteringCraftable;
/*    */   
/*    */   public RecipeCategoryOptionsC2SPacket(RecipeBookType category, boolean guiOpen, boolean filteringCraftable) {
/* 20 */     this.category = category;
/* 21 */     this.guiOpen = guiOpen;
/* 22 */     this.filteringCraftable = filteringCraftable;
/*    */   }
/*    */   
/*    */   private RecipeCategoryOptionsC2SPacket(PacketByteBuf buf) {
/* 26 */     this.category = (RecipeBookType)buf.readEnumConstant(RecipeBookType.class);
/* 27 */     this.guiOpen = buf.readBoolean();
/* 28 */     this.filteringCraftable = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 32 */     buf.writeEnumConstant((Enum)this.category);
/* 33 */     buf.writeBoolean(this.guiOpen);
/* 34 */     buf.writeBoolean(this.filteringCraftable);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<RecipeCategoryOptionsC2SPacket> getPacketType() {
/* 39 */     return PlayPackets.RECIPE_BOOK_CHANGE_SETTINGS;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 43 */     serverPlayPacketListener.onRecipeCategoryOptions(this);
/*    */   }
/*    */   
/*    */   public RecipeBookType getCategory() {
/* 47 */     return this.category;
/*    */   }
/*    */   
/*    */   public boolean isGuiOpen() {
/* 51 */     return this.guiOpen;
/*    */   }
/*    */   
/*    */   public boolean isFilteringCraftable() {
/* 55 */     return this.filteringCraftable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\RecipeCategoryOptionsC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
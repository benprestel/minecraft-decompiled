/*    */ package net.minecraft.recipe.book;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum CraftingRecipeCategory
/*    */   implements StringIdentifiable
/*    */ {
/*    */   BUILDING("building", 0),
/*    */   REDSTONE("redstone", 1),
/*    */   EQUIPMENT("equipment", 2),
/*    */   MISC("misc", 3);
/*    */   public static final Codec<CraftingRecipeCategory> CODEC;
/*    */   public static final IntFunction<CraftingRecipeCategory> INDEX_TO_VALUE;
/*    */   public static final PacketCodec<ByteBuf, CraftingRecipeCategory> PACKET_CODEC;
/*    */   private final String id;
/*    */   private final int index;
/*    */   
/*    */   CraftingRecipeCategory(String id, int index) {
/* 26 */     this.id = id;
/* 27 */     this.index = index;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 32 */     return this.id;
/*    */   }
/*    */   
/*    */   private int getIndex() {
/* 36 */     return this.index;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<CraftingRecipeCategory>)StringIdentifiable.createCodec(CraftingRecipeCategory::values);
/*    */     INDEX_TO_VALUE = ValueLists.createIndexToValueFunction(CraftingRecipeCategory::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     PACKET_CODEC = PacketCodecs.indexed(INDEX_TO_VALUE, CraftingRecipeCategory::getIndex);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\CraftingRecipeCategory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
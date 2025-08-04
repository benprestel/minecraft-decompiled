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
/*    */ 
/*    */ 
/*    */ public enum CookingRecipeCategory
/*    */   implements StringIdentifiable
/*    */ {
/* 17 */   FOOD(0, "food"), BLOCKS(1, "blocks"), MISC(2, "misc"); private static final IntFunction<CookingRecipeCategory> BY_ID; public static final Codec<CookingRecipeCategory> CODEC; static { BY_ID = ValueLists.createIndexToValueFunction(category -> category.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = (Codec<CookingRecipeCategory>)StringIdentifiable.createCodec(CookingRecipeCategory::values);
/*    */ 
/*    */     
/* 20 */     PACKET_CODEC = PacketCodecs.indexed(BY_ID, category -> category.id); }
/*    */   
/*    */   public static final PacketCodec<ByteBuf, CookingRecipeCategory> PACKET_CODEC; private final int id; private final String name;
/*    */   
/*    */   CookingRecipeCategory(int id, String name) {
/* 25 */     this.id = id;
/* 26 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 31 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\CookingRecipeCategory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
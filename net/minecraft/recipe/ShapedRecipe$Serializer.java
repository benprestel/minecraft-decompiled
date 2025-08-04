/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.recipe.book.CraftingRecipeCategory;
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
/*     */ public class Serializer
/*     */   implements RecipeSerializer<ShapedRecipe>
/*     */ {
/*     */   public static final MapCodec<ShapedRecipe> CODEC;
/* 112 */   public static final PacketCodec<RegistryByteBuf, ShapedRecipe> PACKET_CODEC = PacketCodec.ofStatic(Serializer::write, Serializer::read); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(()), (App)CraftingRecipeCategory.CODEC.fieldOf("category").orElse(CraftingRecipeCategory.MISC).forGetter(()), (App)RawShapedRecipe.CODEC.forGetter(()), (App)ItemStack.VALIDATED_CODEC.fieldOf("result").forGetter(()), (App)Codec.BOOL.optionalFieldOf("show_notification", Boolean.valueOf(true)).forGetter(())).apply((Applicative)instance, ShapedRecipe::new)); }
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
/*     */   public MapCodec<ShapedRecipe> codec() {
/* 127 */     return CODEC;
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketCodec<RegistryByteBuf, ShapedRecipe> packetCodec() {
/* 132 */     return PACKET_CODEC;
/*     */   }
/*     */   
/*     */   private static ShapedRecipe read(RegistryByteBuf buf) {
/* 136 */     String string = buf.readString();
/* 137 */     CraftingRecipeCategory craftingRecipeCategory = (CraftingRecipeCategory)buf.readEnumConstant(CraftingRecipeCategory.class);
/* 138 */     RawShapedRecipe rawShapedRecipe = (RawShapedRecipe)RawShapedRecipe.PACKET_CODEC.decode(buf);
/* 139 */     ItemStack itemStack = (ItemStack)ItemStack.PACKET_CODEC.decode(buf);
/* 140 */     boolean bl = buf.readBoolean();
/* 141 */     return new ShapedRecipe(string, craftingRecipeCategory, rawShapedRecipe, itemStack, bl);
/*     */   }
/*     */   
/*     */   private static void write(RegistryByteBuf buf, ShapedRecipe recipe) {
/* 145 */     buf.writeString(recipe.group);
/* 146 */     buf.writeEnumConstant((Enum)recipe.category);
/* 147 */     RawShapedRecipe.PACKET_CODEC.encode(buf, recipe.raw);
/* 148 */     ItemStack.PACKET_CODEC.encode(buf, recipe.result);
/* 149 */     buf.writeBoolean(recipe.showNotification);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ShapedRecipe$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
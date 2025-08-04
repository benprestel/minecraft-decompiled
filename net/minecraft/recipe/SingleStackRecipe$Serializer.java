/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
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
/*     */ public class Serializer<T extends SingleStackRecipe>
/*     */   implements RecipeSerializer<T>
/*     */ {
/*     */   private final MapCodec<T> codec;
/*     */   private final PacketCodec<RegistryByteBuf, T> packetCodec;
/*     */   
/*     */   protected Serializer(SingleStackRecipe.RecipeFactory<T> recipeFactory) {
/*  79 */     this.codec = RecordCodecBuilder.mapCodec(instance -> {
/*     */           Objects.requireNonNull(recipeFactory);
/*     */ 
/*     */           
/*     */           return instance.group((App)Codec.STRING.optionalFieldOf("group", "").forGetter(SingleStackRecipe::getGroup), (App)Ingredient.CODEC.fieldOf("ingredient").forGetter(SingleStackRecipe::ingredient), (App)ItemStack.VALIDATED_CODEC.fieldOf("result").forGetter(SingleStackRecipe::result)).apply((Applicative)instance, recipeFactory::create);
/*     */         });
/*     */     
/*  86 */     Objects.requireNonNull(recipeFactory); this.packetCodec = PacketCodec.tuple(PacketCodecs.STRING, SingleStackRecipe::getGroup, Ingredient.PACKET_CODEC, SingleStackRecipe::ingredient, ItemStack.PACKET_CODEC, SingleStackRecipe::result, recipeFactory::create);
/*     */   }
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
/*     */   public MapCodec<T> codec() {
/*  99 */     return this.codec;
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketCodec<RegistryByteBuf, T> packetCodec() {
/* 104 */     return this.packetCodec;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SingleStackRecipe$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
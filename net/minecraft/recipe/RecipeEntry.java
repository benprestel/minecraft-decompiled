/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ 
/*    */ public final class RecipeEntry<T extends Recipe<?>> extends Record {
/*    */   private final RegistryKey<Recipe<?>> id;
/*    */   private final T value;
/*    */   
/*    */   public boolean equals(Object o) {
/* 14 */     if (this == o) return true;  if (o instanceof RecipeEntry) { RecipeEntry<?> recipeEntry = (RecipeEntry)o; if (this.id == recipeEntry.id); }  return false; } public static final PacketCodec<RegistryByteBuf, RecipeEntry<?>> PACKET_CODEC = PacketCodec.tuple(RegistryKey.createPacketCodec(RegistryKeys.RECIPE), RecipeEntry::id, Recipe.PACKET_CODEC, RecipeEntry::value, RecipeEntry::new); public RecipeEntry(RegistryKey<Recipe<?>> registryKey, T recipe) {
/*    */     this.id = registryKey;
/*    */     this.value = recipe;
/*    */   } public int hashCode() {
/* 18 */     return this.id.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 22 */     return this.id.toString();
/*    */   }
/*    */   
/*    */   public RegistryKey<Recipe<?>> id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public T value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
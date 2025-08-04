/*     */ package net.minecraft.recipe.book;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.BiFunction;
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
/*     */ public final class CategoryOption
/*     */   extends Record
/*     */ {
/*     */   final boolean guiOpen;
/*     */   final boolean filteringCraftable;
/*     */   public static final CategoryOption DEFAULT = new CategoryOption(false, false);
/*     */   public static final MapCodec<CategoryOption> CRAFTING = createCodec("isGuiOpen", "isFilteringCraftable");
/*     */   public static final MapCodec<CategoryOption> FURNACE = createCodec("isFurnaceGuiOpen", "isFurnaceFilteringCraftable");
/*     */   public static final MapCodec<CategoryOption> BLAST_FURNACE = createCodec("isBlastingFurnaceGuiOpen", "isBlastingFurnaceFilteringCraftable");
/*     */   public static final MapCodec<CategoryOption> SMOKER = createCodec("isSmokerGuiOpen", "isSmokerFilteringCraftable");
/*     */   public static final PacketCodec<ByteBuf, CategoryOption> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.BOOLEAN, CategoryOption::guiOpen, PacketCodecs.BOOLEAN, CategoryOption::filteringCraftable, CategoryOption::new);
/*     */   
/*     */   public CategoryOption(boolean guiOpen, boolean filteringCraftable) {
/*     */     this.guiOpen = guiOpen;
/*     */     this.filteringCraftable = filteringCraftable;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 128 */     return "[open=" + this.guiOpen + ", filtering=" + this.filteringCraftable + "]";
/*     */   }
/*     */   
/*     */   public CategoryOption withGuiOpen(boolean guiOpen) {
/* 132 */     return new CategoryOption(guiOpen, this.filteringCraftable);
/*     */   }
/*     */   
/*     */   public CategoryOption withFilteringCraftable(boolean filteringCraftable) {
/* 136 */     return new CategoryOption(this.guiOpen, filteringCraftable);
/*     */   }
/*     */ 
/*     */   
/*     */   private static MapCodec<CategoryOption> createCodec(String guiOpenField, String filteringCraftableField) {
/* 141 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf(string, Boolean.valueOf(false)).forGetter(CategoryOption::guiOpen), (App)Codec.BOOL.optionalFieldOf(string2, Boolean.valueOf(false)).forGetter(CategoryOption::filteringCraftable)).apply((Applicative)instance, CategoryOption::new));
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public boolean guiOpen() {
/*     */     return this.guiOpen;
/*     */   }
/*     */   
/*     */   public boolean filteringCraftable() {
/*     */     return this.filteringCraftable;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\RecipeBookOptions$CategoryOption.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
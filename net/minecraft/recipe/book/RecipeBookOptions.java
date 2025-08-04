/*     */ package net.minecraft.recipe.book;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ 
/*     */ public final class RecipeBookOptions {
/*     */   public static final PacketCodec<PacketByteBuf, RecipeBookOptions> PACKET_CODEC;
/*     */   public static final MapCodec<RecipeBookOptions> CODEC;
/*     */   private CategoryOption crafting;
/*     */   private CategoryOption furnace;
/*     */   private CategoryOption blastFurnace;
/*     */   private CategoryOption smoker;
/*     */   
/*     */   static {
/*  26 */     PACKET_CODEC = PacketCodec.tuple(CategoryOption.PACKET_CODEC, options -> options.crafting, CategoryOption.PACKET_CODEC, options -> options.furnace, CategoryOption.PACKET_CODEC, options -> options.blastFurnace, CategoryOption.PACKET_CODEC, options -> options.smoker, RecipeBookOptions::new); CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)CategoryOption.CRAFTING.forGetter(()), (App)CategoryOption.FURNACE.forGetter(()), (App)CategoryOption.BLAST_FURNACE.forGetter(()), (App)CategoryOption.SMOKER.forGetter(())).apply((Applicative)instance, RecipeBookOptions::new));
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
/*     */ 
/*     */   
/*     */   public RecipeBookOptions() {
/*  41 */     this(CategoryOption.DEFAULT, CategoryOption.DEFAULT, CategoryOption.DEFAULT, CategoryOption.DEFAULT);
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
/*     */   private RecipeBookOptions(CategoryOption crafting, CategoryOption furnace, CategoryOption blastFurnace, CategoryOption smoker) {
/*  54 */     this.crafting = crafting;
/*  55 */     this.furnace = furnace;
/*  56 */     this.blastFurnace = blastFurnace;
/*  57 */     this.smoker = smoker;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public CategoryOption getOption(RecipeBookType type) {
/*  62 */     switch (null.field_60340[type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: break; }  return 
/*     */ 
/*     */ 
/*     */       
/*  66 */       this.smoker;
/*     */   }
/*     */ 
/*     */   
/*     */   private void apply(RecipeBookType type, UnaryOperator<CategoryOption> modifier) {
/*  71 */     switch (null.field_60340[type.ordinal()]) {
/*     */       case 1:
/*  73 */         this.crafting = modifier.apply(this.crafting);
/*     */         break;
/*     */       case 2:
/*  76 */         this.furnace = modifier.apply(this.furnace);
/*     */         break;
/*     */       case 3:
/*  79 */         this.blastFurnace = modifier.apply(this.blastFurnace);
/*     */         break;
/*     */       case 4:
/*  82 */         this.smoker = modifier.apply(this.smoker);
/*     */         break;
/*     */     } 
/*     */   }
/*     */   public boolean isGuiOpen(RecipeBookType category) {
/*  87 */     return (getOption(category)).guiOpen;
/*     */   }
/*     */   
/*     */   public void setGuiOpen(RecipeBookType category, boolean open) {
/*  91 */     apply(category, option -> option.withGuiOpen(bl));
/*     */   }
/*     */   
/*     */   public boolean isFilteringCraftable(RecipeBookType category) {
/*  95 */     return (getOption(category)).filteringCraftable;
/*     */   }
/*     */   
/*     */   public void setFilteringCraftable(RecipeBookType category, boolean filtering) {
/*  99 */     apply(category, option -> option.withFilteringCraftable(bl));
/*     */   }
/*     */   
/*     */   public RecipeBookOptions copy() {
/* 103 */     return new RecipeBookOptions(this.crafting, this.furnace, this.blastFurnace, this.smoker);
/*     */   }
/*     */   
/*     */   public void copyFrom(RecipeBookOptions other) {
/* 107 */     this.crafting = other.crafting;
/* 108 */     this.furnace = other.furnace;
/* 109 */     this.blastFurnace = other.blastFurnace;
/* 110 */     this.smoker = other.smoker;
/*     */   }
/*     */   
/*     */   public static final class CategoryOption extends Record { final boolean guiOpen;
/*     */     final boolean filteringCraftable;
/*     */     public static final CategoryOption DEFAULT = new CategoryOption(false, false);
/*     */     public static final MapCodec<CategoryOption> CRAFTING = createCodec("isGuiOpen", "isFilteringCraftable");
/*     */     public static final MapCodec<CategoryOption> FURNACE = createCodec("isFurnaceGuiOpen", "isFurnaceFilteringCraftable");
/*     */     public static final MapCodec<CategoryOption> BLAST_FURNACE = createCodec("isBlastingFurnaceGuiOpen", "isBlastingFurnaceFilteringCraftable");
/*     */     public static final MapCodec<CategoryOption> SMOKER = createCodec("isSmokerGuiOpen", "isSmokerFilteringCraftable");
/*     */     public static final PacketCodec<ByteBuf, CategoryOption> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.BOOLEAN, CategoryOption::guiOpen, PacketCodecs.BOOLEAN, CategoryOption::filteringCraftable, CategoryOption::new);
/*     */     
/*     */     public CategoryOption(boolean guiOpen, boolean filteringCraftable) {
/*     */       this.guiOpen = guiOpen;
/*     */       this.filteringCraftable = filteringCraftable;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 128 */       return "[open=" + this.guiOpen + ", filtering=" + this.filteringCraftable + "]";
/*     */     }
/*     */     
/*     */     public CategoryOption withGuiOpen(boolean guiOpen) {
/* 132 */       return new CategoryOption(guiOpen, this.filteringCraftable);
/*     */     }
/*     */     
/*     */     public CategoryOption withFilteringCraftable(boolean filteringCraftable) {
/* 136 */       return new CategoryOption(this.guiOpen, filteringCraftable);
/*     */     }
/*     */ 
/*     */     
/*     */     private static MapCodec<CategoryOption> createCodec(String guiOpenField, String filteringCraftableField) {
/* 141 */       return RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf(string, Boolean.valueOf(false)).forGetter(CategoryOption::guiOpen), (App)Codec.BOOL.optionalFieldOf(string2, Boolean.valueOf(false)).forGetter(CategoryOption::filteringCraftable)).apply((Applicative)instance, CategoryOption::new));
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/book/RecipeBookOptions$CategoryOption;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public boolean guiOpen() {
/*     */       return this.guiOpen;
/*     */     }
/*     */     
/*     */     public boolean filteringCraftable() {
/*     */       return this.filteringCraftable;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\RecipeBookOptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
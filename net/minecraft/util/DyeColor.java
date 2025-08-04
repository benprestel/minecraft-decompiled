/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.MapColor;
/*     */ import net.minecraft.item.DyeItem;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Contract;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum DyeColor
/*     */   implements StringIdentifiable
/*     */ {
/*     */   private static final IntFunction<DyeColor> INDEX_MAPPER;
/*     */   private static final Int2ObjectOpenHashMap<DyeColor> BY_FIREWORK_COLOR;
/*     */   public static final StringIdentifiable.EnumCodec<DyeColor> CODEC;
/*     */   public static final PacketCodec<ByteBuf, DyeColor> PACKET_CODEC;
/*     */   @Deprecated
/*     */   public static final Codec<DyeColor> INDEX_CODEC;
/*  50 */   WHITE(0, "white", 16383998, MapColor.WHITE, 15790320, 16777215), ORANGE(1, "orange", 16351261, MapColor.ORANGE, 15435844, 16738335), MAGENTA(2, "magenta", 13061821, MapColor.MAGENTA, 12801229, 16711935), LIGHT_BLUE(3, "light_blue", 3847130, MapColor.LIGHT_BLUE, 6719955, 10141901), YELLOW(4, "yellow", 16701501, MapColor.YELLOW, 14602026, 16776960), LIME(5, "lime", 8439583, MapColor.LIME, 4312372, 12582656), PINK(6, "pink", 15961002, MapColor.PINK, 14188952, 16738740), GRAY(7, "gray", 4673362, MapColor.GRAY, 4408131, 8421504), LIGHT_GRAY(8, "light_gray", 10329495, MapColor.LIGHT_GRAY, 11250603, 13882323), CYAN(9, "cyan", 1481884, MapColor.CYAN, 2651799, 65535), PURPLE(10, "purple", 8991416, MapColor.PURPLE, 8073150, 10494192), BLUE(11, "blue", 3949738, MapColor.BLUE, 2437522, 255), BROWN(12, "brown", 8606770, MapColor.BROWN, 5320730, 9127187), GREEN(13, "green", 6192150, MapColor.GREEN, 3887386, 65280), RED(14, "red", 11546150, MapColor.RED, 11743532, 16711680), BLACK(15, "black", 1908001, MapColor.BLACK, 1973019, 0); static { INDEX_MAPPER = ValueLists.createIndexToValueFunction(DyeColor::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); BY_FIREWORK_COLOR = new Int2ObjectOpenHashMap((Map)Arrays.<DyeColor>stream(values()).collect(Collectors.toMap(color -> Integer.valueOf(color.fireworkColor), color -> color))); CODEC = StringIdentifiable.createCodec(DyeColor::values); PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, DyeColor::getIndex);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     INDEX_CODEC = Codec.BYTE.xmap(DyeColor::byIndex, color -> Byte.valueOf((byte)color.index)); }
/*     */   
/*     */   private final int index; private final String id;
/*     */   private final MapColor mapColor;
/*     */   private final int entityColor;
/*     */   private final int fireworkColor;
/*     */   private final int signColor;
/*     */   
/*     */   DyeColor(int index, String id, int entityColor, MapColor mapColor, int fireworkColor, int signColor) {
/*  64 */     this.index = index;
/*  65 */     this.id = id;
/*  66 */     this.mapColor = mapColor;
/*  67 */     this.signColor = ColorHelper.fullAlpha(signColor);
/*  68 */     this.entityColor = ColorHelper.fullAlpha(entityColor);
/*  69 */     this.fireworkColor = fireworkColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIndex() {
/*  76 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  83 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getEntityColor() {
/*  93 */     return this.entityColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapColor getMapColor() {
/* 100 */     return this.mapColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFireworkColor() {
/* 109 */     return this.fireworkColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSignColor() {
/* 118 */     return this.signColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DyeColor byIndex(int index) {
/* 127 */     return INDEX_MAPPER.apply(index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,!null->!null;_,null->_")
/*     */   public static DyeColor byId(String id, @Nullable DyeColor fallback) {
/* 139 */     DyeColor dyeColor = CODEC.byId(id);
/* 140 */     return (dyeColor != null) ? dyeColor : fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static DyeColor byFireworkColor(int color) {
/* 149 */     return (DyeColor)BY_FIREWORK_COLOR.get(color);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 153 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 158 */     return this.id;
/*     */   }
/*     */   
/*     */   public static DyeColor mixColors(ServerWorld world, DyeColor first, DyeColor second) {
/* 162 */     CraftingRecipeInput craftingRecipeInput = createColorMixingRecipeInput(first, second);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 167 */     Objects.requireNonNull(DyeItem.class);
/* 168 */     Objects.requireNonNull(DyeItem.class); return world.getRecipeManager().getFirstMatch(RecipeType.CRAFTING, (RecipeInput)craftingRecipeInput, (World)world).map(recipe -> ((CraftingRecipe)recipe.value()).craft((RecipeInput)craftingRecipeInput, (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager())).map(ItemStack::getItem).filter(DyeItem.class::isInstance).map(DyeItem.class::cast)
/* 169 */       .map(DyeItem::getColor)
/* 170 */       .orElseGet(() -> serverWorld.random.nextBoolean() ? dyeColor : dyeColor2);
/*     */   }
/*     */   
/*     */   private static CraftingRecipeInput createColorMixingRecipeInput(DyeColor first, DyeColor second) {
/* 174 */     return CraftingRecipeInput.create(2, 1, List.of(new ItemStack((ItemConvertible)DyeItem.byColor(first)), new ItemStack((ItemConvertible)DyeItem.byColor(second))));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\DyeColor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
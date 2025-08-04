/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum Pattern
/*     */   implements StringIdentifiable, TooltipAppender
/*     */ {
/*     */   KOB("kob", TropicalFishEntity.Size.SMALL, 0),
/*     */   SUNSTREAK("sunstreak", TropicalFishEntity.Size.SMALL, 1),
/*     */   SNOOPER("snooper", TropicalFishEntity.Size.SMALL, 2),
/*     */   DASHER("dasher", TropicalFishEntity.Size.SMALL, 3),
/*     */   BRINELY("brinely", TropicalFishEntity.Size.SMALL, 4),
/*     */   SPOTTY("spotty", TropicalFishEntity.Size.SMALL, 5),
/*     */   FLOPPER("flopper", TropicalFishEntity.Size.LARGE, 0),
/*     */   STRIPEY("stripey", TropicalFishEntity.Size.LARGE, 1),
/*     */   GLITTER("glitter", TropicalFishEntity.Size.LARGE, 2),
/*     */   BLOCKFISH("blockfish", TropicalFishEntity.Size.LARGE, 3),
/*     */   BETTY("betty", TropicalFishEntity.Size.LARGE, 4),
/*     */   CLAYFISH("clayfish", TropicalFishEntity.Size.LARGE, 5);
/*     */   public static final Codec<Pattern> CODEC;
/*     */   private static final IntFunction<Pattern> INDEX_MAPPER;
/*     */   public static final PacketCodec<ByteBuf, Pattern> PACKET_CODEC;
/*     */   private final String id;
/*     */   private final Text text;
/*     */   private final TropicalFishEntity.Size size;
/*     */   private final int index;
/*     */   
/*     */   Pattern(String id, TropicalFishEntity.Size size, int index) {
/* 291 */     this.id = id;
/* 292 */     this.size = size;
/* 293 */     this.index = size.index | index << 8;
/* 294 */     this.text = (Text)Text.translatable("entity.minecraft.tropical_fish.type." + this.id);
/*     */   }
/*     */   
/*     */   public static Pattern byIndex(int index) {
/* 298 */     return INDEX_MAPPER.apply(index);
/*     */   }
/*     */   
/*     */   public TropicalFishEntity.Size getSize() {
/* 302 */     return this.size;
/*     */   }
/*     */   
/*     */   public int getIndex() {
/* 306 */     return this.index;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 311 */     return this.id;
/*     */   }
/*     */   
/*     */   public Text getText() {
/* 315 */     return this.text;
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 320 */     DyeColor dyeColor = (DyeColor)components.getOrDefault(DataComponentTypes.TROPICAL_FISH_BASE_COLOR, TropicalFishEntity.DEFAULT_VARIANT.baseColor());
/* 321 */     DyeColor dyeColor2 = (DyeColor)components.getOrDefault(DataComponentTypes.TROPICAL_FISH_PATTERN_COLOR, TropicalFishEntity.DEFAULT_VARIANT.patternColor());
/* 322 */     Formatting[] formattings = { Formatting.ITALIC, Formatting.GRAY };
/* 323 */     int i = TropicalFishEntity.COMMON_VARIANTS.indexOf(new TropicalFishEntity.Variant(this, dyeColor, dyeColor2));
/* 324 */     if (i != -1) {
/* 325 */       textConsumer.accept(Text.translatable(TropicalFishEntity.getToolTipForVariant(i)).formatted(formattings)); return;
/*     */     } 
/* 327 */     textConsumer.accept(this.text.copyContentOnly().formatted(formattings));
/* 328 */     MutableText mutableText = Text.translatable("color.minecraft." + dyeColor.getId());
/* 329 */     if (dyeColor != dyeColor2) {
/* 330 */       mutableText.append(", ").append((Text)Text.translatable("color.minecraft." + dyeColor2.getId()));
/*     */     }
/*     */     
/* 333 */     mutableText.formatted(formattings);
/* 334 */     textConsumer.accept(mutableText);
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Pattern>)StringIdentifiable.createCodec(Pattern::values);
/*     */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(Pattern::getIndex, (Object[])values(), KOB);
/*     */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Pattern::getIndex);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TropicalFishEntity$Pattern.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
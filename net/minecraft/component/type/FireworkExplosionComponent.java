/*     */ package net.minecraft.component.type;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.component.ComponentsAccess;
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
/*     */ public final class FireworkExplosionComponent extends Record implements TooltipAppender {
/*     */   private final Type shape;
/*     */   private final IntList colors;
/*     */   private final IntList fadeColors;
/*     */   private final boolean hasTrail;
/*     */   private final boolean hasTwinkle;
/*  32 */   public static final FireworkExplosionComponent DEFAULT = new FireworkExplosionComponent(Type.SMALL_BALL, IntList.of(), IntList.of(), false, false); public static final Codec<IntList> COLORS_CODEC = Codec.INT.listOf().xmap(IntArrayList::new, java.util.ArrayList::new); public static final Codec<FireworkExplosionComponent> CODEC; private static final PacketCodec<ByteBuf, IntList> COLORS_PACKET_CODEC = PacketCodecs.INTEGER.collect(PacketCodecs.toList()).xmap(IntArrayList::new, java.util.ArrayList::new); public static final PacketCodec<ByteBuf, FireworkExplosionComponent> PACKET_CODEC = PacketCodec.tuple(Type.PACKET_CODEC, FireworkExplosionComponent::shape, COLORS_PACKET_CODEC, FireworkExplosionComponent::colors, COLORS_PACKET_CODEC, FireworkExplosionComponent::fadeColors, PacketCodecs.BOOLEAN, FireworkExplosionComponent::hasTrail, PacketCodecs.BOOLEAN, FireworkExplosionComponent::hasTwinkle, FireworkExplosionComponent::new); private static final Text CUSTOM_COLOR_TEXT = (Text)Text.translatable("item.minecraft.firework_star.custom_color"); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Type.CODEC.fieldOf("shape").forGetter(FireworkExplosionComponent::shape), (App)COLORS_CODEC.optionalFieldOf("colors", IntList.of()).forGetter(FireworkExplosionComponent::colors), (App)COLORS_CODEC.optionalFieldOf("fade_colors", IntList.of()).forGetter(FireworkExplosionComponent::fadeColors), (App)Codec.BOOL.optionalFieldOf("has_trail", Boolean.valueOf(false)).forGetter(FireworkExplosionComponent::hasTrail), (App)Codec.BOOL.optionalFieldOf("has_twinkle", Boolean.valueOf(false)).forGetter(FireworkExplosionComponent::hasTwinkle)).apply((Applicative)instance, FireworkExplosionComponent::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/*  61 */     textConsumer.accept(this.shape.getName().formatted(Formatting.GRAY));
/*  62 */     appendOptionalTooltip(textConsumer);
/*     */   }
/*     */   
/*     */   public void appendOptionalTooltip(Consumer<Text> textConsumer) {
/*  66 */     if (!this.colors.isEmpty()) {
/*  67 */       textConsumer.accept(appendColorsTooltipText(Text.empty().formatted(Formatting.GRAY), this.colors));
/*     */     }
/*     */     
/*  70 */     if (!this.fadeColors.isEmpty()) {
/*  71 */       textConsumer.accept(appendColorsTooltipText(Text.translatable("item.minecraft.firework_star.fade_to").append(ScreenTexts.SPACE).formatted(Formatting.GRAY), this.fadeColors));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  76 */     if (this.hasTrail) {
/*  77 */       textConsumer.accept(Text.translatable("item.minecraft.firework_star.trail").formatted(Formatting.GRAY));
/*     */     }
/*     */     
/*  80 */     if (this.hasTwinkle) {
/*  81 */       textConsumer.accept(Text.translatable("item.minecraft.firework_star.flicker").formatted(Formatting.GRAY));
/*     */     }
/*     */   }
/*     */   
/*     */   private static Text appendColorsTooltipText(MutableText text, IntList colors) {
/*  86 */     for (int i = 0; i < colors.size(); i++) {
/*  87 */       if (i > 0) {
/*  88 */         text.append(", ");
/*     */       }
/*     */       
/*  91 */       text.append(getColorText(colors.getInt(i)));
/*     */     } 
/*     */     
/*  94 */     return (Text)text;
/*     */   }
/*     */   
/*     */   private static Text getColorText(int color) {
/*  98 */     DyeColor dyeColor = DyeColor.byFireworkColor(color);
/*  99 */     return (Text)((dyeColor == null) ? CUSTOM_COLOR_TEXT : Text.translatable("item.minecraft.firework_star." + dyeColor.getId()));
/*     */   }
/*     */   
/*     */   public FireworkExplosionComponent withFadeColors(IntList fadeColors) {
/* 103 */     return new FireworkExplosionComponent(this.shape, this.colors, (IntList)new IntArrayList(fadeColors), this.hasTrail, this.hasTwinkle);
/*     */   }
/*     */   public FireworkExplosionComponent(Type type, IntList intList, IntList intList2, boolean bl, boolean bl2) { this.shape = type;
/*     */     this.colors = intList;
/*     */     this.fadeColors = intList2;
/*     */     this.hasTrail = bl;
/*     */     this.hasTwinkle = bl2; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/FireworkExplosionComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/FireworkExplosionComponent; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/FireworkExplosionComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/FireworkExplosionComponent; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/FireworkExplosionComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/FireworkExplosionComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public Type shape() { return this.shape; } public IntList colors() { return this.colors; } public IntList fadeColors() { return this.fadeColors; } public boolean hasTrail() { return this.hasTrail; } public boolean hasTwinkle() {
/*     */     return this.hasTwinkle;
/*     */   } public enum Type implements StringIdentifiable
/*     */   {
/*     */     SMALL_BALL(0, "small_ball"),
/*     */     LARGE_BALL(1, "large_ball"),
/*     */     STAR(2, "star"),
/*     */     CREEPER(3, "creeper"),
/*     */     BURST(4, "burst"); private static final IntFunction<Type> BY_ID = ValueLists.createIndexToValueFunction(Type::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); public static final PacketCodec<ByteBuf, Type> PACKET_CODEC = PacketCodecs.indexed(BY_ID, Type::getId); Type(int id, String name) {
/* 122 */       this.id = id;
/* 123 */       this.name = name;
/*     */     }
/*     */     public static final Codec<Type> CODEC = StringIdentifiable.createBasicCodec(Type::values); private final int id; private final String name;
/*     */     public MutableText getName() {
/* 127 */       return Text.translatable("item.minecraft.firework_star.shape." + this.name);
/*     */     }
/*     */     
/*     */     public int getId() {
/* 131 */       return this.id;
/*     */     }
/*     */     
/*     */     public static Type byId(int id) {
/* 135 */       return BY_ID.apply(id);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 140 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\FireworkExplosionComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
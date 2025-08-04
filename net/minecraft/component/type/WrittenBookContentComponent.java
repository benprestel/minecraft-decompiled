/*     */ package net.minecraft.component.type;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.RawFilteredPair;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class WrittenBookContentComponent extends Record implements BookContent<Text, WrittenBookContentComponent>, TooltipAppender {
/*     */   private final RawFilteredPair<String> title;
/*     */   private final String author;
/*     */   private final int generation;
/*     */   private final List<RawFilteredPair<Text>> pages;
/*     */   private final boolean resolved;
/*     */   public static final int MAX_SERIALIZED_PAGE_LENGTH = 32767;
/*     */   public static final int field_49377 = 16;
/*     */   public static final int MAX_TITLE_LENGTH = 32;
/*  48 */   public static final WrittenBookContentComponent DEFAULT = new WrittenBookContentComponent(RawFilteredPair.of(""), "", 0, List.of(), true); public static final int MAX_GENERATION = 3; public static final int UNCOPIABLE_GENERATION = 2; public static final Codec<Text> PAGE_CODEC = TextCodecs.withJsonLengthLimit(32767); public static final Codec<List<RawFilteredPair<Text>>> PAGES_CODEC = createPagesCodec(PAGE_CODEC); public static final Codec<WrittenBookContentComponent> CODEC; public static final PacketCodec<RegistryByteBuf, WrittenBookContentComponent> PACKET_CODEC = PacketCodec.tuple(RawFilteredPair.createPacketCodec(PacketCodecs.string(32)), WrittenBookContentComponent::title, PacketCodecs.STRING, WrittenBookContentComponent::author, PacketCodecs.VAR_INT, WrittenBookContentComponent::generation, RawFilteredPair.createPacketCodec(TextCodecs.REGISTRY_PACKET_CODEC).collect(PacketCodecs.toList()), WrittenBookContentComponent::pages, PacketCodecs.BOOLEAN, WrittenBookContentComponent::resolved, WrittenBookContentComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RawFilteredPair.createCodec(Codec.string(0, 32)).fieldOf("title").forGetter(WrittenBookContentComponent::title), (App)Codec.STRING.fieldOf("author").forGetter(WrittenBookContentComponent::author), (App)Codecs.rangedInt(0, 3).optionalFieldOf("generation", Integer.valueOf(0)).forGetter(WrittenBookContentComponent::generation), (App)PAGES_CODEC.optionalFieldOf("pages", List.of()).forGetter(WrittenBookContentComponent::pages), (App)Codec.BOOL.optionalFieldOf("resolved", Boolean.valueOf(false)).forGetter(WrittenBookContentComponent::resolved)).apply((Applicative)instance, WrittenBookContentComponent::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WrittenBookContentComponent(RawFilteredPair<String> rawFilteredPair, String string, int i, List<RawFilteredPair<Text>> list, boolean bl)
/*     */   {
/*  72 */     if (i < 0 || i > 3)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  79 */       throw new IllegalArgumentException("Generation was " + i + ", but must be between 0 and 3"); } 
/*     */     this.title = rawFilteredPair;
/*     */     this.author = string;
/*     */     this.generation = i;
/*     */     this.pages = list;
/*  84 */     this.resolved = bl; } private static Codec<RawFilteredPair<Text>> createPageCodec(Codec<Text> textCodec) { return RawFilteredPair.createCodec(textCodec); }
/*     */ 
/*     */   
/*     */   public static Codec<List<RawFilteredPair<Text>>> createPagesCodec(Codec<Text> textCodec) {
/*  88 */     return createPageCodec(textCodec).listOf();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WrittenBookContentComponent copy() {
/*  93 */     return (this.generation >= 2) ? null : new WrittenBookContentComponent(this.title, this.author, this.generation + 1, this.pages, this.resolved);
/*     */   }
/*     */   
/*     */   public static boolean resolveInStack(ItemStack stack, ServerCommandSource commandSource, @Nullable PlayerEntity player) {
/*  97 */     WrittenBookContentComponent writtenBookContentComponent = (WrittenBookContentComponent)stack.get(DataComponentTypes.WRITTEN_BOOK_CONTENT);
/*  98 */     if (writtenBookContentComponent != null && !writtenBookContentComponent.resolved()) {
/*  99 */       WrittenBookContentComponent writtenBookContentComponent2 = writtenBookContentComponent.resolve(commandSource, player);
/* 100 */       if (writtenBookContentComponent2 != null) {
/* 101 */         stack.set(DataComponentTypes.WRITTEN_BOOK_CONTENT, writtenBookContentComponent2);
/* 102 */         return true;
/*     */       } 
/*     */       
/* 105 */       stack.set(DataComponentTypes.WRITTEN_BOOK_CONTENT, writtenBookContentComponent.asResolved());
/*     */     } 
/*     */     
/* 108 */     return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WrittenBookContentComponent resolve(ServerCommandSource source, @Nullable PlayerEntity player) {
/* 113 */     if (this.resolved) {
/* 114 */       return null;
/*     */     }
/* 116 */     ImmutableList.Builder<RawFilteredPair<Text>> builder = ImmutableList.builderWithExpectedSize(this.pages.size());
/*     */     
/* 118 */     for (RawFilteredPair<Text> rawFilteredPair : this.pages) {
/* 119 */       Optional<RawFilteredPair<Text>> optional = resolve(source, player, rawFilteredPair);
/* 120 */       if (optional.isEmpty()) {
/* 121 */         return null;
/*     */       }
/*     */       
/* 124 */       builder.add(optional.get());
/*     */     } 
/*     */     
/* 127 */     return new WrittenBookContentComponent(this.title, this.author, this.generation, (List<RawFilteredPair<Text>>)builder.build(), true);
/*     */   }
/*     */ 
/*     */   
/*     */   public WrittenBookContentComponent asResolved() {
/* 132 */     return new WrittenBookContentComponent(this.title, this.author, this.generation, this.pages, true);
/*     */   }
/*     */   
/*     */   private static Optional<RawFilteredPair<Text>> resolve(ServerCommandSource source, @Nullable PlayerEntity player, RawFilteredPair<Text> page) {
/* 136 */     return page.resolve(text -> {
/*     */           try {
/*     */             MutableText mutableText = Texts.parse(serverCommandSource, text, (Entity)playerEntity, 0);
/*     */             return exceedsSerializedLengthLimit((Text)mutableText, (RegistryWrapper.WrapperLookup)serverCommandSource.getRegistryManager()) ? Optional.empty() : Optional.of(mutableText);
/* 140 */           } catch (Exception exception) {
/*     */             return Optional.of(text);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   private static boolean exceedsSerializedLengthLimit(Text text, RegistryWrapper.WrapperLookup registries) {
/* 147 */     DataResult<JsonElement> dataResult = TextCodecs.CODEC.encodeStart((DynamicOps)registries.getOps((DynamicOps)JsonOps.INSTANCE), text);
/* 148 */     return (dataResult.isSuccess() && JsonHelper.isTooLarge((JsonElement)dataResult.getOrThrow(), 32767));
/*     */   }
/*     */   
/*     */   public List<Text> getPages(boolean shouldFilter) {
/* 152 */     return Lists.transform(this.pages, page -> (Text)page.get(bl));
/*     */   }
/*     */   
/*     */   public WrittenBookContentComponent withPages(List<RawFilteredPair<Text>> list) {
/* 156 */     return new WrittenBookContentComponent(this.title, this.author, this.generation, list, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 161 */     if (!StringHelper.isBlank(this.author)) {
/* 162 */       textConsumer.accept(Text.translatable("book.byAuthor", new Object[] { this.author }).formatted(Formatting.GRAY));
/*     */     }
/*     */     
/* 165 */     textConsumer.accept(Text.translatable("book.generation." + this.generation).formatted(Formatting.GRAY));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/WrittenBookContentComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/WrittenBookContentComponent;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/WrittenBookContentComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/WrittenBookContentComponent;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/WrittenBookContentComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/WrittenBookContentComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RawFilteredPair<String> title() {
/*     */     return this.title;
/*     */   }
/*     */   
/*     */   public String author() {
/*     */     return this.author;
/*     */   }
/*     */   
/*     */   public int generation() {
/*     */     return this.generation;
/*     */   }
/*     */   
/*     */   public List<RawFilteredPair<Text>> pages() {
/*     */     return this.pages;
/*     */   }
/*     */   
/*     */   public boolean resolved() {
/*     */     return this.resolved;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\WrittenBookContentComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
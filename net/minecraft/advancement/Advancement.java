/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public final class Advancement extends Record {
/*     */   private final Optional<Identifier> parent;
/*     */   private final Optional<AdvancementDisplay> display;
/*     */   private final AdvancementRewards rewards;
/*     */   private final Map<String, AdvancementCriterion<?>> criteria;
/*     */   private final AdvancementRequirements requirements;
/*     */   private final boolean sendsTelemetryEvent;
/*     */   private final Optional<Text> name;
/*     */   private static final Codec<Map<String, AdvancementCriterion<?>>> CRITERIA_CODEC;
/*     */   public static final Codec<Advancement> CODEC;
/*     */   
/*  38 */   static { CRITERIA_CODEC = Codec.unboundedMap((Codec)Codec.STRING, AdvancementCriterion.CODEC).validate(criteria -> criteria.isEmpty() ? DataResult.error(()) : DataResult.success(criteria));
/*     */     
/*  40 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.optionalFieldOf("parent").forGetter(Advancement::parent), (App)AdvancementDisplay.CODEC.optionalFieldOf("display").forGetter(Advancement::display), (App)AdvancementRewards.CODEC.optionalFieldOf("rewards", AdvancementRewards.NONE).forGetter(Advancement::rewards), (App)CRITERIA_CODEC.fieldOf("criteria").forGetter(Advancement::criteria), (App)AdvancementRequirements.CODEC.optionalFieldOf("requirements").forGetter(()), (App)Codec.BOOL.optionalFieldOf("sends_telemetry_event", Boolean.valueOf(false)).forGetter(Advancement::sendsTelemetryEvent)).apply((Applicative)instance, ())).validate(Advancement::validate); } public static final PacketCodec<RegistryByteBuf, Advancement> PACKET_CODEC = PacketCodec.of(Advancement::write, Advancement::read);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Advancement(Optional<Identifier> parent, Optional<AdvancementDisplay> display, AdvancementRewards rewards, Map<String, AdvancementCriterion<?>> criteria, AdvancementRequirements requirements, boolean sendsTelemetryEvent) {
/*  64 */     this(parent, display, rewards, Map.copyOf(criteria), requirements, sendsTelemetryEvent, display.map(Advancement::createNameFromDisplay));
/*     */   }
/*     */   
/*     */   private static DataResult<Advancement> validate(Advancement advancement) {
/*  68 */     return advancement.requirements().validate(advancement.criteria().keySet()).map(validated -> advancement);
/*     */   }
/*     */   
/*     */   private static Text createNameFromDisplay(AdvancementDisplay display) {
/*  72 */     Text text = display.getTitle();
/*  73 */     Formatting formatting = display.getFrame().getTitleFormat();
/*  74 */     MutableText mutableText1 = Texts.setStyleIfAbsent(text.copy(), Style.EMPTY.withColor(formatting)).append("\n").append(display.getDescription());
/*  75 */     MutableText mutableText2 = text.copy().styled(style -> style.withHoverEvent((HoverEvent)new HoverEvent.ShowText(text)));
/*  76 */     return (Text)Texts.bracketed((Text)mutableText2).formatted(formatting);
/*     */   }
/*     */   
/*     */   public static Text getNameFromIdentity(AdvancementEntry identifiedAdvancement) {
/*  80 */     return identifiedAdvancement.value().name().orElseGet(() -> Text.literal(advancementEntry.id().toString()));
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/*  84 */     buf.writeOptional(this.parent, PacketByteBuf::writeIdentifier);
/*  85 */     AdvancementDisplay.PACKET_CODEC.collect(PacketCodecs::optional).encode(buf, this.display);
/*  86 */     this.requirements.writeRequirements((PacketByteBuf)buf);
/*  87 */     buf.writeBoolean(this.sendsTelemetryEvent);
/*     */   }
/*     */   
/*     */   private static Advancement read(RegistryByteBuf buf) {
/*  91 */     return new Advancement(buf
/*  92 */         .readOptional(PacketByteBuf::readIdentifier), (Optional<AdvancementDisplay>)AdvancementDisplay.PACKET_CODEC
/*  93 */         .collect(PacketCodecs::optional).decode(buf), AdvancementRewards.NONE, 
/*     */         
/*  95 */         Map.of(), new AdvancementRequirements((PacketByteBuf)buf), buf
/*     */         
/*  97 */         .readBoolean());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRoot() {
/* 102 */     return this.parent.isEmpty();
/*     */   }
/*     */   
/*     */   public void validate(ErrorReporter errorReporter, RegistryEntryLookup.RegistryLookup lookup) {
/* 106 */     this.criteria.forEach((name, criterion) -> {
/*     */           LootContextPredicateValidator lootContextPredicateValidator = new LootContextPredicateValidator(errorReporter.makeChild((ErrorReporter.Context)new ErrorReporter.CriterionContext(name)), registryLookup);
/*     */           criterion.conditions().validate(lootContextPredicateValidator);
/*     */         });
/*     */   }
/*     */   public Advancement(Optional<Identifier> optional, Optional<AdvancementDisplay> optional2, AdvancementRewards advancementRewards, Map<String, AdvancementCriterion<?>> map, AdvancementRequirements advancementRequirements, boolean bl, Optional<Text> optional3) { this.parent = optional;
/*     */     this.display = optional2;
/*     */     this.rewards = advancementRewards;
/*     */     this.criteria = map;
/*     */     this.requirements = advancementRequirements;
/*     */     this.sendsTelemetryEvent = bl;
/*     */     this.name = optional3; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/Advancement;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/Advancement; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/Advancement;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/Advancement; }
/*     */   public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/Advancement;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/advancement/Advancement;
/*     */     //   0	8	1	o	Ljava/lang/Object; }
/*     */   public Optional<Identifier> parent() { return this.parent; }
/*     */   public Optional<AdvancementDisplay> display() { return this.display; }
/*     */   public AdvancementRewards rewards() { return this.rewards; }
/*     */   public Map<String, AdvancementCriterion<?>> criteria() { return this.criteria; } public AdvancementRequirements requirements() { return this.requirements; } public boolean sendsTelemetryEvent() { return this.sendsTelemetryEvent; } public Optional<Text> name() { return this.name; } public static class Builder
/*     */   {
/*     */     private Optional<Identifier> parentObj = Optional.empty(); private Optional<AdvancementDisplay> display = Optional.empty(); private AdvancementRewards rewards = AdvancementRewards.NONE; public static Builder create() {
/* 127 */       return (new Builder()).sendsTelemetryEvent();
/*     */     }
/*     */     private final ImmutableMap.Builder<String, AdvancementCriterion<?>> criteria = ImmutableMap.builder(); private Optional<AdvancementRequirements> requirements = Optional.empty(); private AdvancementRequirements.CriterionMerger merger = AdvancementRequirements.CriterionMerger.AND; private boolean sendsTelemetryEvent;
/*     */     public static Builder createUntelemetered() {
/* 131 */       return new Builder();
/*     */     }
/*     */     
/*     */     public Builder parent(AdvancementEntry parent) {
/* 135 */       this.parentObj = Optional.of(parent.id());
/* 136 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     @Deprecated(forRemoval = true)
/*     */     public Builder parent(Identifier parentId) {
/* 143 */       this.parentObj = Optional.of(parentId);
/* 144 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder display(ItemStack icon, Text title, Text description, @Nullable Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) {
/* 157 */       return display(new AdvancementDisplay(icon, title, description, Optional.<Identifier>ofNullable(background).map(net.minecraft.util.AssetInfo::new), frame, showToast, announceToChat, hidden));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder display(ItemConvertible icon, Text title, Text description, @Nullable Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) {
/* 172 */       return display(new AdvancementDisplay(new ItemStack((ItemConvertible)icon.asItem()), title, description, Optional.<Identifier>ofNullable(background).map(net.minecraft.util.AssetInfo::new), frame, showToast, announceToChat, hidden));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder display(AdvancementDisplay display) {
/* 180 */       this.display = Optional.of(display);
/* 181 */       return this;
/*     */     }
/*     */     
/*     */     public Builder rewards(AdvancementRewards.Builder builder) {
/* 185 */       return rewards(builder.build());
/*     */     }
/*     */     
/*     */     public Builder rewards(AdvancementRewards rewards) {
/* 189 */       this.rewards = rewards;
/* 190 */       return this;
/*     */     }
/*     */     
/*     */     public Builder criterion(String name, AdvancementCriterion<?> criterion) {
/* 194 */       this.criteria.put(name, criterion);
/* 195 */       return this;
/*     */     }
/*     */     
/*     */     public Builder criteriaMerger(AdvancementRequirements.CriterionMerger merger) {
/* 199 */       this.merger = merger;
/* 200 */       return this;
/*     */     }
/*     */     
/*     */     public Builder requirements(AdvancementRequirements requirements) {
/* 204 */       this.requirements = Optional.of(requirements);
/* 205 */       return this;
/*     */     }
/*     */     
/*     */     public Builder sendsTelemetryEvent() {
/* 209 */       this.sendsTelemetryEvent = true;
/* 210 */       return this;
/*     */     }
/*     */     
/*     */     public AdvancementEntry build(Identifier id) {
/* 214 */       ImmutableMap immutableMap = this.criteria.buildOrThrow();
/* 215 */       AdvancementRequirements advancementRequirements = this.requirements.orElseGet(() -> this.merger.create(map.keySet()));
/* 216 */       return new AdvancementEntry(id, new Advancement(this.parentObj, this.display, this.rewards, (Map<String, AdvancementCriterion<?>>)immutableMap, advancementRequirements, this.sendsTelemetryEvent));
/*     */     }
/*     */     
/*     */     public AdvancementEntry build(Consumer<AdvancementEntry> exporter, String id) {
/* 220 */       AdvancementEntry advancementEntry = build(Identifier.of(id));
/* 221 */       exporter.accept(advancementEntry);
/* 222 */       return advancementEntry;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\Advancement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private Optional<Identifier> parentObj = Optional.empty();
/*     */   private Optional<AdvancementDisplay> display = Optional.empty();
/*     */   private AdvancementRewards rewards = AdvancementRewards.NONE;
/*     */   private final ImmutableMap.Builder<String, AdvancementCriterion<?>> criteria = ImmutableMap.builder();
/*     */   private Optional<AdvancementRequirements> requirements = Optional.empty();
/*     */   private AdvancementRequirements.CriterionMerger merger = AdvancementRequirements.CriterionMerger.AND;
/*     */   private boolean sendsTelemetryEvent;
/*     */   
/*     */   public static Builder create() {
/* 127 */     return (new Builder()).sendsTelemetryEvent();
/*     */   }
/*     */   
/*     */   public static Builder createUntelemetered() {
/* 131 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder parent(AdvancementEntry parent) {
/* 135 */     this.parentObj = Optional.of(parent.id());
/* 136 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public Builder parent(Identifier parentId) {
/* 143 */     this.parentObj = Optional.of(parentId);
/* 144 */     return this;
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
/*     */   public Builder display(ItemStack icon, Text title, Text description, @Nullable Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) {
/* 157 */     return display(new AdvancementDisplay(icon, title, description, Optional.<Identifier>ofNullable(background).map(net.minecraft.util.AssetInfo::new), frame, showToast, announceToChat, hidden));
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
/*     */   public Builder display(ItemConvertible icon, Text title, Text description, @Nullable Identifier background, AdvancementFrame frame, boolean showToast, boolean announceToChat, boolean hidden) {
/* 172 */     return display(new AdvancementDisplay(new ItemStack((ItemConvertible)icon.asItem()), title, description, Optional.<Identifier>ofNullable(background).map(net.minecraft.util.AssetInfo::new), frame, showToast, announceToChat, hidden));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Builder display(AdvancementDisplay display) {
/* 180 */     this.display = Optional.of(display);
/* 181 */     return this;
/*     */   }
/*     */   
/*     */   public Builder rewards(AdvancementRewards.Builder builder) {
/* 185 */     return rewards(builder.build());
/*     */   }
/*     */   
/*     */   public Builder rewards(AdvancementRewards rewards) {
/* 189 */     this.rewards = rewards;
/* 190 */     return this;
/*     */   }
/*     */   
/*     */   public Builder criterion(String name, AdvancementCriterion<?> criterion) {
/* 194 */     this.criteria.put(name, criterion);
/* 195 */     return this;
/*     */   }
/*     */   
/*     */   public Builder criteriaMerger(AdvancementRequirements.CriterionMerger merger) {
/* 199 */     this.merger = merger;
/* 200 */     return this;
/*     */   }
/*     */   
/*     */   public Builder requirements(AdvancementRequirements requirements) {
/* 204 */     this.requirements = Optional.of(requirements);
/* 205 */     return this;
/*     */   }
/*     */   
/*     */   public Builder sendsTelemetryEvent() {
/* 209 */     this.sendsTelemetryEvent = true;
/* 210 */     return this;
/*     */   }
/*     */   
/*     */   public AdvancementEntry build(Identifier id) {
/* 214 */     ImmutableMap immutableMap = this.criteria.buildOrThrow();
/* 215 */     AdvancementRequirements advancementRequirements = this.requirements.orElseGet(() -> this.merger.create(map.keySet()));
/* 216 */     return new AdvancementEntry(id, new Advancement(this.parentObj, this.display, this.rewards, (Map<String, AdvancementCriterion<?>>)immutableMap, advancementRequirements, this.sendsTelemetryEvent));
/*     */   }
/*     */   
/*     */   public AdvancementEntry build(Consumer<AdvancementEntry> exporter, String id) {
/* 220 */     AdvancementEntry advancementEntry = build(Identifier.of(id));
/* 221 */     exporter.accept(advancementEntry);
/* 222 */     return advancementEntry;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\Advancement$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
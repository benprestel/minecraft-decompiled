/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.predicate.BlockPredicate;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockPredicatesComponent
/*     */ {
/*  40 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final Codec<BlockPredicatesComponent> CODEC; public static final PacketCodec<RegistryByteBuf, BlockPredicatesComponent> PACKET_CODEC; static { CODEC = Codecs.listOrSingle(BlockPredicate.CODEC, Codecs.nonEmptyList(BlockPredicate.CODEC.listOf())).xmap(BlockPredicatesComponent::new, checker -> checker.predicates);
/*     */     
/*  42 */     PACKET_CODEC = PacketCodec.tuple(BlockPredicate.PACKET_CODEC.collect(PacketCodecs.toList()), blockPredicatesChecker -> blockPredicatesChecker.predicates, BlockPredicatesComponent::new); } public static final Text CAN_BREAK_TEXT = (Text)Text.translatable("item.canBreak").formatted(Formatting.GRAY); public static final Text CAN_PLACE_TEXT = (Text)Text.translatable("item.canPlace").formatted(Formatting.GRAY); private static final Text CAN_USE_UNKNOWN_TEXT = (Text)Text.translatable("item.canUse.unknown").formatted(Formatting.GRAY);
/*     */   
/*     */   private final List<BlockPredicate> predicates;
/*     */   
/*     */   @Nullable
/*     */   private List<Text> tooltipText;
/*     */   
/*     */   @Nullable
/*     */   private CachedBlockPosition cachedPos;
/*     */   
/*     */   private boolean lastResult;
/*     */   private boolean nbtAware;
/*     */   
/*     */   public BlockPredicatesComponent(List<BlockPredicate> predicates) {
/*  56 */     this.predicates = predicates;
/*     */   }
/*     */   
/*     */   private static boolean canUseCache(CachedBlockPosition pos, @Nullable CachedBlockPosition cachedPos, boolean nbtAware) {
/*  60 */     if (cachedPos == null || pos.getBlockState() != cachedPos.getBlockState())
/*  61 */       return false; 
/*  62 */     if (!nbtAware)
/*  63 */       return true; 
/*  64 */     if (pos.getBlockEntity() == null && cachedPos.getBlockEntity() == null)
/*  65 */       return true; 
/*  66 */     if (pos.getBlockEntity() == null || cachedPos.getBlockEntity() == null)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  77 */       return false; }  ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER); try { DynamicRegistryManager dynamicRegistryManager = pos.getWorld().getRegistryManager(); NbtCompound nbtCompound = getNbt(pos.getBlockEntity(), dynamicRegistryManager, (ErrorReporter)logging); NbtCompound nbtCompound2 = getNbt(cachedPos.getBlockEntity(), dynamicRegistryManager, (ErrorReporter)logging); boolean bool = Objects.equals(nbtCompound, nbtCompound2); logging.close(); return bool; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1)
/*     */       { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/*  82 */      } private static NbtCompound getNbt(BlockEntity blockEntity, DynamicRegistryManager registries, ErrorReporter errorReporter) { NbtWriteView nbtWriteView = NbtWriteView.create(errorReporter.makeChild(blockEntity.getReporterContext()), (RegistryWrapper.WrapperLookup)registries);
/*  83 */     blockEntity.writeDataWithId((WriteView)nbtWriteView);
/*  84 */     return nbtWriteView.getNbt(); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean check(CachedBlockPosition cachedPos) {
/*  92 */     if (canUseCache(cachedPos, this.cachedPos, this.nbtAware)) {
/*  93 */       return this.lastResult;
/*     */     }
/*  95 */     this.cachedPos = cachedPos;
/*  96 */     this.nbtAware = false;
/*     */     
/*  98 */     for (BlockPredicate blockPredicate : this.predicates) {
/*  99 */       if (blockPredicate.test(cachedPos)) {
/* 100 */         this.nbtAware |= blockPredicate.hasNbt();
/* 101 */         this.lastResult = true;
/* 102 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 106 */     this.lastResult = false;
/* 107 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<Text> getOrCreateTooltipText() {
/* 112 */     if (this.tooltipText == null) {
/* 113 */       this.tooltipText = createTooltipText(this.predicates);
/*     */     }
/*     */     
/* 116 */     return this.tooltipText;
/*     */   }
/*     */   
/*     */   public void addTooltips(Consumer<Text> adder) {
/* 120 */     getOrCreateTooltipText().forEach(adder);
/*     */   }
/*     */   
/*     */   private static List<Text> createTooltipText(List<BlockPredicate> blockPredicates) {
/* 124 */     for (BlockPredicate blockPredicate : blockPredicates) {
/* 125 */       if (blockPredicate.blocks().isEmpty()) {
/* 126 */         return List.of(CAN_USE_UNKNOWN_TEXT);
/*     */       }
/*     */     } 
/*     */     
/* 130 */     return blockPredicates.stream()
/* 131 */       .flatMap(predicate -> ((RegistryEntryList)predicate.blocks().orElseThrow()).stream())
/* 132 */       .distinct()
/* 133 */       .map(block -> ((Block)block.value()).getName().formatted(Formatting.DARK_GRAY))
/* 134 */       .toList();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 138 */     if (this == o) {
/* 139 */       return true;
/*     */     }
/* 141 */     if (o instanceof BlockPredicatesComponent) { BlockPredicatesComponent blockPredicatesComponent = (BlockPredicatesComponent)o; return this.predicates.equals(blockPredicatesComponent.predicates); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 146 */     return this.predicates.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 150 */     return "AdventureModePredicate{predicates=" + String.valueOf(this.predicates) + "}";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BlockPredicatesComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
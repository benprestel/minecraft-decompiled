/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.BitSet;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class FilterMask
/*     */ {
/*     */   public static final Codec<FilterMask> CODEC = StringIdentifiable.createCodec(FilterStatus::values).dispatch(FilterMask::getStatus, FilterStatus::getCodec);
/*     */   public static final FilterMask FULLY_FILTERED = new FilterMask(new BitSet(0), FilterStatus.FULLY_FILTERED);
/*     */   public static final FilterMask PASS_THROUGH = new FilterMask(new BitSet(0), FilterStatus.PASS_THROUGH);
/*     */   public static final Style FILTERED_STYLE = Style.EMPTY.withColor(Formatting.DARK_GRAY).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.translatable("chat.filtered")));
/*     */   static final MapCodec<FilterMask> PASS_THROUGH_CODEC = MapCodec.unit(PASS_THROUGH);
/*     */   static final MapCodec<FilterMask> FULLY_FILTERED_CODEC = MapCodec.unit(FULLY_FILTERED);
/*     */   static final MapCodec<FilterMask> PARTIALLY_FILTERED_CODEC = Codecs.BIT_SET.xmap(FilterMask::new, FilterMask::getMask).fieldOf("value");
/*     */   private static final char FILTERED = '#';
/*     */   private final BitSet mask;
/*     */   private final FilterStatus status;
/*     */   
/*     */   private FilterMask(BitSet mask, FilterStatus status) {
/*  34 */     this.mask = mask;
/*  35 */     this.status = status;
/*     */   }
/*     */   
/*     */   private FilterMask(BitSet mask) {
/*  39 */     this.mask = mask;
/*  40 */     this.status = FilterStatus.PARTIALLY_FILTERED;
/*     */   }
/*     */   
/*     */   public FilterMask(int length) {
/*  44 */     this(new BitSet(length), FilterStatus.PARTIALLY_FILTERED);
/*     */   }
/*     */   
/*     */   private FilterStatus getStatus() {
/*  48 */     return this.status;
/*     */   }
/*     */   
/*     */   private BitSet getMask() {
/*  52 */     return this.mask;
/*     */   }
/*     */   
/*     */   public static FilterMask readMask(PacketByteBuf buf) {
/*  56 */     FilterStatus filterStatus = (FilterStatus)buf.readEnumConstant(FilterStatus.class);
/*     */     
/*  58 */     switch (filterStatus.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: break; }  return 
/*     */ 
/*     */       
/*  61 */       new FilterMask(buf.readBitSet(), FilterStatus.PARTIALLY_FILTERED);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void writeMask(PacketByteBuf buf, FilterMask mask) {
/*  66 */     buf.writeEnumConstant(mask.status);
/*  67 */     if (mask.status == FilterStatus.PARTIALLY_FILTERED) {
/*  68 */       buf.writeBitSet(mask.mask);
/*     */     }
/*     */   }
/*     */   
/*     */   public void markFiltered(int index) {
/*  73 */     this.mask.set(index);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String filter(String raw) {
/*  78 */     switch (this.status.ordinal()) { default: throw new MatchException(null, null);
/*     */       case 1: 
/*     */       case 0: 
/*     */       case 2:
/*  82 */         break; }  char[] cs = raw.toCharArray();
/*     */     
/*  84 */     for (int i = 0; i < cs.length && i < this.mask.length(); i++) {
/*  85 */       if (this.mask.get(i)) {
/*  86 */         cs[i] = '#';
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getFilteredText(String message) {
/*  97 */     switch (this.status.ordinal()) { default: throw new MatchException(null, null);
/*     */       case 1: 
/*     */       case 0: 
/*     */       case 2:
/* 101 */         break; }  MutableText mutableText = Text.empty();
/* 102 */     int i = 0;
/* 103 */     boolean bl = this.mask.get(0);
/*     */     
/*     */     while (true) {
/* 106 */       int j = bl ? this.mask.nextClearBit(i) : this.mask.nextSetBit(i);
/* 107 */       j = (j < 0) ? message.length() : j;
/* 108 */       if (j == i);
/*     */ 
/*     */ 
/*     */       
/* 112 */       if (bl) {
/* 113 */         mutableText.append((Text)Text.literal(StringUtils.repeat('#', j - i)).fillStyle(FILTERED_STYLE));
/*     */       } else {
/* 115 */         mutableText.append(message.substring(i, j));
/*     */       } 
/*     */       
/* 118 */       bl = !bl;
/* 119 */       i = j;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPassThrough() {
/* 126 */     return (this.status == FilterStatus.PASS_THROUGH);
/*     */   }
/*     */   
/*     */   public boolean isFullyFiltered() {
/* 130 */     return (this.status == FilterStatus.FULLY_FILTERED);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 134 */     if (this == o)
/* 135 */       return true; 
/* 136 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/* 140 */       return false; } 
/*     */     FilterMask filterMask = (FilterMask)o;
/*     */     return (this.mask.equals(filterMask.mask) && this.status == filterMask.status);
/*     */   }
/*     */   public int hashCode() {
/* 145 */     i = this.mask.hashCode();
/* 146 */     return 31 * i + this.status.hashCode();
/*     */   }
/*     */   
/*     */   private enum FilterStatus implements StringIdentifiable {
/* 150 */     PASS_THROUGH("pass_through", () -> FilterMask.PASS_THROUGH_CODEC),
/* 151 */     FULLY_FILTERED("fully_filtered", () -> FilterMask.FULLY_FILTERED_CODEC),
/* 152 */     PARTIALLY_FILTERED("partially_filtered", () -> FilterMask.PARTIALLY_FILTERED_CODEC);
/*     */     
/*     */     private final String id;
/*     */     private final Supplier<MapCodec<FilterMask>> codecSupplier;
/*     */     
/*     */     FilterStatus(String id, Supplier<MapCodec<FilterMask>> codecSupplier) {
/* 158 */       this.id = id;
/* 159 */       this.codecSupplier = codecSupplier;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 164 */       return this.id;
/*     */     }
/*     */     
/*     */     private MapCodec<FilterMask> getCodec() {
/* 168 */       return this.codecSupplier.get();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\FilterMask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
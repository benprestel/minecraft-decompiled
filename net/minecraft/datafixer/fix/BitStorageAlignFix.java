/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.types.templates.List;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.stream.LongStream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class BitStorageAlignFix extends DataFix {
/*     */   private static final int ELEMENT_BIT_SHIFT = 6;
/*     */   private static final int CHUNK_WIDTH = 16;
/*     */   private static final int CHUNK_LENGTH = 16;
/*     */   private static final int MAX_BLOCK_STATE_ID = 4096;
/*     */   private static final int HEIGHT_VALUE_BITS = 9;
/*     */   private static final int MAX_HEIGHT_VALUE = 256;
/*     */   
/*     */   public BitStorageAlignFix(Schema outputSchema) {
/*  28 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  33 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/*  34 */     Type<?> type2 = type.findFieldType("Level");
/*  35 */     OpticFinder<?> opticFinder = DSL.fieldFinder("Level", type2);
/*  36 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Sections");
/*  37 */     Type<?> type3 = ((List.ListType)opticFinder2.type()).getElement();
/*  38 */     OpticFinder<?> opticFinder3 = DSL.typeFinder(type3);
/*  39 */     Type<Pair<String, Dynamic<?>>> type4 = DSL.named(TypeReferences.BLOCK_STATE.typeName(), DSL.remainderType());
/*  40 */     OpticFinder<List<Pair<String, Dynamic<?>>>> opticFinder4 = DSL.fieldFinder("Palette", (Type)DSL.list(type4));
/*  41 */     return fixTypeEverywhereTyped("BitStorageAlignFix", type, getOutputSchema().getType(TypeReferences.CHUNK), chunk -> chunk.updateTyped(opticFinder, ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Typed<?> fixHeightmaps(Typed<?> fixedLevel) {
/*  50 */     return fixedLevel.update(DSL.remainderFinder(), levelDynamic -> levelDynamic.update("Heightmaps", ()));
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
/*     */   private static Typed<?> fixLevel(OpticFinder<?> levelSectionsFinder, OpticFinder<?> sectionFinder, OpticFinder<List<Pair<String, Dynamic<?>>>> paletteFinder, Typed<?> level) {
/*  64 */     return level.updateTyped(levelSectionsFinder, levelSection -> levelSection.updateTyped(opticFinder, ()));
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
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixBitStorageArray(Dynamic<?> sectionDynamic, Dynamic<?> statesDynamic, int maxValue, int elementBits) {
/*  82 */     long[] ls = statesDynamic.asLongStream().toArray();
/*  83 */     long[] ms = resizePackedIntArray(maxValue, elementBits, ls);
/*  84 */     return sectionDynamic.createLongList(LongStream.of(ms));
/*     */   }
/*     */   
/*     */   public static long[] resizePackedIntArray(int maxValue, int elementBits, long[] elements) {
/*  88 */     int i = elements.length;
/*  89 */     if (i == 0) {
/*  90 */       return elements;
/*     */     }
/*  92 */     long l = (1L << elementBits) - 1L;
/*  93 */     int j = 64 / elementBits;
/*  94 */     int k = (maxValue + j - 1) / j;
/*  95 */     long[] ls = new long[k];
/*  96 */     int m = 0;
/*  97 */     int n = 0;
/*  98 */     long o = 0L;
/*  99 */     int p = 0;
/* 100 */     long q = elements[0];
/* 101 */     long r = (i > 1) ? elements[1] : 0L;
/*     */     
/* 103 */     for (int s = 0; s < maxValue; s++) {
/* 104 */       long x; int t = s * elementBits;
/* 105 */       int u = t >> 6;
/* 106 */       int v = (s + 1) * elementBits - 1 >> 6;
/* 107 */       int w = t ^ u << 6;
/* 108 */       if (u != p) {
/* 109 */         q = r;
/* 110 */         r = (u + 1 < i) ? elements[u + 1] : 0L;
/* 111 */         p = u;
/*     */       } 
/*     */ 
/*     */       
/* 115 */       if (u == v) {
/* 116 */         x = q >>> w & l;
/*     */       } else {
/* 118 */         int i1 = 64 - w;
/* 119 */         x = (q >>> w | r << i1) & l;
/*     */       } 
/*     */       
/* 122 */       int y = n + elementBits;
/* 123 */       if (y >= 64) {
/* 124 */         ls[m++] = o;
/* 125 */         o = x;
/* 126 */         n = elementBits;
/*     */       } else {
/* 128 */         o |= x << n;
/* 129 */         n = y;
/*     */       } 
/*     */     } 
/*     */     
/* 133 */     if (o != 0L) {
/* 134 */       ls[m] = o;
/*     */     }
/*     */     
/* 137 */     return ls;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BitStorageAlignFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
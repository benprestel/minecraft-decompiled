/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.base.Splitter;
/*     */ import com.google.common.collect.Comparators;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.nbt.visitor.NbtOrderedStringFormatter;
/*     */ import net.minecraft.nbt.visitor.NbtTextFormatter;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NbtHelper
/*     */ {
/*     */   private static final Comparator<NbtList> BLOCK_POS_COMPARATOR;
/*     */   private static final Comparator<NbtList> ENTITY_POS_COMPARATOR;
/*     */   
/*     */   static {
/*  50 */     BLOCK_POS_COMPARATOR = Comparator.<NbtList>comparingInt(nbt -> nbt.getInt(1, 0)).thenComparingInt(nbt -> nbt.getInt(0, 0)).thenComparingInt(nbt -> nbt.getInt(2, 0));
/*     */ 
/*     */     
/*  53 */     ENTITY_POS_COMPARATOR = Comparator.<NbtList>comparingDouble(nbt -> nbt.getDouble(1, 0.0D)).thenComparingDouble(nbt -> nbt.getDouble(0, 0.0D)).thenComparingDouble(nbt -> nbt.getDouble(2, 0.0D)); } private static final Codec<RegistryKey<Block>> BLOCK_KEY_CODEC = RegistryKey.createCodec(RegistryKeys.BLOCK); public static final String DATA_KEY = "data"; private static final char LEFT_CURLY_BRACKET = '{'; private static final Splitter COMMA_SPLITTER = Splitter.on(","); private static final char RIGHT_CURLY_BRACKET = '}'; private static final String COMMA = ","; private static final char COLON = ':'; private static final Splitter COLON_SPLITTER = Splitter.on(':').limit(2); private static final Logger LOGGER = LogUtils.getLogger();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int field_33229 = 2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int field_33230 = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public static boolean matches(@Nullable NbtElement standard, @Nullable NbtElement subject, boolean ignoreListOrder) {
/*  96 */     if (standard == subject)
/*  97 */       return true; 
/*  98 */     if (standard == null)
/*  99 */       return true; 
/* 100 */     if (subject == null)
/* 101 */       return false; 
/* 102 */     if (!standard.getClass().equals(subject.getClass()))
/* 103 */       return false; 
/* 104 */     if (standard instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)standard;
/* 105 */       NbtCompound nbtCompound2 = (NbtCompound)subject;
/* 106 */       if (nbtCompound2.getSize() < nbtCompound.getSize()) {
/* 107 */         return false;
/*     */       }
/* 109 */       for (Map.Entry<String, NbtElement> entry : nbtCompound.entrySet()) {
/* 110 */         NbtElement nbtElement = entry.getValue();
/* 111 */         if (!matches(nbtElement, nbtCompound2.get(entry.getKey()), ignoreListOrder)) {
/* 112 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 116 */       return true; }
/*     */     
/* 118 */     if (standard instanceof NbtList) { NbtList nbtList = (NbtList)standard; if (ignoreListOrder) {
/* 119 */         NbtList nbtList2 = (NbtList)subject;
/* 120 */         if (nbtList.isEmpty())
/* 121 */           return nbtList2.isEmpty(); 
/* 122 */         if (nbtList2.size() < nbtList.size()) {
/* 123 */           return false;
/*     */         }
/* 125 */         for (NbtElement nbtElement2 : nbtList) {
/* 126 */           boolean bl = false;
/*     */           
/* 128 */           for (NbtElement nbtElement3 : nbtList2) {
/* 129 */             if (matches(nbtElement2, nbtElement3, ignoreListOrder)) {
/* 130 */               bl = true;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/* 135 */           if (!bl) {
/* 136 */             return false;
/*     */           }
/*     */         } 
/*     */         
/* 140 */         return true;
/*     */       }  }
/*     */     
/* 143 */     return standard.equals(subject);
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
/*     */   public static BlockState toBlockState(RegistryEntryLookup<Block> blockLookup, NbtCompound nbt) {
/* 156 */     Objects.requireNonNull(blockLookup); Optional<? extends RegistryEntry<Block>> optional = nbt.<RegistryKey<Block>>get("Name", BLOCK_KEY_CODEC).flatMap(blockLookup::getOptional);
/* 157 */     if (optional.isEmpty()) {
/* 158 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 160 */     Block block = (Block)((RegistryEntry)optional.get()).value();
/* 161 */     BlockState blockState = block.getDefaultState();
/* 162 */     Optional<NbtCompound> optional2 = nbt.getCompound("Properties");
/* 163 */     if (optional2.isPresent()) {
/* 164 */       StateManager<Block, BlockState> stateManager = block.getStateManager();
/*     */       
/* 166 */       for (String string : ((NbtCompound)optional2.get()).getKeys()) {
/* 167 */         Property<?> property = stateManager.getProperty(string);
/* 168 */         if (property != null) {
/* 169 */           blockState = withProperty(blockState, property, string, optional2.get(), nbt);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 174 */     return blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <S extends net.minecraft.state.State<?, S>, T extends Comparable<T>> S withProperty(S state, Property<T> property, String key, NbtCompound properties, NbtCompound root) {
/* 181 */     Objects.requireNonNull(property); Optional<T> optional = properties.getString(key).flatMap(property::parse);
/* 182 */     if (optional.isPresent()) {
/* 183 */       return (S)state.with(property, (Comparable)optional.get());
/*     */     }
/* 185 */     LOGGER.warn("Unable to read property: {} with value: {} for blockstate: {}", new Object[] { key, properties.get(key), root });
/* 186 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtCompound fromBlockState(BlockState state) {
/* 196 */     NbtCompound nbtCompound = new NbtCompound();
/* 197 */     nbtCompound.putString("Name", Registries.BLOCK.getId(state.getBlock()).toString());
/* 198 */     Map<Property<?>, Comparable<?>> map = state.getEntries();
/* 199 */     if (!map.isEmpty()) {
/* 200 */       NbtCompound nbtCompound2 = new NbtCompound();
/*     */       
/* 202 */       for (Map.Entry<Property<?>, Comparable<?>> entry : map.entrySet()) {
/* 203 */         Property<?> property = entry.getKey();
/* 204 */         nbtCompound2.putString(property.getName(), nameValue(property, entry.getValue()));
/*     */       } 
/*     */       
/* 207 */       nbtCompound.put("Properties", nbtCompound2);
/*     */     } 
/*     */     
/* 210 */     return nbtCompound;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtCompound fromFluidState(FluidState state) {
/* 217 */     NbtCompound nbtCompound = new NbtCompound();
/* 218 */     nbtCompound.putString("Name", Registries.FLUID.getId(state.getFluid()).toString());
/* 219 */     Map<Property<?>, Comparable<?>> map = state.getEntries();
/* 220 */     if (!map.isEmpty()) {
/* 221 */       NbtCompound nbtCompound2 = new NbtCompound();
/*     */       
/* 223 */       for (Map.Entry<Property<?>, Comparable<?>> entry : map.entrySet()) {
/* 224 */         Property<?> property = entry.getKey();
/* 225 */         nbtCompound2.putString(property.getName(), nameValue(property, entry.getValue()));
/*     */       } 
/*     */       
/* 228 */       nbtCompound.put("Properties", nbtCompound2);
/*     */     } 
/*     */     
/* 231 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> String nameValue(Property<T> property, Comparable<?> value) {
/* 235 */     return property.name(value);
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
/*     */   public static String toFormattedString(NbtElement nbt) {
/* 249 */     return toFormattedString(nbt, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String toFormattedString(NbtElement nbt, boolean withArrayContents) {
/* 259 */     return appendFormattedString(new StringBuilder(), nbt, 0, withArrayContents).toString();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StringBuilder appendFormattedString(StringBuilder stringBuilder, NbtElement nbt, int depth, boolean withArrayContents) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: dup
/*     */     //   2: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   5: pop
/*     */     //   6: astore #4
/*     */     //   8: iconst_0
/*     */     //   9: istore #5
/*     */     //   11: aload #4
/*     */     //   13: iload #5
/*     */     //   15: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   20: tableswitch default -> 64, 0 -> 74, 1 -> 90, 2 -> 101, 3 -> 310, 4 -> 445, 5 -> 720, 6 -> 968
/*     */     //   64: new java/lang/MatchException
/*     */     //   67: dup
/*     */     //   68: aconst_null
/*     */     //   69: aconst_null
/*     */     //   70: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   73: athrow
/*     */     //   74: aload #4
/*     */     //   76: checkcast net/minecraft/nbt/NbtPrimitive
/*     */     //   79: astore #6
/*     */     //   81: aload_0
/*     */     //   82: aload #6
/*     */     //   84: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
/*     */     //   87: goto -> 1245
/*     */     //   90: aload #4
/*     */     //   92: checkcast net/minecraft/nbt/NbtEnd
/*     */     //   95: astore #7
/*     */     //   97: aload_0
/*     */     //   98: goto -> 1245
/*     */     //   101: aload #4
/*     */     //   103: checkcast net/minecraft/nbt/NbtByteArray
/*     */     //   106: astore #8
/*     */     //   108: aload #8
/*     */     //   110: invokevirtual getByteArray : ()[B
/*     */     //   113: astore #9
/*     */     //   115: aload #9
/*     */     //   117: arraylength
/*     */     //   118: istore #10
/*     */     //   120: iload_2
/*     */     //   121: aload_0
/*     */     //   122: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   125: ldc_w 'byte['
/*     */     //   128: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   131: iload #10
/*     */     //   133: invokevirtual append : (I)Ljava/lang/StringBuilder;
/*     */     //   136: ldc_w '] {\\n'
/*     */     //   139: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   142: pop
/*     */     //   143: iload_3
/*     */     //   144: ifeq -> 274
/*     */     //   147: iload_2
/*     */     //   148: iconst_1
/*     */     //   149: iadd
/*     */     //   150: aload_0
/*     */     //   151: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   154: pop
/*     */     //   155: iconst_0
/*     */     //   156: istore #11
/*     */     //   158: iload #11
/*     */     //   160: aload #9
/*     */     //   162: arraylength
/*     */     //   163: if_icmpge -> 271
/*     */     //   166: iload #11
/*     */     //   168: ifeq -> 178
/*     */     //   171: aload_0
/*     */     //   172: bipush #44
/*     */     //   174: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   177: pop
/*     */     //   178: iload #11
/*     */     //   180: bipush #16
/*     */     //   182: irem
/*     */     //   183: ifne -> 220
/*     */     //   186: iload #11
/*     */     //   188: bipush #16
/*     */     //   190: idiv
/*     */     //   191: ifle -> 220
/*     */     //   194: aload_0
/*     */     //   195: bipush #10
/*     */     //   197: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   200: pop
/*     */     //   201: iload #11
/*     */     //   203: aload #9
/*     */     //   205: arraylength
/*     */     //   206: if_icmpge -> 232
/*     */     //   209: iload_2
/*     */     //   210: iconst_1
/*     */     //   211: iadd
/*     */     //   212: aload_0
/*     */     //   213: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   216: pop
/*     */     //   217: goto -> 232
/*     */     //   220: iload #11
/*     */     //   222: ifeq -> 232
/*     */     //   225: aload_0
/*     */     //   226: bipush #32
/*     */     //   228: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   231: pop
/*     */     //   232: aload_0
/*     */     //   233: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
/*     */     //   236: ldc_w '0x%02X'
/*     */     //   239: iconst_1
/*     */     //   240: anewarray java/lang/Object
/*     */     //   243: dup
/*     */     //   244: iconst_0
/*     */     //   245: aload #9
/*     */     //   247: iload #11
/*     */     //   249: baload
/*     */     //   250: sipush #255
/*     */     //   253: iand
/*     */     //   254: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   257: aastore
/*     */     //   258: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   261: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   264: pop
/*     */     //   265: iinc #11, 1
/*     */     //   268: goto -> 158
/*     */     //   271: goto -> 288
/*     */     //   274: iload_2
/*     */     //   275: iconst_1
/*     */     //   276: iadd
/*     */     //   277: aload_0
/*     */     //   278: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   281: ldc_w ' // Skipped, supply withBinaryBlobs true'
/*     */     //   284: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   287: pop
/*     */     //   288: aload_0
/*     */     //   289: bipush #10
/*     */     //   291: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   294: pop
/*     */     //   295: iload_2
/*     */     //   296: aload_0
/*     */     //   297: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   300: bipush #125
/*     */     //   302: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   305: pop
/*     */     //   306: aload_0
/*     */     //   307: goto -> 1245
/*     */     //   310: aload #4
/*     */     //   312: checkcast net/minecraft/nbt/NbtList
/*     */     //   315: astore #9
/*     */     //   317: aload #9
/*     */     //   319: invokevirtual size : ()I
/*     */     //   322: istore #10
/*     */     //   324: iload_2
/*     */     //   325: aload_0
/*     */     //   326: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   329: ldc_w 'list'
/*     */     //   332: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   335: ldc_w '['
/*     */     //   338: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   341: iload #10
/*     */     //   343: invokevirtual append : (I)Ljava/lang/StringBuilder;
/*     */     //   346: ldc_w '] ['
/*     */     //   349: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   352: pop
/*     */     //   353: iload #10
/*     */     //   355: ifeq -> 365
/*     */     //   358: aload_0
/*     */     //   359: bipush #10
/*     */     //   361: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   364: pop
/*     */     //   365: iconst_0
/*     */     //   366: istore #11
/*     */     //   368: iload #11
/*     */     //   370: iload #10
/*     */     //   372: if_icmpge -> 418
/*     */     //   375: iload #11
/*     */     //   377: ifeq -> 388
/*     */     //   380: aload_0
/*     */     //   381: ldc_w ',\\n'
/*     */     //   384: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   387: pop
/*     */     //   388: iload_2
/*     */     //   389: iconst_1
/*     */     //   390: iadd
/*     */     //   391: aload_0
/*     */     //   392: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   395: pop
/*     */     //   396: aload_0
/*     */     //   397: aload #9
/*     */     //   399: iload #11
/*     */     //   401: invokevirtual method_10534 : (I)Lnet/minecraft/nbt/NbtElement;
/*     */     //   404: iload_2
/*     */     //   405: iconst_1
/*     */     //   406: iadd
/*     */     //   407: iload_3
/*     */     //   408: invokestatic appendFormattedString : (Ljava/lang/StringBuilder;Lnet/minecraft/nbt/NbtElement;IZ)Ljava/lang/StringBuilder;
/*     */     //   411: pop
/*     */     //   412: iinc #11, 1
/*     */     //   415: goto -> 368
/*     */     //   418: iload #10
/*     */     //   420: ifeq -> 430
/*     */     //   423: aload_0
/*     */     //   424: bipush #10
/*     */     //   426: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   429: pop
/*     */     //   430: iload_2
/*     */     //   431: aload_0
/*     */     //   432: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   435: bipush #93
/*     */     //   437: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   440: pop
/*     */     //   441: aload_0
/*     */     //   442: goto -> 1245
/*     */     //   445: aload #4
/*     */     //   447: checkcast net/minecraft/nbt/NbtIntArray
/*     */     //   450: astore #10
/*     */     //   452: aload #10
/*     */     //   454: invokevirtual getIntArray : ()[I
/*     */     //   457: astore #11
/*     */     //   459: iconst_0
/*     */     //   460: istore #12
/*     */     //   462: aload #11
/*     */     //   464: astore #13
/*     */     //   466: aload #13
/*     */     //   468: arraylength
/*     */     //   469: istore #14
/*     */     //   471: iconst_0
/*     */     //   472: istore #15
/*     */     //   474: iload #15
/*     */     //   476: iload #14
/*     */     //   478: if_icmpge -> 525
/*     */     //   481: aload #13
/*     */     //   483: iload #15
/*     */     //   485: iaload
/*     */     //   486: istore #16
/*     */     //   488: iload #12
/*     */     //   490: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
/*     */     //   493: ldc_w '%X'
/*     */     //   496: iconst_1
/*     */     //   497: anewarray java/lang/Object
/*     */     //   500: dup
/*     */     //   501: iconst_0
/*     */     //   502: iload #16
/*     */     //   504: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   507: aastore
/*     */     //   508: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   511: invokevirtual length : ()I
/*     */     //   514: invokestatic max : (II)I
/*     */     //   517: istore #12
/*     */     //   519: iinc #15, 1
/*     */     //   522: goto -> 474
/*     */     //   525: aload #11
/*     */     //   527: arraylength
/*     */     //   528: istore #13
/*     */     //   530: iload_2
/*     */     //   531: aload_0
/*     */     //   532: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   535: ldc_w 'int['
/*     */     //   538: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   541: iload #13
/*     */     //   543: invokevirtual append : (I)Ljava/lang/StringBuilder;
/*     */     //   546: ldc_w '] {\\n'
/*     */     //   549: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   552: pop
/*     */     //   553: iload_3
/*     */     //   554: ifeq -> 684
/*     */     //   557: iload_2
/*     */     //   558: iconst_1
/*     */     //   559: iadd
/*     */     //   560: aload_0
/*     */     //   561: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   564: pop
/*     */     //   565: iconst_0
/*     */     //   566: istore #14
/*     */     //   568: iload #14
/*     */     //   570: aload #11
/*     */     //   572: arraylength
/*     */     //   573: if_icmpge -> 681
/*     */     //   576: iload #14
/*     */     //   578: ifeq -> 588
/*     */     //   581: aload_0
/*     */     //   582: bipush #44
/*     */     //   584: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   587: pop
/*     */     //   588: iload #14
/*     */     //   590: bipush #16
/*     */     //   592: irem
/*     */     //   593: ifne -> 630
/*     */     //   596: iload #14
/*     */     //   598: bipush #16
/*     */     //   600: idiv
/*     */     //   601: ifle -> 630
/*     */     //   604: aload_0
/*     */     //   605: bipush #10
/*     */     //   607: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   610: pop
/*     */     //   611: iload #14
/*     */     //   613: aload #11
/*     */     //   615: arraylength
/*     */     //   616: if_icmpge -> 642
/*     */     //   619: iload_2
/*     */     //   620: iconst_1
/*     */     //   621: iadd
/*     */     //   622: aload_0
/*     */     //   623: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   626: pop
/*     */     //   627: goto -> 642
/*     */     //   630: iload #14
/*     */     //   632: ifeq -> 642
/*     */     //   635: aload_0
/*     */     //   636: bipush #32
/*     */     //   638: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   641: pop
/*     */     //   642: aload_0
/*     */     //   643: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
/*     */     //   646: iload #12
/*     */     //   648: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
/*     */     //   653: iconst_1
/*     */     //   654: anewarray java/lang/Object
/*     */     //   657: dup
/*     */     //   658: iconst_0
/*     */     //   659: aload #11
/*     */     //   661: iload #14
/*     */     //   663: iaload
/*     */     //   664: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   667: aastore
/*     */     //   668: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   671: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   674: pop
/*     */     //   675: iinc #14, 1
/*     */     //   678: goto -> 568
/*     */     //   681: goto -> 698
/*     */     //   684: iload_2
/*     */     //   685: iconst_1
/*     */     //   686: iadd
/*     */     //   687: aload_0
/*     */     //   688: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   691: ldc_w ' // Skipped, supply withBinaryBlobs true'
/*     */     //   694: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   697: pop
/*     */     //   698: aload_0
/*     */     //   699: bipush #10
/*     */     //   701: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   704: pop
/*     */     //   705: iload_2
/*     */     //   706: aload_0
/*     */     //   707: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   710: bipush #125
/*     */     //   712: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   715: pop
/*     */     //   716: aload_0
/*     */     //   717: goto -> 1245
/*     */     //   720: aload #4
/*     */     //   722: checkcast net/minecraft/nbt/NbtCompound
/*     */     //   725: astore #11
/*     */     //   727: aload #11
/*     */     //   729: invokevirtual getKeys : ()Ljava/util/Set;
/*     */     //   732: invokestatic newArrayList : (Ljava/lang/Iterable;)Ljava/util/ArrayList;
/*     */     //   735: astore #12
/*     */     //   737: aload #12
/*     */     //   739: invokestatic sort : (Ljava/util/List;)V
/*     */     //   742: iload_2
/*     */     //   743: aload_0
/*     */     //   744: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   747: bipush #123
/*     */     //   749: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   752: pop
/*     */     //   753: aload_0
/*     */     //   754: invokevirtual length : ()I
/*     */     //   757: aload_0
/*     */     //   758: ldc_w '\\n'
/*     */     //   761: invokevirtual lastIndexOf : (Ljava/lang/String;)I
/*     */     //   764: isub
/*     */     //   765: iconst_2
/*     */     //   766: iload_2
/*     */     //   767: iconst_1
/*     */     //   768: iadd
/*     */     //   769: imul
/*     */     //   770: if_icmple -> 788
/*     */     //   773: aload_0
/*     */     //   774: bipush #10
/*     */     //   776: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   779: pop
/*     */     //   780: iload_2
/*     */     //   781: iconst_1
/*     */     //   782: iadd
/*     */     //   783: aload_0
/*     */     //   784: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   787: pop
/*     */     //   788: aload #12
/*     */     //   790: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   795: <illegal opcode> applyAsInt : ()Ljava/util/function/ToIntFunction;
/*     */     //   800: invokeinterface mapToInt : (Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;
/*     */     //   805: invokeinterface max : ()Ljava/util/OptionalInt;
/*     */     //   810: iconst_0
/*     */     //   811: invokevirtual orElse : (I)I
/*     */     //   814: istore #13
/*     */     //   816: ldc_w ' '
/*     */     //   819: iload #13
/*     */     //   821: invokestatic repeat : (Ljava/lang/String;I)Ljava/lang/String;
/*     */     //   824: astore #14
/*     */     //   826: iconst_0
/*     */     //   827: istore #15
/*     */     //   829: iload #15
/*     */     //   831: aload #12
/*     */     //   833: invokeinterface size : ()I
/*     */     //   838: if_icmpge -> 936
/*     */     //   841: iload #15
/*     */     //   843: ifeq -> 854
/*     */     //   846: aload_0
/*     */     //   847: ldc_w ',\\n'
/*     */     //   850: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   853: pop
/*     */     //   854: aload #12
/*     */     //   856: iload #15
/*     */     //   858: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   863: checkcast java/lang/String
/*     */     //   866: astore #16
/*     */     //   868: iload_2
/*     */     //   869: iconst_1
/*     */     //   870: iadd
/*     */     //   871: aload_0
/*     */     //   872: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   875: bipush #34
/*     */     //   877: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   880: aload #16
/*     */     //   882: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   885: bipush #34
/*     */     //   887: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   890: aload #14
/*     */     //   892: iconst_0
/*     */     //   893: aload #14
/*     */     //   895: invokevirtual length : ()I
/*     */     //   898: aload #16
/*     */     //   900: invokevirtual length : ()I
/*     */     //   903: isub
/*     */     //   904: invokevirtual append : (Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;
/*     */     //   907: ldc_w ': '
/*     */     //   910: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   913: pop
/*     */     //   914: aload_0
/*     */     //   915: aload #11
/*     */     //   917: aload #16
/*     */     //   919: invokevirtual get : (Ljava/lang/String;)Lnet/minecraft/nbt/NbtElement;
/*     */     //   922: iload_2
/*     */     //   923: iconst_1
/*     */     //   924: iadd
/*     */     //   925: iload_3
/*     */     //   926: invokestatic appendFormattedString : (Ljava/lang/StringBuilder;Lnet/minecraft/nbt/NbtElement;IZ)Ljava/lang/StringBuilder;
/*     */     //   929: pop
/*     */     //   930: iinc #15, 1
/*     */     //   933: goto -> 829
/*     */     //   936: aload #12
/*     */     //   938: invokeinterface isEmpty : ()Z
/*     */     //   943: ifne -> 953
/*     */     //   946: aload_0
/*     */     //   947: bipush #10
/*     */     //   949: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   952: pop
/*     */     //   953: iload_2
/*     */     //   954: aload_0
/*     */     //   955: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   958: bipush #125
/*     */     //   960: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   963: pop
/*     */     //   964: aload_0
/*     */     //   965: goto -> 1245
/*     */     //   968: aload #4
/*     */     //   970: checkcast net/minecraft/nbt/NbtLongArray
/*     */     //   973: astore #12
/*     */     //   975: aload #12
/*     */     //   977: invokevirtual getLongArray : ()[J
/*     */     //   980: astore #13
/*     */     //   982: lconst_0
/*     */     //   983: lstore #14
/*     */     //   985: aload #13
/*     */     //   987: astore #16
/*     */     //   989: aload #16
/*     */     //   991: arraylength
/*     */     //   992: istore #17
/*     */     //   994: iconst_0
/*     */     //   995: istore #18
/*     */     //   997: iload #18
/*     */     //   999: iload #17
/*     */     //   1001: if_icmpge -> 1049
/*     */     //   1004: aload #16
/*     */     //   1006: iload #18
/*     */     //   1008: laload
/*     */     //   1009: lstore #19
/*     */     //   1011: lload #14
/*     */     //   1013: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
/*     */     //   1016: ldc_w '%X'
/*     */     //   1019: iconst_1
/*     */     //   1020: anewarray java/lang/Object
/*     */     //   1023: dup
/*     */     //   1024: iconst_0
/*     */     //   1025: lload #19
/*     */     //   1027: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   1030: aastore
/*     */     //   1031: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   1034: invokevirtual length : ()I
/*     */     //   1037: i2l
/*     */     //   1038: invokestatic max : (JJ)J
/*     */     //   1041: lstore #14
/*     */     //   1043: iinc #18, 1
/*     */     //   1046: goto -> 997
/*     */     //   1049: aload #13
/*     */     //   1051: arraylength
/*     */     //   1052: i2l
/*     */     //   1053: lstore #16
/*     */     //   1055: iload_2
/*     */     //   1056: aload_0
/*     */     //   1057: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   1060: ldc_w 'long['
/*     */     //   1063: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1066: lload #16
/*     */     //   1068: invokevirtual append : (J)Ljava/lang/StringBuilder;
/*     */     //   1071: ldc_w '] {\\n'
/*     */     //   1074: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1077: pop
/*     */     //   1078: iload_3
/*     */     //   1079: ifeq -> 1209
/*     */     //   1082: iload_2
/*     */     //   1083: iconst_1
/*     */     //   1084: iadd
/*     */     //   1085: aload_0
/*     */     //   1086: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   1089: pop
/*     */     //   1090: iconst_0
/*     */     //   1091: istore #18
/*     */     //   1093: iload #18
/*     */     //   1095: aload #13
/*     */     //   1097: arraylength
/*     */     //   1098: if_icmpge -> 1206
/*     */     //   1101: iload #18
/*     */     //   1103: ifeq -> 1113
/*     */     //   1106: aload_0
/*     */     //   1107: bipush #44
/*     */     //   1109: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   1112: pop
/*     */     //   1113: iload #18
/*     */     //   1115: bipush #16
/*     */     //   1117: irem
/*     */     //   1118: ifne -> 1155
/*     */     //   1121: iload #18
/*     */     //   1123: bipush #16
/*     */     //   1125: idiv
/*     */     //   1126: ifle -> 1155
/*     */     //   1129: aload_0
/*     */     //   1130: bipush #10
/*     */     //   1132: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   1135: pop
/*     */     //   1136: iload #18
/*     */     //   1138: aload #13
/*     */     //   1140: arraylength
/*     */     //   1141: if_icmpge -> 1167
/*     */     //   1144: iload_2
/*     */     //   1145: iconst_1
/*     */     //   1146: iadd
/*     */     //   1147: aload_0
/*     */     //   1148: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   1151: pop
/*     */     //   1152: goto -> 1167
/*     */     //   1155: iload #18
/*     */     //   1157: ifeq -> 1167
/*     */     //   1160: aload_0
/*     */     //   1161: bipush #32
/*     */     //   1163: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   1166: pop
/*     */     //   1167: aload_0
/*     */     //   1168: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
/*     */     //   1171: lload #14
/*     */     //   1173: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   1178: iconst_1
/*     */     //   1179: anewarray java/lang/Object
/*     */     //   1182: dup
/*     */     //   1183: iconst_0
/*     */     //   1184: aload #13
/*     */     //   1186: iload #18
/*     */     //   1188: laload
/*     */     //   1189: invokestatic valueOf : (J)Ljava/lang/Long;
/*     */     //   1192: aastore
/*     */     //   1193: invokestatic format : (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   1196: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1199: pop
/*     */     //   1200: iinc #18, 1
/*     */     //   1203: goto -> 1093
/*     */     //   1206: goto -> 1223
/*     */     //   1209: iload_2
/*     */     //   1210: iconst_1
/*     */     //   1211: iadd
/*     */     //   1212: aload_0
/*     */     //   1213: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   1216: ldc_w ' // Skipped, supply withBinaryBlobs true'
/*     */     //   1219: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1222: pop
/*     */     //   1223: aload_0
/*     */     //   1224: bipush #10
/*     */     //   1226: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   1229: pop
/*     */     //   1230: iload_2
/*     */     //   1231: aload_0
/*     */     //   1232: invokestatic appendIndent : (ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
/*     */     //   1235: bipush #125
/*     */     //   1237: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   1240: pop
/*     */     //   1241: aload_0
/*     */     //   1242: goto -> 1245
/*     */     //   1245: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #263	-> 0
/*     */     //   #264	-> 74
/*     */     //   #265	-> 90
/*     */     //   #266	-> 101
/*     */     //   #267	-> 108
/*     */     //   #268	-> 115
/*     */     //   #269	-> 120
/*     */     //   #270	-> 143
/*     */     //   #271	-> 147
/*     */     //   #273	-> 155
/*     */     //   #274	-> 166
/*     */     //   #275	-> 171
/*     */     //   #278	-> 178
/*     */     //   #279	-> 194
/*     */     //   #280	-> 201
/*     */     //   #281	-> 209
/*     */     //   #283	-> 220
/*     */     //   #284	-> 225
/*     */     //   #287	-> 232
/*     */     //   #273	-> 265
/*     */     //   #290	-> 274
/*     */     //   #293	-> 288
/*     */     //   #294	-> 295
/*     */     //   #295	-> 306
/*     */     //   #297	-> 310
/*     */     //   #298	-> 317
/*     */     //   #299	-> 324
/*     */     //   #300	-> 353
/*     */     //   #301	-> 358
/*     */     //   #304	-> 365
/*     */     //   #305	-> 375
/*     */     //   #306	-> 380
/*     */     //   #309	-> 388
/*     */     //   #310	-> 396
/*     */     //   #304	-> 412
/*     */     //   #313	-> 418
/*     */     //   #314	-> 423
/*     */     //   #317	-> 430
/*     */     //   #318	-> 441
/*     */     //   #320	-> 445
/*     */     //   #321	-> 452
/*     */     //   #322	-> 459
/*     */     //   #324	-> 462
/*     */     //   #325	-> 488
/*     */     //   #324	-> 519
/*     */     //   #328	-> 525
/*     */     //   #329	-> 530
/*     */     //   #330	-> 553
/*     */     //   #331	-> 557
/*     */     //   #333	-> 565
/*     */     //   #334	-> 576
/*     */     //   #335	-> 581
/*     */     //   #338	-> 588
/*     */     //   #339	-> 604
/*     */     //   #340	-> 611
/*     */     //   #341	-> 619
/*     */     //   #343	-> 630
/*     */     //   #344	-> 635
/*     */     //   #347	-> 642
/*     */     //   #333	-> 675
/*     */     //   #350	-> 684
/*     */     //   #353	-> 698
/*     */     //   #354	-> 705
/*     */     //   #355	-> 716
/*     */     //   #357	-> 720
/*     */     //   #358	-> 727
/*     */     //   #359	-> 737
/*     */     //   #360	-> 742
/*     */     //   #361	-> 753
/*     */     //   #362	-> 773
/*     */     //   #363	-> 780
/*     */     //   #366	-> 788
/*     */     //   #367	-> 816
/*     */     //   #369	-> 826
/*     */     //   #370	-> 841
/*     */     //   #371	-> 846
/*     */     //   #374	-> 854
/*     */     //   #375	-> 868
/*     */     //   #376	-> 914
/*     */     //   #369	-> 930
/*     */     //   #379	-> 936
/*     */     //   #380	-> 946
/*     */     //   #383	-> 953
/*     */     //   #384	-> 964
/*     */     //   #386	-> 968
/*     */     //   #387	-> 975
/*     */     //   #388	-> 982
/*     */     //   #390	-> 985
/*     */     //   #391	-> 1011
/*     */     //   #390	-> 1043
/*     */     //   #394	-> 1049
/*     */     //   #395	-> 1055
/*     */     //   #396	-> 1078
/*     */     //   #397	-> 1082
/*     */     //   #399	-> 1090
/*     */     //   #400	-> 1101
/*     */     //   #401	-> 1106
/*     */     //   #404	-> 1113
/*     */     //   #405	-> 1129
/*     */     //   #406	-> 1136
/*     */     //   #407	-> 1144
/*     */     //   #409	-> 1155
/*     */     //   #410	-> 1160
/*     */     //   #413	-> 1167
/*     */     //   #399	-> 1200
/*     */     //   #416	-> 1209
/*     */     //   #419	-> 1223
/*     */     //   #420	-> 1230
/*     */     //   #421	-> 1241
/*     */     //   #263	-> 1245
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	1246	0	stringBuilder	Ljava/lang/StringBuilder;
/*     */     //   0	1246	1	nbt	Lnet/minecraft/nbt/NbtElement;
/*     */     //   0	1246	2	depth	I
/*     */     //   0	1246	3	withArrayContents	Z
/*     */     //   81	9	6	nbtPrimitive	Lnet/minecraft/nbt/NbtPrimitive;
/*     */     //   97	4	7	nbtEnd	Lnet/minecraft/nbt/NbtEnd;
/*     */     //   108	202	8	nbtByteArray	Lnet/minecraft/nbt/NbtByteArray;
/*     */     //   115	195	9	bs	[B
/*     */     //   120	190	10	i	I
/*     */     //   158	113	11	j	I
/*     */     //   317	128	9	nbtList	Lnet/minecraft/nbt/NbtList;
/*     */     //   324	121	10	i	I
/*     */     //   368	50	11	j	I
/*     */     //   452	268	10	nbtIntArray	Lnet/minecraft/nbt/NbtIntArray;
/*     */     //   459	261	11	is	[I
/*     */     //   462	258	12	k	I
/*     */     //   488	31	16	l	I
/*     */     //   530	190	13	m	I
/*     */     //   568	113	14	n	I
/*     */     //   727	241	11	nbtCompound	Lnet/minecraft/nbt/NbtCompound;
/*     */     //   737	231	12	list	Ljava/util/List;
/*     */     //   816	152	13	m	I
/*     */     //   826	142	14	string	Ljava/lang/String;
/*     */     //   829	107	15	o	I
/*     */     //   868	62	16	string2	Ljava/lang/String;
/*     */     //   975	270	12	nbtLongArray	Lnet/minecraft/nbt/NbtLongArray;
/*     */     //   982	263	13	ls	[J
/*     */     //   985	260	14	p	J
/*     */     //   1011	32	19	q	J
/*     */     //   1055	190	16	r	J
/*     */     //   1093	113	18	s	I
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   737	231	12	list	Ljava/util/List<Ljava/lang/String;>;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static StringBuilder appendIndent(int depth, StringBuilder stringBuilder) {
/* 428 */     int i = stringBuilder.lastIndexOf("\n") + 1;
/* 429 */     int j = stringBuilder.length() - i;
/*     */     
/* 431 */     for (int k = 0; k < 2 * depth - j; k++) {
/* 432 */       stringBuilder.append(' ');
/*     */     }
/*     */     
/* 435 */     return stringBuilder;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Text toPrettyPrintedText(NbtElement element) {
/* 444 */     return (new NbtTextFormatter("")).apply(element);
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
/*     */   public static String toNbtProviderString(NbtCompound compound) {
/* 461 */     return (new NbtOrderedStringFormatter()).apply(toNbtProviderFormat(compound));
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
/*     */   public static NbtCompound fromNbtProviderString(String string) throws CommandSyntaxException {
/* 476 */     return fromNbtProviderFormat(StringNbtReader.readCompound(string));
/*     */   }
/*     */   @VisibleForTesting
/*     */   static NbtCompound toNbtProviderFormat(NbtCompound compound) {
/*     */     NbtList nbtList;
/* 481 */     Optional<NbtList> optional = compound.getList("palettes");
/*     */     
/* 483 */     if (optional.isPresent()) {
/* 484 */       nbtList = ((NbtList)optional.get()).getListOrEmpty(0);
/*     */     } else {
/* 486 */       nbtList = compound.getListOrEmpty("palette");
/*     */     } 
/*     */     
/* 489 */     NbtList nbtList2 = (NbtList)nbtList.streamCompounds().map(NbtHelper::toNbtProviderFormattedPalette).map(NbtString::of).collect(Collectors.toCollection(NbtList::new));
/*     */ 
/*     */ 
/*     */     
/* 493 */     compound.put("palette", nbtList2);
/* 494 */     if (optional.isPresent()) {
/* 495 */       NbtList nbtList3 = new NbtList();
/* 496 */       ((NbtList)optional.get()).stream().flatMap(nbt -> nbt.asNbtList().stream()).forEach(nbt -> {
/*     */             NbtCompound nbtCompound = new NbtCompound();
/*     */             
/*     */             for (int i = 0; i < nbt.size(); i++) {
/*     */               nbtCompound.putString(nbtList.getString(i).orElseThrow(), toNbtProviderFormattedPalette(nbt.getCompound(i).orElseThrow()));
/*     */             }
/*     */             
/*     */             nbtList2.add(nbtCompound);
/*     */           });
/* 505 */       compound.put("palettes", nbtList3);
/*     */     } 
/*     */     
/* 508 */     Optional<NbtList> optional2 = compound.getList("entities");
/* 509 */     if (optional2.isPresent()) {
/*     */ 
/*     */ 
/*     */       
/* 513 */       NbtList nbtList1 = (NbtList)((NbtList)optional2.get()).streamCompounds().sorted(Comparator.comparing(nbt -> nbt.getList("pos"), Comparators.emptiesLast(ENTITY_POS_COMPARATOR))).collect(Collectors.toCollection(NbtList::new));
/* 514 */       compound.put("entities", nbtList1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 522 */     NbtList nbtList4 = (NbtList)compound.getList("blocks").stream().flatMap(NbtList::streamCompounds).sorted(Comparator.comparing(nbt -> nbt.getList("pos"), Comparators.emptiesLast(BLOCK_POS_COMPARATOR))).peek(nbt -> nbt.putString("state", nbtList.getString(nbt.getInt("state", 0)).orElseThrow())).collect(Collectors.toCollection(NbtList::new));
/* 523 */     compound.put("data", nbtList4);
/* 524 */     compound.remove("blocks");
/* 525 */     return compound;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   static NbtCompound fromNbtProviderFormat(NbtCompound compound) {
/* 530 */     NbtList nbtList = compound.getListOrEmpty("palette");
/*     */ 
/*     */     
/* 533 */     Map<String, NbtElement> map = (Map<String, NbtElement>)nbtList.stream().flatMap(nbt -> nbt.asString().stream()).collect(ImmutableMap.toImmutableMap(Function.identity(), NbtHelper::fromNbtProviderFormattedPalette));
/* 534 */     Optional<NbtList> optional = compound.getList("palettes");
/* 535 */     if (optional.isPresent()) {
/* 536 */       compound.put("palettes", (NbtElement)((NbtList)optional.get()).streamCompounds()
/*     */ 
/*     */ 
/*     */           
/* 540 */           .map(nbt -> (NbtList)map.keySet().stream().map(()).map(NbtHelper::fromNbtProviderFormattedPalette).collect(Collectors.toCollection(NbtList::new)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 547 */           .collect(Collectors.toCollection(NbtList::new)));
/*     */       
/* 549 */       compound.remove("palette");
/*     */     } else {
/* 551 */       compound.put("palette", (NbtElement)map.values().stream().collect(Collectors.toCollection(NbtList::new)));
/*     */     } 
/*     */     
/* 554 */     Optional<NbtList> optional2 = compound.getList("data");
/* 555 */     if (optional2.isPresent()) {
/* 556 */       Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 557 */       object2IntOpenHashMap.defaultReturnValue(-1);
/*     */       
/* 559 */       for (int i = 0; i < nbtList.size(); i++) {
/* 560 */         object2IntOpenHashMap.put(nbtList.getString(i).orElseThrow(), i);
/*     */       }
/*     */       
/* 563 */       NbtList nbtList2 = optional2.get();
/*     */       
/* 565 */       for (int j = 0; j < nbtList2.size(); j++) {
/* 566 */         NbtCompound nbtCompound = nbtList2.getCompound(j).orElseThrow();
/* 567 */         String string = nbtCompound.getString("state").orElseThrow();
/* 568 */         int k = object2IntOpenHashMap.getInt(string);
/* 569 */         if (k == -1) {
/* 570 */           throw new IllegalStateException("Entry " + string + " missing from palette");
/*     */         }
/*     */         
/* 573 */         nbtCompound.putInt("state", k);
/*     */       } 
/*     */       
/* 576 */       compound.put("blocks", nbtList2);
/* 577 */       compound.remove("data");
/*     */     } 
/*     */     
/* 580 */     return compound;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   static String toNbtProviderFormattedPalette(NbtCompound compound) {
/* 585 */     StringBuilder stringBuilder = new StringBuilder(compound.getString("Name").orElseThrow());
/* 586 */     compound.getCompound("Properties").ifPresent(properties -> {
/*     */           String string = properties.entrySet().stream().sorted(Map.Entry.comparingByKey()).map(()).collect(Collectors.joining(","));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           stringBuilder.append('{').append(string).append('}');
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 597 */     return stringBuilder.toString();
/*     */   }
/*     */   @VisibleForTesting
/*     */   static NbtCompound fromNbtProviderFormattedPalette(String string) {
/*     */     String string2;
/* 602 */     NbtCompound nbtCompound = new NbtCompound();
/* 603 */     int i = string.indexOf('{');
/*     */     
/* 605 */     if (i >= 0) {
/* 606 */       string2 = string.substring(0, i);
/* 607 */       NbtCompound nbtCompound2 = new NbtCompound();
/* 608 */       if (i + 2 <= string.length()) {
/* 609 */         String string3 = string.substring(i + 1, string.indexOf('}', i));
/* 610 */         COMMA_SPLITTER.split(string3).forEach(property -> {
/*     */               List<String> list = COLON_SPLITTER.splitToList(property);
/*     */               if (list.size() == 2) {
/*     */                 nbtCompound.putString(list.get(0), list.get(1));
/*     */               } else {
/*     */                 LOGGER.error("Something went wrong parsing: '{}' -- incorrect gamedata!", string);
/*     */               } 
/*     */             });
/* 618 */         nbtCompound.put("Properties", nbtCompound2);
/*     */       } 
/*     */     } else {
/* 621 */       string2 = string;
/*     */     } 
/*     */     
/* 624 */     nbtCompound.putString("Name", string2);
/* 625 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   public static NbtCompound putDataVersion(NbtCompound nbt) {
/* 629 */     int i = SharedConstants.getGameVersion().dataVersion().id();
/* 630 */     return putDataVersion(nbt, i);
/*     */   }
/*     */   
/*     */   public static NbtCompound putDataVersion(NbtCompound nbt, int dataVersion) {
/* 634 */     nbt.putInt("DataVersion", dataVersion);
/* 635 */     return nbt;
/*     */   }
/*     */   
/*     */   public static void writeDataVersion(WriteView view) {
/* 639 */     int i = SharedConstants.getGameVersion().dataVersion().id();
/* 640 */     writeDataVersion(view, i);
/*     */   }
/*     */   
/*     */   public static void writeDataVersion(WriteView view, int dataVersion) {
/* 644 */     view.putInt("DataVersion", dataVersion);
/*     */   }
/*     */   
/*     */   public static int getDataVersion(NbtCompound nbt, int fallback) {
/* 648 */     return nbt.getInt("DataVersion", fallback);
/*     */   }
/*     */   
/*     */   public static int getDataVersion(Dynamic<?> dynamic, int fallback) {
/* 652 */     return dynamic.get("DataVersion").asInt(fallback);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
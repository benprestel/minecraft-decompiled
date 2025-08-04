/*      */ package net.minecraft.network;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Maps;
/*      */ import com.google.gson.Gson;
/*      */ import com.google.gson.JsonElement;
/*      */ import com.mojang.datafixers.util.Either;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.DataResult;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.mojang.serialization.JsonOps;
/*      */ import io.netty.buffer.ByteBuf;
/*      */ import io.netty.buffer.ByteBufAllocator;
/*      */ import io.netty.buffer.ByteBufInputStream;
/*      */ import io.netty.buffer.ByteBufOutputStream;
/*      */ import io.netty.handler.codec.DecoderException;
/*      */ import io.netty.handler.codec.EncoderException;
/*      */ import io.netty.util.ByteProcessor;
/*      */ import io.netty.util.ReferenceCounted;
/*      */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*      */ import it.unimi.dsi.fastutil.ints.IntList;
/*      */ import java.io.DataInput;
/*      */ import java.io.DataOutput;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.ByteOrder;
/*      */ import java.nio.channels.FileChannel;
/*      */ import java.nio.channels.GatheringByteChannel;
/*      */ import java.nio.channels.ScatteringByteChannel;
/*      */ import java.nio.charset.Charset;
/*      */ import java.security.PublicKey;
/*      */ import java.time.Instant;
/*      */ import java.util.Arrays;
/*      */ import java.util.BitSet;
/*      */ import java.util.Collection;
/*      */ import java.util.Date;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Optional;
/*      */ import java.util.UUID;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.IntFunction;
/*      */ import java.util.function.ToIntFunction;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.nbt.NbtElement;
/*      */ import net.minecraft.nbt.NbtEnd;
/*      */ import net.minecraft.nbt.NbtIo;
/*      */ import net.minecraft.nbt.NbtSizeTracker;
/*      */ import net.minecraft.network.codec.PacketDecoder;
/*      */ import net.minecraft.network.codec.PacketEncoder;
/*      */ import net.minecraft.network.encoding.StringEncoding;
/*      */ import net.minecraft.network.encoding.VarInts;
/*      */ import net.minecraft.network.encoding.VarLongs;
/*      */ import net.minecraft.network.encryption.NetworkEncryptionException;
/*      */ import net.minecraft.network.encryption.NetworkEncryptionUtils;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.LenientJsonParser;
/*      */ import net.minecraft.util.hit.BlockHitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.GlobalPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.world.World;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PacketByteBuf
/*      */   extends ByteBuf
/*      */ {
/*      */   public static final int MAX_READ_NBT_SIZE = 2097152;
/*      */   private final ByteBuf parent;
/*      */   public static final short DEFAULT_MAX_STRING_LENGTH = 32767;
/*      */   public static final int MAX_TEXT_LENGTH = 262144;
/*      */   private static final int field_39381 = 256;
/*      */   private static final int field_39382 = 256;
/*      */   private static final int field_39383 = 512;
/*      */   private static final Gson GSON = new Gson();
/*      */   
/*      */   public PacketByteBuf(ByteBuf parent) {
/*  219 */     this.parent = parent;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public <T> T decode(DynamicOps<NbtElement> ops, Codec<T> codec) {
/*  233 */     return decode(ops, codec, NbtSizeTracker.ofUnlimitedBytes());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public <T> T decode(DynamicOps<NbtElement> ops, Codec<T> codec, NbtSizeTracker sizeTracker) {
/*  247 */     NbtElement nbtElement = readNbt(sizeTracker);
/*  248 */     return (T)codec.parse(ops, nbtElement).getOrThrow(error -> new DecoderException("Failed to decode: " + error + " " + String.valueOf(nbtElement)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public <T> PacketByteBuf encode(DynamicOps<NbtElement> ops, Codec<T> codec, T value) {
/*  261 */     NbtElement nbtElement = (NbtElement)codec.encodeStart(ops, value).getOrThrow(error -> new EncoderException("Failed to encode: " + error + " " + String.valueOf(object)));
/*  262 */     writeNbt(nbtElement);
/*  263 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> T decodeAsJson(Codec<T> codec) {
/*  276 */     JsonElement jsonElement = LenientJsonParser.parse(readString());
/*  277 */     DataResult<T> dataResult = codec.parse((DynamicOps)JsonOps.INSTANCE, jsonElement);
/*  278 */     return (T)dataResult.getOrThrow(error -> new DecoderException("Failed to decode JSON: " + error));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> void encodeAsJson(Codec<T> codec, T value) {
/*  290 */     DataResult<JsonElement> dataResult = codec.encodeStart((DynamicOps)JsonOps.INSTANCE, value);
/*  291 */     writeString(GSON.toJson((JsonElement)dataResult.getOrThrow(error -> new EncoderException("Failed to encode: " + error + " " + String.valueOf(object)))));
/*      */   }
/*      */   
/*      */   public static <T> IntFunction<T> getMaxValidator(IntFunction<T> applier, int max) {
/*  295 */     return value -> {
/*      */         if (value > i) {
/*      */           throw new DecoderException("Value " + value + " is larger than limit " + i);
/*      */         }
/*      */         return intFunction.apply(value);
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T, C extends Collection<T>> C readCollection(IntFunction<C> collectionFactory, PacketDecoder<? super PacketByteBuf, T> reader) {
/*  318 */     int i = readVarInt();
/*  319 */     Collection<Object> collection = (Collection)collectionFactory.apply(i);
/*      */     
/*  321 */     for (int j = 0; j < i; j++) {
/*  322 */       collection.add(reader.decode(this));
/*      */     }
/*      */     
/*  325 */     return (C)collection;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> void writeCollection(Collection<T> collection, PacketEncoder<? super PacketByteBuf, T> writer) {
/*  339 */     writeVarInt(collection.size());
/*      */     
/*  341 */     for (T object : collection) {
/*  342 */       writer.encode(this, object);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> List<T> readList(PacketDecoder<? super PacketByteBuf, T> reader) {
/*  354 */     return readCollection(Lists::newArrayListWithCapacity, reader);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IntList readIntList() {
/*  371 */     int i = readVarInt();
/*  372 */     IntArrayList intArrayList = new IntArrayList();
/*      */     
/*  374 */     for (int j = 0; j < i; j++) {
/*  375 */       intArrayList.add(readVarInt());
/*      */     }
/*      */     
/*  378 */     return (IntList)intArrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeIntList(IntList list) {
/*  393 */     writeVarInt(list.size());
/*  394 */     list.forEach(this::writeVarInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K, V, M extends Map<K, V>> M readMap(IntFunction<M> mapFactory, PacketDecoder<? super PacketByteBuf, K> keyReader, PacketDecoder<? super PacketByteBuf, V> valueReader) {
/*  414 */     int i = readVarInt();
/*  415 */     Map<K, V> map = (Map)mapFactory.apply(i);
/*      */     
/*  417 */     for (int j = 0; j < i; j++) {
/*  418 */       K object = (K)keyReader.decode(this);
/*  419 */       V object2 = (V)valueReader.decode(this);
/*  420 */       map.put(object, object2);
/*      */     } 
/*      */     
/*  423 */     return (M)map;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K, V> Map<K, V> readMap(PacketDecoder<? super PacketByteBuf, K> keyReader, PacketDecoder<? super PacketByteBuf, V> valueReader) {
/*  435 */     return readMap(Maps::newHashMapWithExpectedSize, keyReader, valueReader);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <K, V> void writeMap(Map<K, V> map, PacketEncoder<? super PacketByteBuf, K> keyWriter, PacketEncoder<? super PacketByteBuf, V> valueWriter) {
/*  450 */     writeVarInt(map.size());
/*  451 */     map.forEach((key, value) -> {
/*      */           packetEncoder.encode(this, key);
/*      */           packetEncoder2.encode(this, value);
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void forEachInCollection(Consumer<PacketByteBuf> consumer) {
/*  467 */     int i = readVarInt();
/*      */     
/*  469 */     for (int j = 0; j < i; j++) {
/*  470 */       consumer.accept(this);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <E extends Enum<E>> void writeEnumSet(EnumSet<E> enumSet, Class<E> type) {
/*  483 */     Enum[] arrayOfEnum = (Enum[])type.getEnumConstants();
/*  484 */     BitSet bitSet = new BitSet(arrayOfEnum.length);
/*      */     
/*  486 */     for (int i = 0; i < arrayOfEnum.length; i++) {
/*  487 */       bitSet.set(i, enumSet.contains(arrayOfEnum[i]));
/*      */     }
/*      */     
/*  490 */     writeBitSet(bitSet, arrayOfEnum.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <E extends Enum<E>> EnumSet<E> readEnumSet(Class<E> type) {
/*  502 */     Enum[] arrayOfEnum = (Enum[])type.getEnumConstants();
/*  503 */     BitSet bitSet = readBitSet(arrayOfEnum.length);
/*  504 */     EnumSet<E> enumSet = EnumSet.noneOf(type);
/*      */     
/*  506 */     for (int i = 0; i < arrayOfEnum.length; i++) {
/*  507 */       if (bitSet.get(i)) {
/*  508 */         enumSet.add((E)arrayOfEnum[i]);
/*      */       }
/*      */     } 
/*      */     
/*  512 */     return enumSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> void writeOptional(Optional<T> value, PacketEncoder<? super PacketByteBuf, T> writer) {
/*  523 */     if (value.isPresent()) {
/*  524 */       writeBoolean(true);
/*  525 */       writer.encode(this, value.get());
/*      */     } else {
/*  527 */       writeBoolean(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> Optional<T> readOptional(PacketDecoder<? super PacketByteBuf, T> reader) {
/*  540 */     return readBoolean() ? Optional.of((T)reader.decode(this)) : Optional.empty();
/*      */   }
/*      */   
/*      */   public <L, R> void writeEither(Either<L, R> either, PacketEncoder<? super PacketByteBuf, L> leftEncoder, PacketEncoder<? super PacketByteBuf, R> rightEncoder) {
/*  544 */     either.ifLeft(object -> {
/*      */           writeBoolean(true);
/*      */           packetEncoder.encode(this, object);
/*  547 */         }).ifRight(object -> {
/*      */           writeBoolean(false);
/*      */           packetEncoder.encode(this, object);
/*      */         });
/*      */   }
/*      */   
/*      */   public <L, R> Either<L, R> readEither(PacketDecoder<? super PacketByteBuf, L> leftDecoder, PacketDecoder<? super PacketByteBuf, R> rightDecoder) {
/*  554 */     return readBoolean() ? Either.left(leftDecoder.decode(this)) : Either.right(rightDecoder.decode(this));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T readNullable(PacketDecoder<? super PacketByteBuf, T> reader) {
/*  567 */     return readNullable(this, reader);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static <T, B extends ByteBuf> T readNullable(B buf, PacketDecoder<? super B, T> reader) {
/*  572 */     return (T)(buf.readBoolean() ? reader.decode(buf) : null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> void writeNullable(@Nullable T value, PacketEncoder<? super PacketByteBuf, T> writer) {
/*  583 */     writeNullable(this, value, writer);
/*      */   }
/*      */   
/*      */   public static <T, B extends ByteBuf> void writeNullable(B buf, @Nullable T value, PacketEncoder<? super B, T> writer) {
/*  587 */     if (value != null) {
/*  588 */       buf.writeBoolean(true);
/*  589 */       writer.encode(buf, value);
/*      */     } else {
/*  591 */       buf.writeBoolean(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] readByteArray() {
/*  605 */     return readByteArray(this);
/*      */   }
/*      */   
/*      */   public static byte[] readByteArray(ByteBuf buf) {
/*  609 */     return readByteArray(buf, buf.readableBytes());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeByteArray(byte[] array) {
/*  622 */     writeByteArray(this, array);
/*  623 */     return this;
/*      */   }
/*      */   
/*      */   public static void writeByteArray(ByteBuf buf, byte[] array) {
/*  627 */     VarInts.write(buf, array.length);
/*  628 */     buf.writeBytes(array);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public byte[] readByteArray(int maxSize) {
/*  645 */     return readByteArray(this, maxSize);
/*      */   }
/*      */   
/*      */   public static byte[] readByteArray(ByteBuf buf, int maxSize) {
/*  649 */     int i = VarInts.read(buf);
/*  650 */     if (i > maxSize) {
/*  651 */       throw new DecoderException("ByteArray with size " + i + " is bigger than allowed " + maxSize);
/*      */     }
/*  653 */     byte[] bs = new byte[i];
/*  654 */     buf.readBytes(bs);
/*  655 */     return bs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeIntArray(int[] array) {
/*  673 */     writeVarInt(array.length);
/*      */     
/*  675 */     for (int i : array) {
/*  676 */       writeVarInt(i);
/*      */     }
/*      */     
/*  679 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] readIntArray() {
/*  695 */     return readIntArray(readableBytes());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] readIntArray(int maxSize) {
/*  714 */     int i = readVarInt();
/*  715 */     if (i > maxSize) {
/*  716 */       throw new DecoderException("VarIntArray with size " + i + " is bigger than allowed " + maxSize);
/*      */     }
/*  718 */     int[] is = new int[i];
/*      */     
/*  720 */     for (int j = 0; j < is.length; j++) {
/*  721 */       is[j] = readVarInt();
/*      */     }
/*      */     
/*  724 */     return is;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeLongArray(long[] values) {
/*  737 */     writeLongArray(this, values);
/*  738 */     return this;
/*      */   }
/*      */   
/*      */   public static void writeLongArray(ByteBuf buf, long[] values) {
/*  742 */     VarInts.write(buf, values.length);
/*  743 */     writeFixedLengthLongArray(buf, values);
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeFixedLengthLongArray(long[] values) {
/*  747 */     writeFixedLengthLongArray(this, values);
/*  748 */     return this;
/*      */   }
/*      */   
/*      */   public static void writeFixedLengthLongArray(ByteBuf buf, long[] values) {
/*  752 */     for (long l : values) {
/*  753 */       buf.writeLong(l);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long[] readLongArray() {
/*  768 */     return readLongArray(this);
/*      */   }
/*      */   
/*      */   public long[] readFixedLengthLongArray(long[] values) {
/*  772 */     return readFixedLengthLongArray(this, values);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long[] readLongArray(ByteBuf buf) {
/*  791 */     int i = VarInts.read(buf);
/*  792 */     int j = buf.readableBytes() / 8;
/*  793 */     if (i > j) {
/*  794 */       throw new DecoderException("LongArray with size " + i + " is bigger than allowed " + j);
/*      */     }
/*  796 */     return readFixedLengthLongArray(buf, new long[i]);
/*      */   }
/*      */ 
/*      */   
/*      */   public static long[] readFixedLengthLongArray(ByteBuf buf, long[] values) {
/*  801 */     for (int i = 0; i < values.length; i++) {
/*  802 */       values[i] = buf.readLong();
/*      */     }
/*      */     
/*  805 */     return values;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BlockPos readBlockPos() {
/*  816 */     return readBlockPos(this);
/*      */   }
/*      */   
/*      */   public static BlockPos readBlockPos(ByteBuf buf) {
/*  820 */     return BlockPos.fromLong(buf.readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeBlockPos(BlockPos pos) {
/*  833 */     writeBlockPos(this, pos);
/*  834 */     return this;
/*      */   }
/*      */   
/*      */   public static void writeBlockPos(ByteBuf buf, BlockPos pos) {
/*  838 */     buf.writeLong(pos.asLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ChunkPos readChunkPos() {
/*  849 */     return new ChunkPos(readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeChunkPos(ChunkPos pos) {
/*  862 */     writeLong(pos.toLong());
/*  863 */     return this;
/*      */   }
/*      */   
/*      */   public static ChunkPos readChunkPos(ByteBuf buf) {
/*  867 */     return new ChunkPos(buf.readLong());
/*      */   }
/*      */   
/*      */   public static void writeChunkPos(ByteBuf buf, ChunkPos pos) {
/*  871 */     buf.writeLong(pos.toLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ChunkSectionPos readChunkSectionPos() {
/*  882 */     return ChunkSectionPos.from(readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeChunkSectionPos(ChunkSectionPos pos) {
/*  895 */     writeLong(pos.asLong());
/*  896 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public GlobalPos readGlobalPos() {
/*  908 */     RegistryKey<World> registryKey = readRegistryKey(RegistryKeys.WORLD);
/*  909 */     BlockPos blockPos = readBlockPos();
/*  910 */     return GlobalPos.create(registryKey, blockPos);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeGlobalPos(GlobalPos pos) {
/*  921 */     writeRegistryKey(pos.dimension());
/*  922 */     writeBlockPos(pos.pos());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f readVector3f() {
/*  932 */     return readVector3f(this);
/*      */   }
/*      */   
/*      */   public static Vector3f readVector3f(ByteBuf buf) {
/*  936 */     return new Vector3f(buf.readFloat(), buf.readFloat(), buf.readFloat());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeVector3f(Vector3f vector3f) {
/*  946 */     writeVector3f(this, vector3f);
/*      */   }
/*      */   
/*      */   public static void writeVector3f(ByteBuf buf, Vector3f vector) {
/*  950 */     buf.writeFloat(vector.x());
/*  951 */     buf.writeFloat(vector.y());
/*  952 */     buf.writeFloat(vector.z());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternionf readQuaternionf() {
/*  962 */     return readQuaternionf(this);
/*      */   }
/*      */   
/*      */   public static Quaternionf readQuaternionf(ByteBuf buf) {
/*  966 */     return new Quaternionf(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeQuaternionf(Quaternionf quaternionf) {
/*  976 */     writeQuaternionf(this, quaternionf);
/*      */   }
/*      */   
/*      */   public static void writeQuaternionf(ByteBuf buf, Quaternionf quaternion) {
/*  980 */     buf.writeFloat(quaternion.x);
/*  981 */     buf.writeFloat(quaternion.y);
/*  982 */     buf.writeFloat(quaternion.z);
/*  983 */     buf.writeFloat(quaternion.w);
/*      */   }
/*      */   
/*      */   public static Vec3d readVec3d(ByteBuf buf) {
/*  987 */     return new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d readVec3d() {
/*  997 */     return readVec3d(this);
/*      */   }
/*      */   
/*      */   public static void writeVec3d(ByteBuf buf, Vec3d vec) {
/* 1001 */     buf.writeDouble(vec.getX());
/* 1002 */     buf.writeDouble(vec.getY());
/* 1003 */     buf.writeDouble(vec.getZ());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeVec3d(Vec3d vec) {
/* 1013 */     writeVec3d(this, vec);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends Enum<T>> T readEnumConstant(Class<T> enumClass) {
/* 1026 */     return (T)((Enum[])enumClass.getEnumConstants())[readVarInt()];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeEnumConstant(Enum<?> instance) {
/* 1039 */     return writeVarInt(instance.ordinal());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> T decode(IntFunction<T> idToValue) {
/* 1051 */     int i = readVarInt();
/* 1052 */     return idToValue.apply(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> PacketByteBuf encode(ToIntFunction<T> valueToId, T value) {
/* 1064 */     int i = valueToId.applyAsInt(value);
/* 1065 */     return writeVarInt(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int readVarInt() {
/* 1075 */     return VarInts.read(this.parent);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long readVarLong() {
/* 1085 */     return VarLongs.read(this.parent);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeUuid(UUID uuid) {
/* 1098 */     writeUuid(this, uuid);
/* 1099 */     return this;
/*      */   }
/*      */   
/*      */   public static void writeUuid(ByteBuf buf, UUID uuid) {
/* 1103 */     buf.writeLong(uuid.getMostSignificantBits());
/* 1104 */     buf.writeLong(uuid.getLeastSignificantBits());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UUID readUuid() {
/* 1115 */     return readUuid(this);
/*      */   }
/*      */   
/*      */   public static UUID readUuid(ByteBuf buf) {
/* 1119 */     return new UUID(buf.readLong(), buf.readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeVarInt(int value) {
/* 1136 */     VarInts.write(this.parent, value);
/* 1137 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeVarLong(long value) {
/* 1153 */     VarLongs.write(this.parent, value);
/* 1154 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeNbt(@Nullable NbtElement nbt) {
/* 1169 */     writeNbt(this, nbt);
/* 1170 */     return this;
/*      */   }
/*      */   public static void writeNbt(ByteBuf buf, @Nullable NbtElement nbt) {
/*      */     NbtEnd nbtEnd;
/* 1174 */     if (nbt == null) {
/* 1175 */       nbtEnd = NbtEnd.INSTANCE;
/*      */     }
/*      */     
/*      */     try {
/* 1179 */       NbtIo.writeForPacket((NbtElement)nbtEnd, (DataOutput)new ByteBufOutputStream(buf));
/* 1180 */     } catch (IOException iOException) {
/* 1181 */       throw new EncoderException(iOException);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public NbtCompound readNbt() {
/* 1203 */     return readNbt(this);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static NbtCompound readNbt(ByteBuf buf) {
/* 1208 */     NbtElement nbtElement = readNbt(buf, NbtSizeTracker.of(2097152L));
/* 1209 */     if (nbtElement == null || nbtElement instanceof NbtCompound)
/*      */     {
/*      */       
/* 1212 */       return (NbtCompound)nbtElement; } 
/*      */     throw new DecoderException("Not a compound tag: " + String.valueOf(nbtElement));
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static NbtElement readNbt(ByteBuf buf, NbtSizeTracker sizeTracker) {
/*      */     try {
/* 1219 */       NbtElement nbtElement = NbtIo.read((DataInput)new ByteBufInputStream(buf), sizeTracker);
/* 1220 */       return (nbtElement.getType() == 0) ? null : nbtElement;
/* 1221 */     } catch (IOException iOException) {
/* 1222 */       throw new EncoderException(iOException);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public NbtElement readNbt(NbtSizeTracker sizeTracker) {
/* 1240 */     return readNbt(this, sizeTracker);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String readString() {
/* 1256 */     return readString(32767);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String readString(int maxLength) {
/* 1273 */     return StringEncoding.decode(this.parent, maxLength);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeString(String string) {
/* 1291 */     return writeString(string, 32767);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeString(String string, int maxLength) {
/* 1309 */     StringEncoding.encode(this.parent, string, maxLength);
/* 1310 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Identifier readIdentifier() {
/* 1324 */     return Identifier.of(readString(32767));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeIdentifier(Identifier id) {
/* 1340 */     writeString(id.toString());
/* 1341 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> RegistryKey<T> readRegistryKey(RegistryKey<? extends Registry<T>> registryRef) {
/* 1354 */     Identifier identifier = readIdentifier();
/* 1355 */     return RegistryKey.of(registryRef, identifier);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeRegistryKey(RegistryKey<?> key) {
/* 1365 */     writeIdentifier(key.getValue());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> RegistryKey<? extends Registry<T>> readRegistryRefKey() {
/* 1381 */     Identifier identifier = readIdentifier();
/* 1382 */     return RegistryKey.ofRegistry(identifier);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Date readDate() {
/* 1393 */     return new Date(readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writeDate(Date date) {
/* 1406 */     writeLong(date.getTime());
/* 1407 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Instant readInstant() {
/* 1418 */     return Instant.ofEpochMilli(readLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeInstant(Instant instant) {
/* 1428 */     writeLong(instant.toEpochMilli());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PublicKey readPublicKey() {
/*      */     try {
/* 1441 */       return NetworkEncryptionUtils.decodeEncodedRsaPublicKey(readByteArray(512));
/* 1442 */     } catch (NetworkEncryptionException networkEncryptionException) {
/* 1443 */       throw new DecoderException("Malformed public key bytes", networkEncryptionException);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PacketByteBuf writePublicKey(PublicKey publicKey) {
/* 1455 */     writeByteArray(publicKey.getEncoded());
/* 1456 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BlockHitResult readBlockHitResult() {
/* 1468 */     BlockPos blockPos = readBlockPos();
/* 1469 */     Direction direction = readEnumConstant(Direction.class);
/* 1470 */     float f = readFloat();
/* 1471 */     float g = readFloat();
/* 1472 */     float h = readFloat();
/* 1473 */     boolean bl = readBoolean();
/* 1474 */     boolean bl2 = readBoolean();
/* 1475 */     return new BlockHitResult(new Vec3d(blockPos.getX() + f, blockPos.getY() + g, blockPos.getZ() + h), direction, blockPos, bl, bl2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeBlockHitResult(BlockHitResult hitResult) {
/* 1488 */     BlockPos blockPos = hitResult.getBlockPos();
/* 1489 */     writeBlockPos(blockPos);
/* 1490 */     writeEnumConstant((Enum<?>)hitResult.getSide());
/* 1491 */     Vec3d vec3d = hitResult.getPos();
/* 1492 */     writeFloat((float)(vec3d.x - blockPos.getX()));
/* 1493 */     writeFloat((float)(vec3d.y - blockPos.getY()));
/* 1494 */     writeFloat((float)(vec3d.z - blockPos.getZ()));
/* 1495 */     writeBoolean(hitResult.isInsideBlock());
/* 1496 */     writeBoolean(hitResult.isAgainstWorldBorder());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BitSet readBitSet() {
/* 1506 */     return BitSet.valueOf(readLongArray());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeBitSet(BitSet bitSet) {
/* 1517 */     writeLongArray(bitSet.toLongArray());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BitSet readBitSet(int size) {
/* 1529 */     byte[] bs = new byte[MathHelper.ceilDiv(size, 8)];
/* 1530 */     readBytes(bs);
/* 1531 */     return BitSet.valueOf(bs);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeBitSet(BitSet bitSet, int size) {
/* 1545 */     if (bitSet.length() > size) {
/* 1546 */       throw new EncoderException("BitSet is larger than expected size (" + bitSet.length() + ">" + size + ")");
/*      */     }
/* 1548 */     byte[] bs = bitSet.toByteArray();
/* 1549 */     writeBytes(Arrays.copyOf(bs, MathHelper.ceilDiv(size, 8)));
/*      */   }
/*      */ 
/*      */   
/*      */   public static int readSyncId(ByteBuf buf) {
/* 1554 */     return VarInts.read(buf);
/*      */   }
/*      */   
/*      */   public int readSyncId() {
/* 1558 */     return readSyncId(this.parent);
/*      */   }
/*      */   
/*      */   public static void writeSyncId(ByteBuf buf, int syncId) {
/* 1562 */     VarInts.write(buf, syncId);
/*      */   }
/*      */   
/*      */   public void writeSyncId(int syncId) {
/* 1566 */     writeSyncId(this.parent, syncId);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isContiguous() {
/* 1571 */     return this.parent.isContiguous();
/*      */   }
/*      */ 
/*      */   
/*      */   public int maxFastWritableBytes() {
/* 1576 */     return this.parent.maxFastWritableBytes();
/*      */   }
/*      */ 
/*      */   
/*      */   public int capacity() {
/* 1581 */     return this.parent.capacity();
/*      */   }
/*      */   
/*      */   public PacketByteBuf capacity(int i) {
/* 1585 */     this.parent.capacity(i);
/* 1586 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int maxCapacity() {
/* 1591 */     return this.parent.maxCapacity();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBufAllocator alloc() {
/* 1596 */     return this.parent.alloc();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteOrder order() {
/* 1601 */     return this.parent.order();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf order(ByteOrder byteOrder) {
/* 1606 */     return this.parent.order(byteOrder);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf unwrap() {
/* 1611 */     return this.parent;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isDirect() {
/* 1616 */     return this.parent.isDirect();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isReadOnly() {
/* 1621 */     return this.parent.isReadOnly();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf asReadOnly() {
/* 1626 */     return this.parent.asReadOnly();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readerIndex() {
/* 1631 */     return this.parent.readerIndex();
/*      */   }
/*      */   
/*      */   public PacketByteBuf readerIndex(int i) {
/* 1635 */     this.parent.readerIndex(i);
/* 1636 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int writerIndex() {
/* 1641 */     return this.parent.writerIndex();
/*      */   }
/*      */   
/*      */   public PacketByteBuf writerIndex(int i) {
/* 1645 */     this.parent.writerIndex(i);
/* 1646 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setIndex(int i, int j) {
/* 1650 */     this.parent.setIndex(i, j);
/* 1651 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int readableBytes() {
/* 1656 */     return this.parent.readableBytes();
/*      */   }
/*      */ 
/*      */   
/*      */   public int writableBytes() {
/* 1661 */     return this.parent.writableBytes();
/*      */   }
/*      */ 
/*      */   
/*      */   public int maxWritableBytes() {
/* 1666 */     return this.parent.maxWritableBytes();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isReadable() {
/* 1671 */     return this.parent.isReadable();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isReadable(int size) {
/* 1676 */     return this.parent.isReadable(size);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isWritable() {
/* 1681 */     return this.parent.isWritable();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isWritable(int size) {
/* 1686 */     return this.parent.isWritable(size);
/*      */   }
/*      */   
/*      */   public PacketByteBuf clear() {
/* 1690 */     this.parent.clear();
/* 1691 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf markReaderIndex() {
/* 1695 */     this.parent.markReaderIndex();
/* 1696 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf resetReaderIndex() {
/* 1700 */     this.parent.resetReaderIndex();
/* 1701 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf markWriterIndex() {
/* 1705 */     this.parent.markWriterIndex();
/* 1706 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf resetWriterIndex() {
/* 1710 */     this.parent.resetWriterIndex();
/* 1711 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf discardReadBytes() {
/* 1715 */     this.parent.discardReadBytes();
/* 1716 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf discardSomeReadBytes() {
/* 1720 */     this.parent.discardSomeReadBytes();
/* 1721 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf ensureWritable(int i) {
/* 1725 */     this.parent.ensureWritable(i);
/* 1726 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int ensureWritable(int minBytes, boolean force) {
/* 1731 */     return this.parent.ensureWritable(minBytes, force);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getBoolean(int index) {
/* 1736 */     return this.parent.getBoolean(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getByte(int index) {
/* 1741 */     return this.parent.getByte(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public short getUnsignedByte(int index) {
/* 1746 */     return this.parent.getUnsignedByte(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public short getShort(int index) {
/* 1751 */     return this.parent.getShort(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public short getShortLE(int index) {
/* 1756 */     return this.parent.getShortLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getUnsignedShort(int index) {
/* 1761 */     return this.parent.getUnsignedShort(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getUnsignedShortLE(int index) {
/* 1766 */     return this.parent.getUnsignedShortLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMedium(int index) {
/* 1771 */     return this.parent.getMedium(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMediumLE(int index) {
/* 1776 */     return this.parent.getMediumLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getUnsignedMedium(int index) {
/* 1781 */     return this.parent.getUnsignedMedium(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getUnsignedMediumLE(int index) {
/* 1786 */     return this.parent.getUnsignedMediumLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getInt(int index) {
/* 1791 */     return this.parent.getInt(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getIntLE(int index) {
/* 1796 */     return this.parent.getIntLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public long getUnsignedInt(int index) {
/* 1801 */     return this.parent.getUnsignedInt(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public long getUnsignedIntLE(int index) {
/* 1806 */     return this.parent.getUnsignedIntLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public long getLong(int index) {
/* 1811 */     return this.parent.getLong(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public long getLongLE(int index) {
/* 1816 */     return this.parent.getLongLE(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public char getChar(int index) {
/* 1821 */     return this.parent.getChar(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getFloat(int index) {
/* 1826 */     return this.parent.getFloat(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public double getDouble(int index) {
/* 1831 */     return this.parent.getDouble(index);
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, ByteBuf byteBuf) {
/* 1835 */     this.parent.getBytes(i, byteBuf);
/* 1836 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, ByteBuf byteBuf, int j) {
/* 1840 */     this.parent.getBytes(i, byteBuf, j);
/* 1841 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, ByteBuf byteBuf, int j, int k) {
/* 1845 */     this.parent.getBytes(i, byteBuf, j, k);
/* 1846 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, byte[] bs) {
/* 1850 */     this.parent.getBytes(i, bs);
/* 1851 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, byte[] bs, int j, int k) {
/* 1855 */     this.parent.getBytes(i, bs, j, k);
/* 1856 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, ByteBuffer byteBuffer) {
/* 1860 */     this.parent.getBytes(i, byteBuffer);
/* 1861 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf getBytes(int i, OutputStream outputStream, int j) throws IOException {
/* 1865 */     this.parent.getBytes(i, outputStream, j);
/* 1866 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBytes(int index, GatheringByteChannel channel, int length) throws IOException {
/* 1871 */     return this.parent.getBytes(index, channel, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBytes(int index, FileChannel channel, long pos, int length) throws IOException {
/* 1876 */     return this.parent.getBytes(index, channel, pos, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public CharSequence getCharSequence(int index, int length, Charset charset) {
/* 1881 */     return this.parent.getCharSequence(index, length, charset);
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBoolean(int i, boolean bl) {
/* 1885 */     this.parent.setBoolean(i, bl);
/* 1886 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setByte(int i, int j) {
/* 1890 */     this.parent.setByte(i, j);
/* 1891 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setShort(int i, int j) {
/* 1895 */     this.parent.setShort(i, j);
/* 1896 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setShortLE(int i, int j) {
/* 1900 */     this.parent.setShortLE(i, j);
/* 1901 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setMedium(int i, int j) {
/* 1905 */     this.parent.setMedium(i, j);
/* 1906 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setMediumLE(int i, int j) {
/* 1910 */     this.parent.setMediumLE(i, j);
/* 1911 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setInt(int i, int j) {
/* 1915 */     this.parent.setInt(i, j);
/* 1916 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setIntLE(int i, int j) {
/* 1920 */     this.parent.setIntLE(i, j);
/* 1921 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setLong(int i, long l) {
/* 1925 */     this.parent.setLong(i, l);
/* 1926 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setLongLE(int i, long l) {
/* 1930 */     this.parent.setLongLE(i, l);
/* 1931 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setChar(int i, int j) {
/* 1935 */     this.parent.setChar(i, j);
/* 1936 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setFloat(int i, float f) {
/* 1940 */     this.parent.setFloat(i, f);
/* 1941 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setDouble(int i, double d) {
/* 1945 */     this.parent.setDouble(i, d);
/* 1946 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, ByteBuf byteBuf) {
/* 1950 */     this.parent.setBytes(i, byteBuf);
/* 1951 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, ByteBuf byteBuf, int j) {
/* 1955 */     this.parent.setBytes(i, byteBuf, j);
/* 1956 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, ByteBuf byteBuf, int j, int k) {
/* 1960 */     this.parent.setBytes(i, byteBuf, j, k);
/* 1961 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, byte[] bs) {
/* 1965 */     this.parent.setBytes(i, bs);
/* 1966 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, byte[] bs, int j, int k) {
/* 1970 */     this.parent.setBytes(i, bs, j, k);
/* 1971 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf setBytes(int i, ByteBuffer byteBuffer) {
/* 1975 */     this.parent.setBytes(i, byteBuffer);
/* 1976 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int setBytes(int index, InputStream stream, int length) throws IOException {
/* 1981 */     return this.parent.setBytes(index, stream, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public int setBytes(int index, ScatteringByteChannel channel, int length) throws IOException {
/* 1986 */     return this.parent.setBytes(index, channel, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public int setBytes(int index, FileChannel channel, long pos, int length) throws IOException {
/* 1991 */     return this.parent.setBytes(index, channel, pos, length);
/*      */   }
/*      */   
/*      */   public PacketByteBuf setZero(int i, int j) {
/* 1995 */     this.parent.setZero(i, j);
/* 1996 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int setCharSequence(int index, CharSequence sequence, Charset charset) {
/* 2001 */     return this.parent.setCharSequence(index, sequence, charset);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean readBoolean() {
/* 2006 */     return this.parent.readBoolean();
/*      */   }
/*      */ 
/*      */   
/*      */   public byte readByte() {
/* 2011 */     return this.parent.readByte();
/*      */   }
/*      */ 
/*      */   
/*      */   public short readUnsignedByte() {
/* 2016 */     return this.parent.readUnsignedByte();
/*      */   }
/*      */ 
/*      */   
/*      */   public short readShort() {
/* 2021 */     return this.parent.readShort();
/*      */   }
/*      */ 
/*      */   
/*      */   public short readShortLE() {
/* 2026 */     return this.parent.readShortLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readUnsignedShort() {
/* 2031 */     return this.parent.readUnsignedShort();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readUnsignedShortLE() {
/* 2036 */     return this.parent.readUnsignedShortLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readMedium() {
/* 2041 */     return this.parent.readMedium();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readMediumLE() {
/* 2046 */     return this.parent.readMediumLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readUnsignedMedium() {
/* 2051 */     return this.parent.readUnsignedMedium();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readUnsignedMediumLE() {
/* 2056 */     return this.parent.readUnsignedMediumLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readInt() {
/* 2061 */     return this.parent.readInt();
/*      */   }
/*      */ 
/*      */   
/*      */   public int readIntLE() {
/* 2066 */     return this.parent.readIntLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public long readUnsignedInt() {
/* 2071 */     return this.parent.readUnsignedInt();
/*      */   }
/*      */ 
/*      */   
/*      */   public long readUnsignedIntLE() {
/* 2076 */     return this.parent.readUnsignedIntLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public long readLong() {
/* 2081 */     return this.parent.readLong();
/*      */   }
/*      */ 
/*      */   
/*      */   public long readLongLE() {
/* 2086 */     return this.parent.readLongLE();
/*      */   }
/*      */ 
/*      */   
/*      */   public char readChar() {
/* 2091 */     return this.parent.readChar();
/*      */   }
/*      */ 
/*      */   
/*      */   public float readFloat() {
/* 2096 */     return this.parent.readFloat();
/*      */   }
/*      */ 
/*      */   
/*      */   public double readDouble() {
/* 2101 */     return this.parent.readDouble();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf readBytes(int length) {
/* 2106 */     return this.parent.readBytes(length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf readSlice(int length) {
/* 2111 */     return this.parent.readSlice(length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf readRetainedSlice(int length) {
/* 2116 */     return this.parent.readRetainedSlice(length);
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(ByteBuf byteBuf) {
/* 2120 */     this.parent.readBytes(byteBuf);
/* 2121 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(ByteBuf byteBuf, int i) {
/* 2125 */     this.parent.readBytes(byteBuf, i);
/* 2126 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(ByteBuf byteBuf, int i, int j) {
/* 2130 */     this.parent.readBytes(byteBuf, i, j);
/* 2131 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(byte[] bs) {
/* 2135 */     this.parent.readBytes(bs);
/* 2136 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(byte[] bs, int i, int j) {
/* 2140 */     this.parent.readBytes(bs, i, j);
/* 2141 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(ByteBuffer byteBuffer) {
/* 2145 */     this.parent.readBytes(byteBuffer);
/* 2146 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf readBytes(OutputStream outputStream, int i) throws IOException {
/* 2150 */     this.parent.readBytes(outputStream, i);
/* 2151 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int readBytes(GatheringByteChannel channel, int length) throws IOException {
/* 2156 */     return this.parent.readBytes(channel, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public CharSequence readCharSequence(int length, Charset charset) {
/* 2161 */     return this.parent.readCharSequence(length, charset);
/*      */   }
/*      */ 
/*      */   
/*      */   public int readBytes(FileChannel channel, long pos, int length) throws IOException {
/* 2166 */     return this.parent.readBytes(channel, pos, length);
/*      */   }
/*      */   
/*      */   public PacketByteBuf skipBytes(int i) {
/* 2170 */     this.parent.skipBytes(i);
/* 2171 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBoolean(boolean bl) {
/* 2175 */     this.parent.writeBoolean(bl);
/* 2176 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeByte(int i) {
/* 2180 */     this.parent.writeByte(i);
/* 2181 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeShort(int i) {
/* 2185 */     this.parent.writeShort(i);
/* 2186 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeShortLE(int i) {
/* 2190 */     this.parent.writeShortLE(i);
/* 2191 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeMedium(int i) {
/* 2195 */     this.parent.writeMedium(i);
/* 2196 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeMediumLE(int i) {
/* 2200 */     this.parent.writeMediumLE(i);
/* 2201 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeInt(int i) {
/* 2205 */     this.parent.writeInt(i);
/* 2206 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeIntLE(int i) {
/* 2210 */     this.parent.writeIntLE(i);
/* 2211 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeLong(long l) {
/* 2215 */     this.parent.writeLong(l);
/* 2216 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeLongLE(long l) {
/* 2220 */     this.parent.writeLongLE(l);
/* 2221 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeChar(int i) {
/* 2225 */     this.parent.writeChar(i);
/* 2226 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeFloat(float f) {
/* 2230 */     this.parent.writeFloat(f);
/* 2231 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeDouble(double d) {
/* 2235 */     this.parent.writeDouble(d);
/* 2236 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(ByteBuf byteBuf) {
/* 2240 */     this.parent.writeBytes(byteBuf);
/* 2241 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(ByteBuf byteBuf, int i) {
/* 2245 */     this.parent.writeBytes(byteBuf, i);
/* 2246 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(ByteBuf byteBuf, int i, int j) {
/* 2250 */     this.parent.writeBytes(byteBuf, i, j);
/* 2251 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(byte[] bs) {
/* 2255 */     this.parent.writeBytes(bs);
/* 2256 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(byte[] bs, int i, int j) {
/* 2260 */     this.parent.writeBytes(bs, i, j);
/* 2261 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeBytes(ByteBuffer byteBuffer) {
/* 2265 */     this.parent.writeBytes(byteBuffer);
/* 2266 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int writeBytes(InputStream stream, int length) throws IOException {
/* 2271 */     return this.parent.writeBytes(stream, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public int writeBytes(ScatteringByteChannel channel, int length) throws IOException {
/* 2276 */     return this.parent.writeBytes(channel, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public int writeBytes(FileChannel channel, long pos, int length) throws IOException {
/* 2281 */     return this.parent.writeBytes(channel, pos, length);
/*      */   }
/*      */   
/*      */   public PacketByteBuf writeZero(int i) {
/* 2285 */     this.parent.writeZero(i);
/* 2286 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int writeCharSequence(CharSequence sequence, Charset charset) {
/* 2291 */     return this.parent.writeCharSequence(sequence, charset);
/*      */   }
/*      */ 
/*      */   
/*      */   public int indexOf(int from, int to, byte value) {
/* 2296 */     return this.parent.indexOf(from, to, value);
/*      */   }
/*      */ 
/*      */   
/*      */   public int bytesBefore(byte value) {
/* 2301 */     return this.parent.bytesBefore(value);
/*      */   }
/*      */ 
/*      */   
/*      */   public int bytesBefore(int length, byte value) {
/* 2306 */     return this.parent.bytesBefore(length, value);
/*      */   }
/*      */ 
/*      */   
/*      */   public int bytesBefore(int index, int length, byte value) {
/* 2311 */     return this.parent.bytesBefore(index, length, value);
/*      */   }
/*      */ 
/*      */   
/*      */   public int forEachByte(ByteProcessor byteProcessor) {
/* 2316 */     return this.parent.forEachByte(byteProcessor);
/*      */   }
/*      */ 
/*      */   
/*      */   public int forEachByte(int index, int length, ByteProcessor byteProcessor) {
/* 2321 */     return this.parent.forEachByte(index, length, byteProcessor);
/*      */   }
/*      */ 
/*      */   
/*      */   public int forEachByteDesc(ByteProcessor byteProcessor) {
/* 2326 */     return this.parent.forEachByteDesc(byteProcessor);
/*      */   }
/*      */ 
/*      */   
/*      */   public int forEachByteDesc(int index, int length, ByteProcessor byteProcessor) {
/* 2331 */     return this.parent.forEachByteDesc(index, length, byteProcessor);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf copy() {
/* 2336 */     return this.parent.copy();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf copy(int index, int length) {
/* 2341 */     return this.parent.copy(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf slice() {
/* 2346 */     return this.parent.slice();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf retainedSlice() {
/* 2351 */     return this.parent.retainedSlice();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf slice(int index, int length) {
/* 2356 */     return this.parent.slice(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf retainedSlice(int index, int length) {
/* 2361 */     return this.parent.retainedSlice(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf duplicate() {
/* 2366 */     return this.parent.duplicate();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuf retainedDuplicate() {
/* 2371 */     return this.parent.retainedDuplicate();
/*      */   }
/*      */ 
/*      */   
/*      */   public int nioBufferCount() {
/* 2376 */     return this.parent.nioBufferCount();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuffer nioBuffer() {
/* 2381 */     return this.parent.nioBuffer();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuffer nioBuffer(int index, int length) {
/* 2386 */     return this.parent.nioBuffer(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuffer internalNioBuffer(int index, int length) {
/* 2391 */     return this.parent.internalNioBuffer(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuffer[] nioBuffers() {
/* 2396 */     return this.parent.nioBuffers();
/*      */   }
/*      */ 
/*      */   
/*      */   public ByteBuffer[] nioBuffers(int index, int length) {
/* 2401 */     return this.parent.nioBuffers(index, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasArray() {
/* 2406 */     return this.parent.hasArray();
/*      */   }
/*      */ 
/*      */   
/*      */   public byte[] array() {
/* 2411 */     return this.parent.array();
/*      */   }
/*      */ 
/*      */   
/*      */   public int arrayOffset() {
/* 2416 */     return this.parent.arrayOffset();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasMemoryAddress() {
/* 2421 */     return this.parent.hasMemoryAddress();
/*      */   }
/*      */ 
/*      */   
/*      */   public long memoryAddress() {
/* 2426 */     return this.parent.memoryAddress();
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString(Charset charset) {
/* 2431 */     return this.parent.toString(charset);
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString(int index, int length, Charset charset) {
/* 2436 */     return this.parent.toString(index, length, charset);
/*      */   }
/*      */ 
/*      */   
/*      */   public int hashCode() {
/* 2441 */     return this.parent.hashCode();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean equals(Object o) {
/* 2446 */     return this.parent.equals(o);
/*      */   }
/*      */ 
/*      */   
/*      */   public int compareTo(ByteBuf byteBuf) {
/* 2451 */     return this.parent.compareTo(byteBuf);
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString() {
/* 2456 */     return this.parent.toString();
/*      */   }
/*      */   
/*      */   public PacketByteBuf retain(int i) {
/* 2460 */     this.parent.retain(i);
/* 2461 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf retain() {
/* 2465 */     this.parent.retain();
/* 2466 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf touch() {
/* 2470 */     this.parent.touch();
/* 2471 */     return this;
/*      */   }
/*      */   
/*      */   public PacketByteBuf touch(Object object) {
/* 2475 */     this.parent.touch(object);
/* 2476 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public int refCnt() {
/* 2481 */     return this.parent.refCnt();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean release() {
/* 2486 */     return this.parent.release();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean release(int decrement) {
/* 2491 */     return this.parent.release(decrement);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\PacketByteBuf.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
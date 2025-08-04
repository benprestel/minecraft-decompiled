/*     */ package net.minecraft.network.codec;
/*     */ 
/*     */ import com.google.common.collect.Multimap;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonSyntaxException;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.properties.Property;
/*     */ import com.mojang.authlib.properties.PropertyMap;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.handler.codec.DecoderException;
/*     */ import io.netty.handler.codec.EncoderException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtEnd;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.encoding.StringEncoding;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.network.encoding.VarLongs;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.LenientJsonParser;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface PacketCodecs
/*     */ {
/*     */   public static final int field_49674 = 65536;
/*     */   
/* 259 */   public static final PacketCodec<ByteBuf, Boolean> BOOLEAN = new PacketCodec<ByteBuf, Boolean>() { public Boolean decode(ByteBuf byteBuf) { return Boolean.valueOf(byteBuf.readBoolean()); } public void encode(ByteBuf byteBuf, Boolean boolean_) { byteBuf.writeBoolean(boolean_.booleanValue()); } }; public static final PacketCodec<ByteBuf, Byte> BYTE = new PacketCodec<ByteBuf, Byte>() { public Byte decode(ByteBuf byteBuf) { return Byte.valueOf(byteBuf.readByte()); } public void encode(ByteBuf byteBuf, Byte byte_) { byteBuf.writeByte(byte_.byteValue()); } }; public static final PacketCodec<ByteBuf, Float> DEGREES = BYTE.xmap(MathHelper::unpackDegrees, MathHelper::packDegrees); public static final PacketCodec<ByteBuf, Short> SHORT = new PacketCodec<ByteBuf, Short>() { public Short decode(ByteBuf byteBuf) { return Short.valueOf(byteBuf.readShort()); } public void encode(ByteBuf byteBuf, Short short_) { byteBuf.writeShort(short_.shortValue()); } }; public static final PacketCodec<ByteBuf, Integer> UNSIGNED_SHORT = new PacketCodec<ByteBuf, Integer>() { public Integer decode(ByteBuf byteBuf) { return Integer.valueOf(byteBuf.readUnsignedShort()); } public void encode(ByteBuf byteBuf, Integer integer) { byteBuf.writeShort(integer.intValue()); } }; public static final PacketCodec<ByteBuf, Integer> INTEGER = new PacketCodec<ByteBuf, Integer>() { public Integer decode(ByteBuf byteBuf) { return Integer.valueOf(byteBuf.readInt()); } public void encode(ByteBuf byteBuf, Integer integer) { byteBuf.writeInt(integer.intValue()); } }; public static final PacketCodec<ByteBuf, Integer> VAR_INT = new PacketCodec<ByteBuf, Integer>() { public Integer decode(ByteBuf byteBuf) { return Integer.valueOf(VarInts.read(byteBuf)); } public void encode(ByteBuf byteBuf, Integer integer) { VarInts.write(byteBuf, integer.intValue()); } }; public static final PacketCodec<ByteBuf, Long> LONG = new PacketCodec<ByteBuf, Long>() { public Long decode(ByteBuf byteBuf) { return Long.valueOf(byteBuf.readLong()); } public void encode(ByteBuf byteBuf, Long long_) { byteBuf.writeLong(long_.longValue()); } }; public static final PacketCodec<ByteBuf, OptionalInt> OPTIONAL_INT; public static final PacketCodec<ByteBuf, Long> VAR_LONG = new PacketCodec<ByteBuf, Long>() { public Long decode(ByteBuf byteBuf) { return Long.valueOf(VarLongs.read(byteBuf)); } public void encode(ByteBuf byteBuf, Long long_) { VarLongs.write(byteBuf, long_.longValue()); } }; public static final PacketCodec<ByteBuf, Float> FLOAT = new PacketCodec<ByteBuf, Float>() { public Float decode(ByteBuf byteBuf) { return Float.valueOf(byteBuf.readFloat()); } public void encode(ByteBuf byteBuf, Float float_) { byteBuf.writeFloat(float_.floatValue()); } }; public static final PacketCodec<ByteBuf, Double> DOUBLE = new PacketCodec<ByteBuf, Double>() { public Double decode(ByteBuf byteBuf) { return Double.valueOf(byteBuf.readDouble()); } public void encode(ByteBuf byteBuf, Double double_) { byteBuf.writeDouble(double_.doubleValue()); } }; public static final PacketCodec<ByteBuf, byte[]> BYTE_ARRAY = new PacketCodec<ByteBuf, byte[]>() { public byte[] decode(ByteBuf buf) { return PacketByteBuf.readByteArray(buf); } public void encode(ByteBuf buf, byte[] value) { PacketByteBuf.writeByteArray(buf, value); } }; public static final PacketCodec<ByteBuf, long[]> LONG_ARRAY = new PacketCodec<ByteBuf, long[]>() { public long[] decode(ByteBuf buf) { return PacketByteBuf.readLongArray(buf); } public void encode(ByteBuf buf, long[] values) { PacketByteBuf.writeLongArray(buf, values); } }; public static final PacketCodec<ByteBuf, String> STRING = string(32767); public static final PacketCodec<ByteBuf, NbtElement> NBT_ELEMENT = nbt(() -> NbtSizeTracker.of(2097152L)); public static final PacketCodec<ByteBuf, NbtElement> UNLIMITED_NBT_ELEMENT = nbt(NbtSizeTracker::ofUnlimitedBytes); static { OPTIONAL_INT = VAR_INT.xmap(value -> (value.intValue() == 0) ? OptionalInt.empty() : OptionalInt.of(value.intValue() - 1), value -> Integer.valueOf(value.isPresent() ? (value.getAsInt() + 1) : 0)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 275 */   public static final PacketCodec<ByteBuf, NbtCompound> NBT_COMPOUND = nbtCompound(() -> NbtSizeTracker.of(2097152L)); public static final PacketCodec<ByteBuf, NbtCompound> UNLIMITED_NBT_COMPOUND = nbtCompound(NbtSizeTracker::ofUnlimitedBytes); public static final PacketCodec<ByteBuf, Optional<NbtCompound>> OPTIONAL_NBT = new PacketCodec<ByteBuf, Optional<NbtCompound>>()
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public Optional<NbtCompound> decode(ByteBuf byteBuf)
/*     */       {
/* 294 */         return Optional.ofNullable(PacketByteBuf.readNbt(byteBuf));
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Optional<NbtCompound> optional) {
/* 298 */         PacketByteBuf.writeNbt(byteBuf, (NbtElement)optional.orElse(null));
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final PacketCodec<ByteBuf, Vector3f> VECTOR_3F = new PacketCodec<ByteBuf, Vector3f>()
/*     */     {
/*     */       public Vector3f decode(ByteBuf byteBuf) {
/* 309 */         return PacketByteBuf.readVector3f(byteBuf);
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Vector3f vector3f) {
/* 313 */         PacketByteBuf.writeVector3f(byteBuf, vector3f);
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final PacketCodec<ByteBuf, Quaternionf> QUATERNION_F = new PacketCodec<ByteBuf, Quaternionf>()
/*     */     {
/*     */       public Quaternionf decode(ByteBuf byteBuf) {
/* 324 */         return PacketByteBuf.readQuaternionf(byteBuf);
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Quaternionf quaternionf) {
/* 328 */         PacketByteBuf.writeQuaternionf(byteBuf, quaternionf);
/*     */       }
/*     */     };
/*     */   
/*     */   public static final PacketCodec<ByteBuf, Integer> SYNC_ID = new PacketCodec<ByteBuf, Integer>() { public Integer decode(ByteBuf byteBuf) {
/* 333 */         return Integer.valueOf(PacketByteBuf.readSyncId(byteBuf));
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Integer integer) {
/* 337 */         PacketByteBuf.writeSyncId(byteBuf, integer.intValue());
/*     */       } }
/*     */   ;
/*     */   public static final PacketCodec<ByteBuf, PropertyMap> PROPERTY_MAP = new PacketCodec<ByteBuf, PropertyMap>() {
/*     */       private static final int NAME_MAX_LENGTH = 64;
/*     */       private static final int VALUE_MAX_LENGTH = 32767;
/*     */       private static final int SIGNATURE_MAX_LENGTH = 1024;
/*     */       private static final int MAP_MAX_SIZE = 16;
/*     */       
/*     */       public PropertyMap decode(ByteBuf byteBuf) {
/* 347 */         int i = PacketCodecs.readCollectionSize(byteBuf, 16);
/* 348 */         PropertyMap propertyMap = new PropertyMap();
/*     */         
/* 350 */         for (int j = 0; j < i; j++) {
/* 351 */           String string = StringEncoding.decode(byteBuf, 64);
/* 352 */           String string2 = StringEncoding.decode(byteBuf, 32767);
/* 353 */           String string3 = (String)PacketByteBuf.readNullable(byteBuf, bufx -> StringEncoding.decode(bufx, 1024));
/* 354 */           Property property = new Property(string, string2, string3);
/* 355 */           propertyMap.put(property.name(), property);
/*     */         } 
/*     */         
/* 358 */         return propertyMap;
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, PropertyMap propertyMap) {
/* 362 */         PacketCodecs.writeCollectionSize(byteBuf, propertyMap.size(), 16);
/*     */         
/* 364 */         for (Property property : propertyMap.values()) {
/* 365 */           StringEncoding.encode(byteBuf, property.name(), 64);
/* 366 */           StringEncoding.encode(byteBuf, property.value(), 32767);
/* 367 */           PacketByteBuf.writeNullable(byteBuf, property.signature(), (bufx, signature) -> StringEncoding.encode(bufx, signature, 1024));
/*     */         } 
/*     */       }
/*     */     };
/*     */   
/*     */   public static final PacketCodec<ByteBuf, GameProfile> GAME_PROFILE = new PacketCodec<ByteBuf, GameProfile>() { public GameProfile decode(ByteBuf byteBuf) {
/* 373 */         UUID uUID = Uuids.PACKET_CODEC.decode(byteBuf);
/* 374 */         String string = StringEncoding.decode(byteBuf, 16);
/* 375 */         GameProfile gameProfile = new GameProfile(uUID, string);
/* 376 */         gameProfile.getProperties().putAll((Multimap)PacketCodecs.PROPERTY_MAP.decode(byteBuf));
/* 377 */         return gameProfile;
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, GameProfile gameProfile) {
/* 381 */         Uuids.PACKET_CODEC.encode(byteBuf, gameProfile.getId());
/* 382 */         StringEncoding.encode(byteBuf, gameProfile.getName(), 16);
/* 383 */         PacketCodecs.PROPERTY_MAP.encode(byteBuf, gameProfile.getProperties());
/*     */       } }
/*     */   ;
/*     */   
/*     */   public static final PacketCodec<ByteBuf, Integer> RGB = new PacketCodec<ByteBuf, Integer>() { public Integer decode(ByteBuf byteBuf) {
/* 388 */         return Integer.valueOf(ColorHelper.getArgb(byteBuf.readByte() & 0xFF, byteBuf.readByte() & 0xFF, byteBuf.readByte() & 0xFF));
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Integer integer) {
/* 392 */         byteBuf.writeByte(ColorHelper.getRed(integer.intValue()));
/* 393 */         byteBuf.writeByte(ColorHelper.getGreen(integer.intValue()));
/* 394 */         byteBuf.writeByte(ColorHelper.getBlue(integer.intValue()));
/*     */       } }
/*     */   ;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static PacketCodec<ByteBuf, byte[]> byteArray(int maxLength) {
/* 406 */     return new PacketCodec<ByteBuf, byte[]>(maxLength) {
/*     */         public byte[] decode(ByteBuf buf) {
/* 408 */           return PacketByteBuf.readByteArray(buf, this.field_54514);
/*     */         }
/*     */         
/*     */         public void encode(ByteBuf buf, byte[] value) {
/* 412 */           if (value.length > this.field_54514) {
/* 413 */             throw new EncoderException("ByteArray with size " + value.length + " is bigger than allowed " + this.field_54514);
/*     */           }
/* 415 */           PacketByteBuf.writeByteArray(buf, value);
/*     */         }
/*     */       };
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
/*     */   static PacketCodec<ByteBuf, String> string(int maxLength) {
/* 429 */     return new PacketCodec<ByteBuf, String>(maxLength) {
/*     */         public String decode(ByteBuf byteBuf) {
/* 431 */           return StringEncoding.decode(byteBuf, this.field_57069);
/*     */         }
/*     */         
/*     */         public void encode(ByteBuf byteBuf, String string) {
/* 435 */           StringEncoding.encode(byteBuf, string, this.field_57069);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static PacketCodec<ByteBuf, Optional<NbtElement>> nbtElement(Supplier<NbtSizeTracker> sizeTrackerSupplier) {
/* 441 */     return new PacketCodec<ByteBuf, Optional<NbtElement>>(sizeTrackerSupplier) {
/*     */         public Optional<NbtElement> decode(ByteBuf byteBuf) {
/* 443 */           return Optional.ofNullable(PacketByteBuf.readNbt(byteBuf, this.field_57070.get()));
/*     */         }
/*     */         
/*     */         public void encode(ByteBuf byteBuf, Optional<NbtElement> optional) {
/* 447 */           PacketByteBuf.writeNbt(byteBuf, optional.orElse(null));
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static PacketCodec<ByteBuf, NbtElement> nbt(Supplier<NbtSizeTracker> sizeTracker) {
/* 460 */     return new PacketCodec<ByteBuf, NbtElement>(sizeTracker) {
/*     */         public NbtElement decode(ByteBuf byteBuf) {
/* 462 */           NbtElement nbtElement = PacketByteBuf.readNbt(byteBuf, this.field_61048.get());
/* 463 */           if (nbtElement == null) {
/* 464 */             throw new DecoderException("Expected non-null compound tag");
/*     */           }
/* 466 */           return nbtElement;
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(ByteBuf byteBuf, NbtElement nbtElement) {
/* 471 */           if (nbtElement == NbtEnd.INSTANCE) {
/* 472 */             throw new EncoderException("Expected non-null compound tag");
/*     */           }
/* 474 */           PacketByteBuf.writeNbt(byteBuf, nbtElement);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   static PacketCodec<ByteBuf, NbtCompound> nbtCompound(Supplier<NbtSizeTracker> sizeTracker) {
/* 481 */     return nbt(sizeTracker).xmap(nbt -> {
/*     */           if (nbt instanceof NbtCompound) {
/*     */             return (NbtCompound)nbt;
/*     */           }
/*     */           throw new DecoderException("Not a compound tag: " + String.valueOf(nbt));
/*     */         }nbt -> nbt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> PacketCodec<ByteBuf, T> unlimitedCodec(Codec<T> codec) {
/* 496 */     return codec(codec, NbtSizeTracker::ofUnlimitedBytes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> PacketCodec<ByteBuf, T> codec(Codec<T> codec) {
/* 506 */     return codec(codec, () -> NbtSizeTracker.of(2097152L));
/*     */   }
/*     */   
/*     */   static <T, B extends ByteBuf, V> PacketCodec.ResultFunction<B, T, V> fromCodec(DynamicOps<T> ops, Codec<V> codec) {
/* 510 */     return codec -> new PacketCodec<B, V>(codec, codec2, dynamicOps) {
/*     */         public V decode(B byteBuf) {
/* 512 */           T object = this.field_60516.decode(byteBuf);
/* 513 */           return (V)this.field_60517.parse(this.field_60518, object).getOrThrow(error -> new DecoderException("Failed to decode: " + error + " " + String.valueOf(object)));
/*     */         }
/*     */         
/*     */         public void encode(B byteBuf, V object) {
/* 517 */           T object2 = (T)this.field_60517.encodeStart(this.field_60518, object).getOrThrow(error -> new EncoderException("Failed to encode: " + error + " " + String.valueOf(object)));
/* 518 */           this.field_60516.encode(byteBuf, object2);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <T> PacketCodec<ByteBuf, T> codec(Codec<T> codec, Supplier<NbtSizeTracker> sizeTracker) {
/* 524 */     return nbt(sizeTracker).collect(fromCodec((DynamicOps<NbtElement>)NbtOps.INSTANCE, codec));
/*     */   }
/*     */   
/*     */   static <T> PacketCodec<RegistryByteBuf, T> unlimitedRegistryCodec(Codec<T> codec) {
/* 528 */     return registryCodec(codec, NbtSizeTracker::ofUnlimitedBytes);
/*     */   }
/*     */   
/*     */   static <T> PacketCodec<RegistryByteBuf, T> registryCodec(Codec<T> codec) {
/* 532 */     return registryCodec(codec, () -> NbtSizeTracker.of(2097152L));
/*     */   }
/*     */   
/*     */   static <T> PacketCodec<RegistryByteBuf, T> registryCodec(Codec<T> codec, Supplier<NbtSizeTracker> sizeTracker) {
/* 536 */     PacketCodec<ByteBuf, NbtElement> packetCodec = nbt(sizeTracker);
/* 537 */     return new PacketCodec<RegistryByteBuf, T>(packetCodec, codec) {
/*     */         public T decode(RegistryByteBuf registryByteBuf) {
/* 539 */           NbtElement nbtElement = this.field_60519.decode(registryByteBuf);
/* 540 */           RegistryOps<NbtElement> registryOps = registryByteBuf.getRegistryManager().getOps((DynamicOps)NbtOps.INSTANCE);
/* 541 */           return (T)this.field_60520.parse((DynamicOps)registryOps, nbtElement).getOrThrow(error -> new DecoderException("Failed to decode: " + error + " " + String.valueOf(nbtElement)));
/*     */         }
/*     */         
/*     */         public void encode(RegistryByteBuf registryByteBuf, T object) {
/* 545 */           RegistryOps<NbtElement> registryOps = registryByteBuf.getRegistryManager().getOps((DynamicOps)NbtOps.INSTANCE);
/* 546 */           NbtElement nbtElement = (NbtElement)this.field_60520.encodeStart((DynamicOps)registryOps, object).getOrThrow(error -> new EncoderException("Failed to encode: " + error + " " + String.valueOf(object)));
/* 547 */           this.field_60519.encode(registryByteBuf, nbtElement);
/*     */         }
/*     */       };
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
/*     */   static <B extends ByteBuf, V> PacketCodec<B, Optional<V>> optional(PacketCodec<B, V> codec) {
/* 562 */     return (PacketCodec)new PacketCodec<B, Optional<Optional<V>>>(codec) {
/*     */         public Optional<V> decode(B byteBuf) {
/* 564 */           return byteBuf.readBoolean() ? Optional.of(this.field_60489.decode(byteBuf)) : Optional.empty();
/*     */         }
/*     */         
/*     */         public void encode(B byteBuf, Optional<V> optional) {
/* 568 */           if (optional.isPresent()) {
/* 569 */             byteBuf.writeBoolean(true);
/* 570 */             this.field_60489.encode(byteBuf, optional.get());
/*     */           } else {
/* 572 */             byteBuf.writeBoolean(false);
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static int readCollectionSize(ByteBuf buf, int maxSize) {
/* 579 */     int i = VarInts.read(buf);
/* 580 */     if (i > maxSize) {
/* 581 */       throw new DecoderException("" + i + " elements exceeded max size of: " + i);
/*     */     }
/* 583 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   static void writeCollectionSize(ByteBuf buf, int size, int maxSize) {
/* 588 */     if (size > maxSize) {
/* 589 */       throw new EncoderException("" + size + " elements exceeded max size of: " + size);
/*     */     }
/* 591 */     VarInts.write(buf, size);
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
/*     */   static <B extends ByteBuf, V, C extends Collection<V>> PacketCodec<B, C> collection(IntFunction<C> factory, PacketCodec<? super B, V> elementCodec) {
/* 605 */     return collection(factory, elementCodec, 2147483647);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <B extends ByteBuf, V, C extends Collection<V>> PacketCodec<B, C> collection(IntFunction<C> factory, PacketCodec<? super B, V> elementCodec, int maxSize) {
/* 611 */     return new PacketCodec<B, C>(maxSize, factory, elementCodec) {
/*     */         public C decode(B byteBuf) {
/* 613 */           int i = PacketCodecs.readCollectionSize((ByteBuf)byteBuf, this.field_60491);
/* 614 */           Collection collection = this.field_60494.apply(Math.min(i, 65536));
/*     */           
/* 616 */           for (int j = 0; j < i; j++) {
/* 617 */             collection.add(this.field_61041.decode(byteBuf));
/*     */           }
/*     */           
/* 620 */           return (C)collection;
/*     */         }
/*     */         
/*     */         public void encode(B byteBuf, C collection) {
/* 624 */           PacketCodecs.writeCollectionSize((ByteBuf)byteBuf, collection.size(), this.field_60491);
/*     */           
/* 626 */           for (V object : collection) {
/* 627 */             this.field_61041.encode(byteBuf, object);
/*     */           }
/*     */         }
/*     */       };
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
/*     */   static <B extends ByteBuf, V, C extends Collection<V>> PacketCodec.ResultFunction<B, V, C> toCollection(IntFunction<C> collectionFactory) {
/* 644 */     return codec -> collection(intFunction, codec);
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
/*     */   static <B extends ByteBuf, V> PacketCodec.ResultFunction<B, V, List<V>> toList() {
/* 657 */     return codec -> collection(ArrayList::new, codec);
/*     */   }
/*     */   
/*     */   static <B extends ByteBuf, V> PacketCodec.ResultFunction<B, V, List<V>> toList(int maxLength) {
/* 661 */     return codec -> collection(ArrayList::new, codec, i);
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
/*     */   static <B extends ByteBuf, K, V, M extends Map<K, V>> PacketCodec<B, M> map(IntFunction<? extends M> factory, PacketCodec<? super B, K> keyCodec, PacketCodec<? super B, V> valueCodec) {
/* 677 */     return map(factory, keyCodec, valueCodec, 2147483647);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <B extends ByteBuf, K, V, M extends Map<K, V>> PacketCodec<B, M> map(IntFunction<? extends M> factory, PacketCodec<? super B, K> keyCodec, PacketCodec<? super B, V> valueCodec, int maxSize) {
/* 683 */     return new PacketCodec<B, M>(maxSize, keyCodec, valueCodec, factory) {
/*     */         public void encode(B byteBuf, M map) {
/* 685 */           PacketCodecs.writeCollectionSize((ByteBuf)byteBuf, map.size(), this.field_57049);
/* 686 */           map.forEach((object, object2) -> {
/*     */                 packetCodec.encode(byteBuf, object);
/*     */                 packetCodec2.encode(byteBuf, object2);
/*     */               });
/*     */         }
/*     */         
/*     */         public M decode(B byteBuf) {
/* 693 */           int i = PacketCodecs.readCollectionSize((ByteBuf)byteBuf, this.field_57049);
/* 694 */           Map<K, V> map = this.field_57052.apply(Math.min(i, 65536));
/*     */           
/* 696 */           for (int j = 0; j < i; j++) {
/* 697 */             K object = this.field_61042.decode(byteBuf);
/* 698 */             V object2 = this.field_61043.decode(byteBuf);
/* 699 */             map.put(object, object2);
/*     */           } 
/*     */           
/* 702 */           return (M)map;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <B extends ByteBuf, L, R> PacketCodec<B, Either<L, R>> either(PacketCodec<? super B, L> left, PacketCodec<? super B, R> right) {
/* 708 */     return new PacketCodec<B, Either<L, R>>(left, right) {
/*     */         public Either<L, R> decode(B byteBuf) {
/* 710 */           return byteBuf.readBoolean() ? Either.left(this.field_60495.decode(byteBuf)) : Either.right(this.field_60496.decode(byteBuf));
/*     */         }
/*     */         
/*     */         public void encode(B byteBuf, Either<L, R> either) {
/* 714 */           either.ifLeft(value -> {
/*     */                 byteBuf.writeBoolean(true);
/*     */                 packetCodec.encode(byteBuf, value);
/* 717 */               }).ifRight(value -> {
/*     */                 byteBuf.writeBoolean(false);
/*     */                 packetCodec.encode(byteBuf, value);
/*     */               });
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <B extends ByteBuf, V> PacketCodec.ResultFunction<B, V, V> lengthPrepended(int maxSize, BiFunction<B, ByteBuf, B> bufWrapper) {
/* 726 */     return codec -> new PacketCodec<B, V>(i, biFunction, codec) {
/*     */         public V decode(B byteBuf) {
/* 728 */           int i = VarInts.read((ByteBuf)byteBuf);
/* 729 */           if (i > this.field_60497) {
/* 730 */             throw new DecoderException("Buffer size " + i + " is larger than allowed limit of " + this.field_60497);
/*     */           }
/* 732 */           int j = byteBuf.readerIndex();
/* 733 */           ByteBuf byteBuf1 = this.field_60498.apply(byteBuf, byteBuf.slice(j, i));
/* 734 */           byteBuf.readerIndex(j + i);
/* 735 */           return this.field_60499.decode(byteBuf1);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B byteBuf, V object) {
/* 740 */           ByteBuf byteBuf1 = this.field_60498.apply(byteBuf, byteBuf.alloc().buffer());
/*     */           
/*     */           try {
/* 743 */             this.field_60499.encode(byteBuf1, object);
/* 744 */             int i = byteBuf1.readableBytes();
/* 745 */             if (i > this.field_60497) {
/* 746 */               throw new EncoderException("Buffer size " + i + " is  larger than allowed limit of " + this.field_60497);
/*     */             }
/*     */             
/* 749 */             VarInts.write((ByteBuf)byteBuf, i);
/* 750 */             byteBuf.writeBytes(byteBuf1);
/*     */           } finally {
/* 752 */             byteBuf1.release();
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <V> PacketCodec.ResultFunction<ByteBuf, V, V> lengthPrepended(int maxSize) {
/* 759 */     return lengthPrepended(maxSize, (byteBuf, bufToWrap) -> bufToWrap);
/*     */   }
/*     */   
/*     */   static <V> PacketCodec.ResultFunction<RegistryByteBuf, V, V> lengthPrependedRegistry(int maxSize) {
/* 763 */     return lengthPrepended(maxSize, (registryByteBuf, byteBuf) -> new RegistryByteBuf(byteBuf, registryByteBuf.getRegistryManager()));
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
/*     */   static <T> PacketCodec<ByteBuf, T> indexed(IntFunction<T> indexToValue, ToIntFunction<T> valueToIndex) {
/* 779 */     return new PacketCodec<ByteBuf, T>(indexToValue, valueToIndex) {
/*     */         public T decode(ByteBuf byteBuf) {
/* 781 */           int i = VarInts.read(byteBuf);
/* 782 */           return this.field_60500.apply(i);
/*     */         }
/*     */         
/*     */         public void encode(ByteBuf byteBuf, T object) {
/* 786 */           int i = this.field_60501.applyAsInt(object);
/* 787 */           VarInts.write(byteBuf, i);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> PacketCodec<ByteBuf, T> entryOf(IndexedIterable<T> iterable) {
/* 798 */     Objects.requireNonNull(iterable); Objects.requireNonNull(iterable); return indexed(iterable::getOrThrow, iterable::getRawIdOrThrow);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T, R> PacketCodec<RegistryByteBuf, R> registry(RegistryKey<? extends Registry<T>> registry, Function<Registry<T>, IndexedIterable<R>> registryTransformer) {
/* 804 */     return new PacketCodec<RegistryByteBuf, R>(registryTransformer, registry) {
/*     */         private IndexedIterable<R> getRegistryOrThrow(RegistryByteBuf buf) {
/* 806 */           return this.field_60502.apply(buf.getRegistryManager().getOrThrow(this.field_60503));
/*     */         }
/*     */         
/*     */         public R decode(RegistryByteBuf registryByteBuf) {
/* 810 */           int i = VarInts.read((ByteBuf)registryByteBuf);
/* 811 */           return (R)getRegistryOrThrow(registryByteBuf).getOrThrow(i);
/*     */         }
/*     */         
/*     */         public void encode(RegistryByteBuf registryByteBuf, R object) {
/* 815 */           int i = getRegistryOrThrow(registryByteBuf).getRawIdOrThrow(object);
/* 816 */           VarInts.write((ByteBuf)registryByteBuf, i);
/*     */         }
/*     */       };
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
/*     */   static <T> PacketCodec<RegistryByteBuf, T> registryValue(RegistryKey<? extends Registry<T>> registry) {
/* 834 */     return registry(registry, registry -> registry);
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
/*     */   static <T> PacketCodec<RegistryByteBuf, RegistryEntry<T>> registryEntry(RegistryKey<? extends Registry<T>> registry) {
/* 851 */     return registry(registry, Registry::getIndexedEntries);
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
/*     */   static <T> PacketCodec<RegistryByteBuf, RegistryEntry<T>> registryEntry(RegistryKey<? extends Registry<T>> registry, PacketCodec<? super RegistryByteBuf, T> directCodec) {
/* 871 */     return new PacketCodec<RegistryByteBuf, RegistryEntry<T>>(registry, directCodec) {
/*     */         private static final int field_61045 = 0;
/*     */         
/*     */         private IndexedIterable<RegistryEntry<T>> getIndexedEntries(RegistryByteBuf buf) {
/* 875 */           return buf.getRegistryManager().getOrThrow(this.field_60506).getIndexedEntries();
/*     */         }
/*     */         
/*     */         public RegistryEntry<T> decode(RegistryByteBuf registryByteBuf) {
/* 879 */           int i = VarInts.read((ByteBuf)registryByteBuf);
/* 880 */           return (i == 0) ? RegistryEntry.of(this.field_61044.decode(registryByteBuf)) : (RegistryEntry<T>)getIndexedEntries(registryByteBuf).getOrThrow(i - 1);
/*     */         }
/*     */         public void encode(RegistryByteBuf registryByteBuf, RegistryEntry<T> registryEntry) {
/*     */           int i;
/* 884 */           switch (PacketCodecs.null.field_60515[registryEntry.getType().ordinal()]) {
/*     */             case 1:
/* 886 */               i = getIndexedEntries(registryByteBuf).getRawIdOrThrow(registryEntry);
/* 887 */               VarInts.write((ByteBuf)registryByteBuf, i + 1);
/*     */               break;
/*     */             case 2:
/* 890 */               VarInts.write((ByteBuf)registryByteBuf, 0);
/* 891 */               this.field_61044.encode(registryByteBuf, registryEntry.value());
/*     */               break;
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */   static <T> PacketCodec<RegistryByteBuf, RegistryEntryList<T>> registryEntryList(RegistryKey<? extends Registry<T>> registryRef) {
/* 898 */     return new PacketCodec<RegistryByteBuf, RegistryEntryList<T>>(registryRef) { private static final int field_61046 = -1; private final PacketCodec<RegistryByteBuf, RegistryEntry<T>> entryCodec = PacketCodecs.registryEntry(this.field_54511);
/*     */ 
/*     */ 
/*     */         
/*     */         public RegistryEntryList<T> decode(RegistryByteBuf registryByteBuf) {
/* 903 */           int i = VarInts.read((ByteBuf)registryByteBuf) - 1;
/* 904 */           if (i == -1) {
/* 905 */             Registry<T> registry = registryByteBuf.getRegistryManager().getOrThrow(this.field_54511);
/* 906 */             return registry.getOptional(TagKey.of(this.field_54511, Identifier.PACKET_CODEC.decode(registryByteBuf))).orElseThrow();
/*     */           } 
/* 908 */           List<RegistryEntry<T>> list = new ArrayList<>(Math.min(i, 65536));
/*     */           
/* 910 */           for (int j = 0; j < i; j++) {
/* 911 */             list.add(this.entryCodec.decode(registryByteBuf));
/*     */           }
/*     */           
/* 914 */           return (RegistryEntryList<T>)RegistryEntryList.of(list);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(RegistryByteBuf registryByteBuf, RegistryEntryList<T> registryEntryList) {
/* 919 */           Optional<TagKey<T>> optional = registryEntryList.getTagKey();
/* 920 */           if (optional.isPresent()) {
/* 921 */             VarInts.write((ByteBuf)registryByteBuf, 0);
/* 922 */             Identifier.PACKET_CODEC.encode(registryByteBuf, ((TagKey)optional.get()).id());
/*     */           } else {
/* 924 */             VarInts.write((ByteBuf)registryByteBuf, registryEntryList.size() + 1);
/*     */             
/* 926 */             for (RegistryEntry<T> registryEntry : registryEntryList) {
/* 927 */               this.entryCodec.encode(registryByteBuf, registryEntry);
/*     */             }
/*     */           } 
/*     */         } }
/*     */       ;
/*     */   }
/*     */   
/*     */   static PacketCodec<ByteBuf, JsonElement> lenientJson(int maxLength) {
/* 935 */     return new PacketCodec<ByteBuf, JsonElement>(maxLength) {
/*     */         private static final Gson GSON = (new GsonBuilder()).disableHtmlEscaping().create();
/*     */         
/*     */         public JsonElement decode(ByteBuf byteBuf) {
/* 939 */           String string = StringEncoding.decode(byteBuf, this.field_60513);
/*     */           
/*     */           try {
/* 942 */             return LenientJsonParser.parse(string);
/* 943 */           } catch (JsonSyntaxException jsonSyntaxException) {
/* 944 */             throw new DecoderException("Failed to parse JSON", jsonSyntaxException);
/*     */           } 
/*     */         }
/*     */         
/*     */         public void encode(ByteBuf byteBuf, JsonElement jsonElement) {
/* 949 */           String string = GSON.toJson(jsonElement);
/* 950 */           StringEncoding.encode(byteBuf, string, this.field_60513);
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\codec\PacketCodecs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.google.common.collect.Sets;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import com.mojang.util.UndashedUuid;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.ByteOrder;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.Arrays;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.IntStream;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Uuids
/*    */ {
/*    */   public static final Codec<UUID> INT_STREAM_CODEC;
/*    */   public static final Codec<Set<UUID>> SET_CODEC = Codec.list(INT_STREAM_CODEC).xmap(Sets::newHashSet, Lists::newArrayList);
/*    */   public static final Codec<Set<UUID>> LINKED_SET_CODEC = Codec.list(INT_STREAM_CODEC).xmap(Sets::newLinkedHashSet, Lists::newArrayList);
/*    */   public static final Codec<UUID> STRING_CODEC;
/*    */   public static final Codec<UUID> CODEC;
/*    */   public static final Codec<UUID> STRICT_CODEC = Codec.withAlternative(INT_STREAM_CODEC, STRING_CODEC);
/*    */   
/*    */   public static final PacketCodec<ByteBuf, UUID> PACKET_CODEC = new PacketCodec<ByteBuf, UUID>()
/*    */     {
/*    */       public UUID decode(ByteBuf byteBuf) {
/* 43 */         return PacketByteBuf.readUuid(byteBuf);
/*    */       }
/*    */       
/*    */       public void encode(ByteBuf byteBuf, UUID uUID) {
/* 47 */         PacketByteBuf.writeUuid(byteBuf, uUID);
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public static final int BYTE_ARRAY_SIZE = 16;
/*    */   
/*    */   private static final String OFFLINE_PLAYER_UUID_PREFIX = "OfflinePlayer:";
/*    */   
/*    */   public static UUID toUuid(int[] array) {
/* 57 */     return new UUID(array[0] << 32L | array[1] & 0xFFFFFFFFL, array[2] << 32L | array[3] & 0xFFFFFFFFL);
/*    */   }
/*    */   
/*    */   public static int[] toIntArray(UUID uuid) {
/* 61 */     long l = uuid.getMostSignificantBits();
/* 62 */     long m = uuid.getLeastSignificantBits();
/* 63 */     return toIntArray(l, m);
/*    */   }
/*    */   
/*    */   private static int[] toIntArray(long uuidMost, long uuidLeast) {
/* 67 */     return new int[] { (int)(uuidMost >> 32L), (int)uuidMost, (int)(uuidLeast >> 32L), (int)uuidLeast };
/*    */   }
/*    */   
/*    */   public static byte[] toByteArray(UUID uuid) {
/* 71 */     byte[] bs = new byte[16];
/* 72 */     ByteBuffer.wrap(bs).order(ByteOrder.BIG_ENDIAN).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits());
/* 73 */     return bs;
/*    */   }
/*    */   
/*    */   public static UUID toUuid(Dynamic<?> dynamic) {
/* 77 */     int[] is = dynamic.asIntStream().toArray();
/* 78 */     if (is.length != 4) {
/* 79 */       throw new IllegalArgumentException("Could not read UUID. Expected int-array of length 4, got " + is.length + ".");
/*    */     }
/* 81 */     return toUuid(is);
/*    */   }
/*    */ 
/*    */   
/*    */   public static UUID getOfflinePlayerUuid(String nickname) {
/* 86 */     return UUID.nameUUIDFromBytes(("OfflinePlayer:" + nickname).getBytes(StandardCharsets.UTF_8));
/*    */   }
/*    */   
/*    */   public static GameProfile getOfflinePlayerProfile(String nickname) {
/* 90 */     UUID uUID = getOfflinePlayerUuid(nickname);
/* 91 */     return new GameProfile(uUID, nickname);
/*    */   }
/*    */   
/*    */   static {
/*    */     INT_STREAM_CODEC = Codec.INT_STREAM.comapFlatMap(uuidStream -> Util.decodeFixedLengthArray(uuidStream, 4).map(Uuids::toUuid), uuid -> Arrays.stream(toIntArray(uuid)));
/*    */   }
/*    */   
/*    */   static {
/*    */     STRING_CODEC = Codec.STRING.comapFlatMap(string -> {
/*    */           try {
/*    */             return (Function)DataResult.success(UUID.fromString(string), Lifecycle.stable());
/*    */           } catch (IllegalArgumentException illegalArgumentException) {
/*    */             return (Function)DataResult.error(());
/*    */           } 
/*    */         }UUID::toString);
/*    */     CODEC = Codec.withAlternative(Codec.STRING.comapFlatMap(string -> {
/*    */             try {
/*    */               return (Function)DataResult.success(UndashedUuid.fromStringLenient(string), Lifecycle.stable());
/*    */             } catch (IllegalArgumentException illegalArgumentException) {
/*    */               return (Function)DataResult.error(());
/*    */             } 
/*    */           }UndashedUuid::toString), INT_STREAM_CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Uuids.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
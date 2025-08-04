/*     */ package net.minecraft.entity.data;
/*     */ 
/*     */ import io.netty.handler.codec.DecoderException;
/*     */ import io.netty.handler.codec.EncoderException;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SerializedEntry<T>
/*     */   extends Record
/*     */ {
/*     */   final int id;
/*     */   private final TrackedDataHandler<T> handler;
/*     */   final T value;
/*     */   
/*     */   public SerializedEntry(int i, TrackedDataHandler<T> trackedDataHandler, T object) {
/*     */     this.id = i;
/*     */     this.handler = trackedDataHandler;
/*     */     this.value = object;
/*     */   }
/*     */   
/*     */   public static <T> SerializedEntry<T> of(TrackedData<T> data, T value) {
/* 217 */     TrackedDataHandler<T> trackedDataHandler = data.dataType();
/* 218 */     return new SerializedEntry<>(data.id(), trackedDataHandler, trackedDataHandler.copy(value));
/*     */   }
/*     */   
/*     */   public void write(RegistryByteBuf buf) {
/* 222 */     int i = TrackedDataHandlerRegistry.getId(this.handler);
/* 223 */     if (i < 0) {
/* 224 */       throw new EncoderException("Unknown serializer type " + String.valueOf(this.handler));
/*     */     }
/* 226 */     buf.writeByte(this.id);
/* 227 */     buf.writeVarInt(i);
/* 228 */     this.handler.codec().encode(buf, this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static SerializedEntry<?> fromBuf(RegistryByteBuf buf, int id) {
/* 233 */     int i = buf.readVarInt();
/* 234 */     TrackedDataHandler<?> trackedDataHandler = TrackedDataHandlerRegistry.get(i);
/* 235 */     if (trackedDataHandler == null) {
/* 236 */       throw new DecoderException("Unknown serializer type " + i);
/*     */     }
/* 238 */     return fromBuf(buf, id, trackedDataHandler);
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T> SerializedEntry<T> fromBuf(RegistryByteBuf buf, int id, TrackedDataHandler<T> handler) {
/* 243 */     return new SerializedEntry<>(id, handler, (T)handler.codec().decode(buf));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */   }
/*     */   
/*     */   public int id() {
/*     */     return this.id;
/*     */   }
/*     */   
/*     */   public TrackedDataHandler<T> handler() {
/*     */     return this.handler;
/*     */   }
/*     */   
/*     */   public T value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\DataTracker$SerializedEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
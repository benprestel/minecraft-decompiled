/*     */ package net.minecraft.entity.data;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.handler.codec.DecoderException;
/*     */ import io.netty.handler.codec.EncoderException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.util.collection.Class2IntMap;
/*     */ import org.apache.commons.lang3.ObjectUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DataTracker {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int MAX_DATA_VALUE_ID = 254;
/*     */   static final Class2IntMap CLASS_TO_LAST_ID = new Class2IntMap();
/*     */   private final DataTracked trackedEntity;
/*     */   private final Entry<?>[] entries;
/*     */   private boolean dirty;
/*     */   
/*     */   DataTracker(DataTracked trackedEntity, Entry<?>[] entries) {
/*  25 */     this.trackedEntity = trackedEntity;
/*  26 */     this.entries = entries;
/*     */   }
/*     */   
/*     */   public static <T> TrackedData<T> registerData(Class<? extends DataTracked> entityClass, TrackedDataHandler<T> dataHandler) {
/*  30 */     if (LOGGER.isDebugEnabled()) {
/*     */       try {
/*  32 */         Class<?> class_ = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
/*  33 */         if (!class_.equals(entityClass)) {
/*  34 */           LOGGER.debug("defineId called for: {} from {}", new Object[] { entityClass, class_, new RuntimeException() });
/*     */         }
/*  36 */       } catch (ClassNotFoundException classNotFoundException) {}
/*     */     }
/*     */ 
/*     */     
/*  40 */     int i = CLASS_TO_LAST_ID.put(entityClass);
/*  41 */     if (i > 254) {
/*  42 */       throw new IllegalArgumentException("Data value id is too big with " + i + "! (Max is 254)");
/*     */     }
/*  44 */     return dataHandler.create(i);
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> Entry<T> getEntry(TrackedData<T> key) {
/*  49 */     return (Entry)this.entries[key.id()];
/*     */   }
/*     */   
/*     */   public <T> T get(TrackedData<T> data) {
/*  53 */     return getEntry(data).get();
/*     */   }
/*     */   
/*     */   public <T> void set(TrackedData<T> key, T value) {
/*  57 */     set(key, value, false);
/*     */   }
/*     */   
/*     */   public <T> void set(TrackedData<T> key, T value, boolean force) {
/*  61 */     Entry<T> entry = getEntry(key);
/*  62 */     if (force || ObjectUtils.notEqual(value, entry.get())) {
/*  63 */       entry.set(value);
/*  64 */       this.trackedEntity.onTrackedDataSet(key);
/*  65 */       entry.setDirty(true);
/*  66 */       this.dirty = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isDirty() {
/*  71 */     return this.dirty;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public List<SerializedEntry<?>> getDirtyEntries() {
/*  76 */     if (!this.dirty) {
/*  77 */       return null;
/*     */     }
/*  79 */     this.dirty = false;
/*  80 */     List<SerializedEntry<?>> list = new ArrayList<>();
/*     */     
/*  82 */     for (Entry<?> entry : this.entries) {
/*  83 */       if (entry.isDirty()) {
/*  84 */         entry.setDirty(false);
/*  85 */         list.add(entry.toSerialized());
/*     */       } 
/*     */     } 
/*     */     
/*  89 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public List<SerializedEntry<?>> getChangedEntries() {
/*  95 */     List<SerializedEntry<?>> list = null;
/*     */     
/*  97 */     for (Entry<?> entry : this.entries) {
/*  98 */       if (!entry.isUnchanged()) {
/*  99 */         if (list == null) {
/* 100 */           list = new ArrayList<>();
/*     */         }
/*     */         
/* 103 */         list.add(entry.toSerialized());
/*     */       } 
/*     */     } 
/*     */     
/* 107 */     return list;
/*     */   }
/*     */   
/*     */   public void writeUpdatedEntries(List<SerializedEntry<?>> entries) {
/* 111 */     for (SerializedEntry<?> serializedEntry : entries) {
/* 112 */       Entry<?> entry = this.entries[serializedEntry.id];
/* 113 */       copyToFrom(entry, serializedEntry);
/* 114 */       this.trackedEntity.onTrackedDataSet(entry.getData());
/*     */     } 
/*     */     
/* 117 */     this.trackedEntity.onDataTrackerUpdate(entries);
/*     */   }
/*     */   
/*     */   private <T> void copyToFrom(Entry<T> to, SerializedEntry<?> from) {
/* 121 */     if (!Objects.equals(from.handler(), to.data.dataType()))
/*     */     {
/*     */       
/* 124 */       throw new IllegalStateException(String.format(Locale.ROOT, "Invalid entity data item type for field %d on entity %s: old=%s(%s), new=%s(%s)", new Object[] { Integer.valueOf(to.data.id()), this.trackedEntity, to.value, to.value.getClass(), from.value, from.value.getClass() }));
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
/* 135 */     to.set(from.value);
/*     */   }
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final DataTracked entity;
/*     */     private final DataTracker.Entry<?>[] entries;
/*     */     
/*     */     public Builder(DataTracked entity) {
/* 144 */       this.entity = entity;
/* 145 */       this.entries = (DataTracker.Entry<?>[])new DataTracker.Entry[DataTracker.CLASS_TO_LAST_ID.getNext(entity.getClass())];
/*     */     }
/*     */     
/*     */     public <T> Builder add(TrackedData<T> data, T value) {
/* 149 */       int i = data.id();
/* 150 */       if (i > this.entries.length)
/* 151 */         throw new IllegalArgumentException("Data value id is too big with " + i + "! (Max is " + this.entries.length + ")"); 
/* 152 */       if (this.entries[i] != null)
/* 153 */         throw new IllegalArgumentException("Duplicate id value for " + i + "!"); 
/* 154 */       if (TrackedDataHandlerRegistry.getId(data.dataType()) < 0) {
/* 155 */         throw new IllegalArgumentException("Unregistered serializer " + String.valueOf(data.dataType()) + " for " + i + "!");
/*     */       }
/* 157 */       this.entries[data.id()] = new DataTracker.Entry(data, value);
/* 158 */       return this;
/*     */     }
/*     */     
/*     */     public DataTracker build()
/*     */     {
/* 163 */       for (int i = 0; i < this.entries.length; i++) {
/* 164 */         if (this.entries[i] == null) {
/* 165 */           throw new IllegalStateException("Entity " + String.valueOf(this.entity.getClass()) + " has not defined synched data value " + i);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 243 */       return new DataTracker(this.entity, this.entries); } } public static class Entry<T> { final TrackedData<T> data; T value; private final T initialValue; private boolean dirty; public Entry(TrackedData<T> data, T value) { this.data = data; this.initialValue = value; this.value = value; } public TrackedData<T> getData() { return this.data; } public void set(T value) { this.value = value; } public T get() { return this.value; } public boolean isDirty() { return this.dirty; } public void setDirty(boolean dirty) { this.dirty = dirty; } public boolean isUnchanged() { return this.initialValue.equals(this.value); } public DataTracker.SerializedEntry<T> toSerialized() { return DataTracker.SerializedEntry.of(this.data, this.value); } } public static final class SerializedEntry<T> extends Record { private static <T> SerializedEntry<T> fromBuf(RegistryByteBuf buf, int id, TrackedDataHandler<T> handler) { return new SerializedEntry<>(id, handler, (T)handler.codec().decode(buf)); }
/*     */ 
/*     */     
/*     */     final int id;
/*     */     private final TrackedDataHandler<T> handler;
/*     */     final T value;
/*     */     
/*     */     public SerializedEntry(int i, TrackedDataHandler<T> trackedDataHandler, T object) {
/*     */       this.id = i;
/*     */       this.handler = trackedDataHandler;
/*     */       this.value = object;
/*     */     }
/*     */     
/*     */     public static <T> SerializedEntry<T> of(TrackedData<T> data, T value) {
/*     */       TrackedDataHandler<T> trackedDataHandler = data.dataType();
/*     */       return new SerializedEntry<>(data.id(), trackedDataHandler, trackedDataHandler.copy(value));
/*     */     }
/*     */     
/*     */     public void write(RegistryByteBuf buf) {
/*     */       int i = TrackedDataHandlerRegistry.getId(this.handler);
/*     */       if (i < 0)
/*     */         throw new EncoderException("Unknown serializer type " + String.valueOf(this.handler)); 
/*     */       buf.writeByte(this.id);
/*     */       buf.writeVarInt(i);
/*     */       this.handler.codec().encode(buf, this.value);
/*     */     }
/*     */     
/*     */     public static SerializedEntry<?> fromBuf(RegistryByteBuf buf, int id) {
/*     */       int i = buf.readVarInt();
/*     */       TrackedDataHandler<?> trackedDataHandler = TrackedDataHandlerRegistry.get(i);
/*     */       if (trackedDataHandler == null)
/*     */         throw new DecoderException("Unknown serializer type " + i); 
/*     */       return fromBuf(buf, id, trackedDataHandler);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/data/DataTracker$SerializedEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/entity/data/DataTracker$SerializedEntry<TT;>;
/*     */     }
/*     */     
/*     */     public int id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     public TrackedDataHandler<T> handler() {
/*     */       return this.handler;
/*     */     }
/*     */     
/*     */     public T value() {
/*     */       return this.value;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\DataTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
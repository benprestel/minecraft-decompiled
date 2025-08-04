/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.server.ServerConfigHandler;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class LazyEntityReference<StoredEntityType extends UniquelyIdentifiable> {
/*     */   private static final Codec<? extends LazyEntityReference<?>> CODEC = Uuids.INT_STREAM_CODEC.xmap(LazyEntityReference::new, LazyEntityReference::getUuid);
/*     */   private static final PacketCodec<ByteBuf, ? extends LazyEntityReference<?>> PACKET_CODEC = Uuids.PACKET_CODEC.xmap(LazyEntityReference::new, LazyEntityReference::getUuid);
/*     */   private Either<UUID, StoredEntityType> value;
/*     */   
/*     */   public static <Type extends UniquelyIdentifiable> Codec<LazyEntityReference<Type>> createCodec() {
/*  25 */     return (Codec)CODEC;
/*     */   }
/*     */   
/*     */   public static <Type extends UniquelyIdentifiable> PacketCodec<ByteBuf, LazyEntityReference<Type>> createPacketCodec() {
/*  29 */     return (PacketCodec)PACKET_CODEC;
/*     */   }
/*     */   
/*     */   public LazyEntityReference(StoredEntityType value) {
/*  33 */     this.value = Either.right(value);
/*     */   }
/*     */   
/*     */   public LazyEntityReference(UUID value) {
/*  37 */     this.value = Either.left(value);
/*     */   }
/*     */   
/*     */   public UUID getUuid() {
/*  41 */     return (UUID)this.value.map(uuid -> uuid, UniquelyIdentifiable::getUuid);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public StoredEntityType resolve(EntityQueriable<? super StoredEntityType> world, Class<StoredEntityType> type) {
/*  46 */     Optional<StoredEntityType> optional = this.value.right();
/*  47 */     if (optional.isPresent()) {
/*  48 */       UniquelyIdentifiable uniquelyIdentifiable = (UniquelyIdentifiable)optional.get();
/*  49 */       if (uniquelyIdentifiable.isRemoved())
/*     */       
/*     */       { 
/*     */         
/*  53 */         this.value = Either.left(uniquelyIdentifiable.getUuid()); }
/*     */       else { return (StoredEntityType)uniquelyIdentifiable; }
/*     */     
/*  56 */     }  Optional<UUID> optional2 = this.value.left();
/*  57 */     if (optional2.isPresent()) {
/*  58 */       StoredEntityType uniquelyIdentifiable2 = cast(world.getEntity(optional2.get()), type);
/*  59 */       if (uniquelyIdentifiable2 != null && !uniquelyIdentifiable2.isRemoved()) {
/*  60 */         this.value = Either.right(uniquelyIdentifiable2);
/*  61 */         return uniquelyIdentifiable2;
/*     */       } 
/*     */     } 
/*     */     
/*  65 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private StoredEntityType cast(@Nullable UniquelyIdentifiable entity, Class<StoredEntityType> clazz) {
/*  70 */     return (StoredEntityType)((entity != null && clazz.isAssignableFrom(entity.getClass())) ? (UniquelyIdentifiable)clazz.cast(entity) : null);
/*     */   }
/*     */   
/*     */   public boolean uuidEquals(StoredEntityType o) {
/*  74 */     return getUuid().equals(o.getUuid());
/*     */   }
/*     */   
/*     */   public void writeData(WriteView view, String key) {
/*  78 */     view.put(key, Uuids.INT_STREAM_CODEC, getUuid());
/*     */   }
/*     */   
/*     */   public static void writeData(@Nullable LazyEntityReference<?> entityRef, WriteView view, String key) {
/*  82 */     if (entityRef != null) {
/*  83 */       entityRef.writeData(view, key);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <StoredEntityType extends UniquelyIdentifiable> StoredEntityType resolve(@Nullable LazyEntityReference<StoredEntityType> entity, EntityQueriable<? super StoredEntityType> world, Class<StoredEntityType> type) {
/*  91 */     return (entity != null) ? entity.resolve(world, type) : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static <StoredEntityType extends UniquelyIdentifiable> LazyEntityReference<StoredEntityType> fromData(ReadView view, String key) {
/*  96 */     return view.read(key, createCodec()).orElse(null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <StoredEntityType extends UniquelyIdentifiable> LazyEntityReference<StoredEntityType> fromDataOrPlayerName(ReadView view, String key, World world) {
/* 103 */     Optional<UUID> optional = view.read(key, Uuids.INT_STREAM_CODEC);
/* 104 */     if (optional.isPresent())
/* 105 */       return new LazyEntityReference<>(optional.get()); 
/* 106 */     return view.getOptionalString(key)
/* 107 */       .map(name -> ServerConfigHandler.getPlayerUuidByName(world.getServer(), name))
/* 108 */       .map(LazyEntityReference::new)
/* 109 */       .orElse(null);
/*     */   }
/*     */   
/*     */   public boolean equals(Object object) {
/* 113 */     if (object == this) return true;  if (object instanceof LazyEntityReference) { LazyEntityReference<?> lazyEntityReference = (LazyEntityReference)object; if (getUuid().equals(lazyEntityReference.getUuid())); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 117 */     return getUuid().hashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LazyEntityReference.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
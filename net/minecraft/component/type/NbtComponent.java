/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapDecoder;
/*     */ import com.mojang.serialization.MapEncoder;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public final class NbtComponent
/*     */ {
/*  40 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final NbtComponent DEFAULT = new NbtComponent(new NbtCompound()); private static final String ID_KEY = "id"; public static final Codec<NbtComponent> CODEC; static { CODEC = Codec.withAlternative(NbtCompound.CODEC, StringNbtReader.STRINGIFIED_CODEC).xmap(NbtComponent::new, component -> component.nbt); CODEC_WITH_ID = CODEC.validate(component -> component.getNbt().getString("id").isPresent() ? DataResult.success(component) : DataResult.error(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     PACKET_CODEC = PacketCodecs.NBT_COMPOUND.xmap(NbtComponent::new, component -> component.nbt); }
/*     */    public static final Codec<NbtComponent> CODEC_WITH_ID; @Deprecated
/*     */   public static final PacketCodec<ByteBuf, NbtComponent> PACKET_CODEC; private final NbtCompound nbt;
/*     */   private NbtComponent(NbtCompound nbt) {
/*  51 */     this.nbt = nbt;
/*     */   }
/*     */   
/*     */   public static NbtComponent of(NbtCompound nbt) {
/*  55 */     return new NbtComponent(nbt.copy());
/*     */   }
/*     */   
/*     */   public boolean matches(NbtCompound nbt) {
/*  59 */     return NbtHelper.matches((NbtElement)nbt, (NbtElement)this.nbt, true);
/*     */   }
/*     */   
/*     */   public static void set(ComponentType<NbtComponent> type, ItemStack stack, Consumer<NbtCompound> nbtSetter) {
/*  63 */     NbtComponent nbtComponent = ((NbtComponent)stack.getOrDefault(type, DEFAULT)).apply(nbtSetter);
/*  64 */     if (nbtComponent.nbt.isEmpty()) {
/*  65 */       stack.remove(type);
/*     */     } else {
/*  67 */       stack.set(type, nbtComponent);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void set(ComponentType<NbtComponent> type, ItemStack stack, NbtCompound nbt) {
/*  72 */     if (!nbt.isEmpty()) {
/*  73 */       stack.set(type, of(nbt));
/*     */     } else {
/*  75 */       stack.remove(type);
/*     */     } 
/*     */   }
/*     */   
/*     */   public NbtComponent apply(Consumer<NbtCompound> nbtConsumer) {
/*  80 */     NbtCompound nbtCompound = this.nbt.copy();
/*  81 */     nbtConsumer.accept(nbtCompound);
/*  82 */     return new NbtComponent(nbtCompound);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Identifier getId() {
/*  87 */     return this.nbt.get("id", Identifier.CODEC).orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T getRegistryValueOfId(RegistryWrapper.WrapperLookup registries, RegistryKey<? extends Registry<T>> registryRef) {
/*  92 */     Identifier identifier = getId();
/*  93 */     if (identifier == null)
/*  94 */       return null; 
/*  95 */     return registries.getOptional(registryRef)
/*  96 */       .flatMap(registry -> registry.getOptional(RegistryKey.of(registryKey, identifier)))
/*  97 */       .map(RegistryEntry::value)
/*  98 */       .orElse(null);
/*     */   }
/*     */   
/*     */   public void applyToEntity(Entity entity) {
/* 102 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(entity.getErrorReporterContext(), LOGGER); 
/* 103 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/* 104 */       entity.writeData((WriteView)nbtWriteView);
/* 105 */       NbtCompound nbtCompound = nbtWriteView.getNbt();
/* 106 */       UUID uUID = entity.getUuid();
/* 107 */       nbtCompound.copyFrom(this.nbt);
/* 108 */       entity.readData(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager(), nbtCompound));
/* 109 */       entity.setUuid(uUID);
/*     */       
/* 111 */       logging.close(); }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 115 */      } public boolean applyToBlockEntity(BlockEntity blockEntity, RegistryWrapper.WrapperLookup registries) { ErrorReporter.Logging logging = new ErrorReporter.Logging(blockEntity.getReporterContext(), LOGGER); 
/* 116 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, registries);
/* 117 */       blockEntity.writeComponentlessData((WriteView)nbtWriteView);
/* 118 */       NbtCompound nbtCompound = nbtWriteView.getNbt();
/* 119 */       NbtCompound nbtCompound2 = nbtCompound.copy();
/* 120 */       nbtCompound.copyFrom(this.nbt);
/* 121 */       if (!nbtCompound.equals(nbtCompound2)) {
/*     */         try {
/* 123 */           blockEntity.readComponentlessData(NbtReadView.create((ErrorReporter)logging, registries, nbtCompound));
/* 124 */           blockEntity.markDirty();
/* 125 */           boolean bool1 = true; logging.close(); return bool1;
/* 126 */         } catch (Exception exception) {
/* 127 */           LOGGER.warn("Failed to apply custom data to block entity at {}", blockEntity.getPos(), exception);
/*     */           
/*     */           try {
/* 130 */             blockEntity.readComponentlessData(NbtReadView.create(logging.makeChild(() -> "(rollback)"), registries, nbtCompound2));
/* 131 */           } catch (Exception exception2) {
/* 132 */             LOGGER.warn("Failed to rollback block entity at {} after failure", blockEntity.getPos(), exception2);
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 140 */       boolean bool = false; logging.close(); return bool; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 144 */      } public <T> DataResult<NbtComponent> with(DynamicOps<NbtElement> ops, MapEncoder<T> encoder, T value) { return encoder.encode(value, ops, ops.mapBuilder()).build(this.nbt).map(nbt -> new NbtComponent((NbtCompound)nbt)); }
/*     */ 
/*     */   
/*     */   public <T> DataResult<T> get(MapDecoder<T> decoder) {
/* 148 */     return get((DynamicOps<NbtElement>)NbtOps.INSTANCE, decoder);
/*     */   }
/*     */   
/*     */   public <T> DataResult<T> get(DynamicOps<NbtElement> ops, MapDecoder<T> decoder) {
/* 152 */     MapLike<NbtElement> mapLike = (MapLike<NbtElement>)ops.getMap(this.nbt).getOrThrow();
/* 153 */     return decoder.decode(ops, mapLike);
/*     */   }
/*     */   
/*     */   public int getSize() {
/* 157 */     return this.nbt.getSize();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 161 */     return this.nbt.isEmpty();
/*     */   }
/*     */   
/*     */   public NbtCompound copyNbt() {
/* 165 */     return this.nbt.copy();
/*     */   }
/*     */   
/*     */   public boolean contains(String key) {
/* 169 */     return this.nbt.contains(key);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 173 */     if (o == this) {
/* 174 */       return true;
/*     */     }
/* 176 */     if (o instanceof NbtComponent) { NbtComponent nbtComponent = (NbtComponent)o; return this.nbt.equals(nbtComponent.nbt); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 181 */     return this.nbt.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 185 */     return this.nbt.toString();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public NbtCompound getNbt() {
/* 190 */     return this.nbt;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\NbtComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
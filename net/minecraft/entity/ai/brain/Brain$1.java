/*     */ package net.minecraft.entity.ai.brain;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends MapCodec<Brain<E>>
/*     */ {
/*     */   null(Collection collection, Collection collection2, MutableObject mutableObject) {}
/*     */   
/*     */   public <T> Stream<T> keys(DynamicOps<T> ops) {
/*  87 */     return this.field_24658.stream()
/*  88 */       .flatMap(memoryType -> memoryType.getCodec().map(()).stream())
/*  89 */       .map(id -> dynamicOps.createString(id.toString()));
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> DataResult<Brain<E>> decode(DynamicOps<T> ops, MapLike<T> map) {
/*  94 */     MutableObject<DataResult<ImmutableList.Builder<Brain.MemoryEntry<?>>>> mutableObject = new MutableObject(DataResult.success(ImmutableList.builder()));
/*  95 */     map.entries().forEach(pair -> {
/*     */           DataResult<MemoryModuleType<?>> dataResult = Registries.MEMORY_MODULE_TYPE.getCodec().parse(dynamicOps, pair.getFirst());
/*     */           DataResult<? extends Brain.MemoryEntry<?>> dataResult2 = dataResult.flatMap(());
/*     */           mutableObject.setValue(((DataResult)mutableObject.getValue()).apply2(ImmutableList.Builder::add, dataResult2));
/*     */         });
/* 100 */     Objects.requireNonNull(Brain.LOGGER); ImmutableList<Brain.MemoryEntry<?>> immutableList = ((DataResult)mutableObject.getValue()).resultOrPartial(Brain.LOGGER::error).map(ImmutableList.Builder::build).orElseGet(ImmutableList::of);
/*     */ 
/*     */ 
/*     */     
/* 104 */     Objects.requireNonNull(this.field_24660); return DataResult.success(new Brain<>(this.field_24658, this.field_24659, immutableList, this.field_24660::getValue));
/*     */   }
/*     */   
/*     */   private <T, U> DataResult<Brain.MemoryEntry<U>> parse(MemoryModuleType<U> memoryType, DynamicOps<T> ops, T value) {
/* 108 */     return ((DataResult)memoryType.getCodec().map(DataResult::success).orElseGet(() -> DataResult.error(())))
/* 109 */       .flatMap(codec -> codec.parse(dynamicOps, object))
/* 110 */       .map(data -> new Brain.MemoryEntry(memoryModuleType, Optional.of(data)));
/*     */   }
/*     */   
/*     */   public <T> RecordBuilder<T> encode(Brain<E> brain, DynamicOps<T> dynamicOps, RecordBuilder<T> recordBuilder) {
/* 114 */     brain.streamMemories().forEach(entry -> entry.serialize(dynamicOps, recordBuilder));
/* 115 */     return recordBuilder;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\Brain$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.world.entity;
/*    */ 
/*    */ import com.google.common.collect.Iterables;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import java.util.Map;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.function.LazyIterationConsumer;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ public class EntityIndex<T extends EntityLike>
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final Int2ObjectMap<T> idToEntity = (Int2ObjectMap<T>)new Int2ObjectLinkedOpenHashMap();
/*    */   private final Map<UUID, T> uuidToEntity = Maps.newHashMap();
/*    */   
/*    */   public <U extends T> void forEach(TypeFilter<T, U> filter, LazyIterationConsumer<U> consumer) {
/* 24 */     for (ObjectIterator<EntityLike> objectIterator = this.idToEntity.values().iterator(); objectIterator.hasNext(); ) { EntityLike entityLike1 = objectIterator.next();
/* 25 */       EntityLike entityLike2 = (EntityLike)filter.downcast(entityLike1);
/* 26 */       if (entityLike2 != null && consumer.accept(entityLike2).shouldAbort()) {
/*    */         return;
/*    */       } }
/*    */   
/*    */   }
/*    */   
/*    */   public Iterable<T> iterate() {
/* 33 */     return Iterables.unmodifiableIterable((Iterable)this.idToEntity.values());
/*    */   }
/*    */   
/*    */   public void add(T entity) {
/* 37 */     UUID uUID = entity.getUuid();
/* 38 */     if (this.uuidToEntity.containsKey(uUID)) {
/* 39 */       LOGGER.warn("Duplicate entity UUID {}: {}", uUID, entity); return;
/*    */     } 
/* 41 */     this.uuidToEntity.put(uUID, entity);
/* 42 */     this.idToEntity.put(entity.getId(), entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void remove(T entity) {
/* 47 */     this.uuidToEntity.remove(entity.getUuid());
/* 48 */     this.idToEntity.remove(entity.getId());
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public T get(int id) {
/* 53 */     return (T)this.idToEntity.get(id);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public T get(UUID uuid) {
/* 58 */     return this.uuidToEntity.get(uuid);
/*    */   }
/*    */   
/*    */   public int size() {
/* 62 */     return this.uuidToEntity.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityIndex.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
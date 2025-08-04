/*    */ package net.minecraft.world.entity;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.function.LazyIterationConsumer;
/*    */ import net.minecraft.util.math.Box;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SimpleEntityLookup<T extends EntityLike>
/*    */   implements EntityLookup<T>
/*    */ {
/*    */   private final EntityIndex<T> index;
/*    */   private final SectionedEntityCache<T> cache;
/*    */   
/*    */   public SimpleEntityLookup(EntityIndex<T> index, SectionedEntityCache<T> cache) {
/* 24 */     this.index = index;
/* 25 */     this.cache = cache;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public T get(int id) {
/* 31 */     return this.index.get(id);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public T get(UUID uuid) {
/* 37 */     return this.index.get(uuid);
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterable<T> iterate() {
/* 42 */     return this.index.iterate();
/*    */   }
/*    */ 
/*    */   
/*    */   public <U extends T> void forEach(TypeFilter<T, U> filter, LazyIterationConsumer<U> consumer) {
/* 47 */     this.index.forEach(filter, consumer);
/*    */   }
/*    */ 
/*    */   
/*    */   public void forEachIntersects(Box box, Consumer<T> action) {
/* 52 */     this.cache.forEachIntersects(box, LazyIterationConsumer.forConsumer(action));
/*    */   }
/*    */ 
/*    */   
/*    */   public <U extends T> void forEachIntersects(TypeFilter<T, U> filter, Box box, LazyIterationConsumer<U> consumer) {
/* 57 */     this.cache.forEachIntersects(filter, box, consumer);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\SimpleEntityLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
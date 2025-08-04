/*    */ package net.minecraft.world.entity;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.Collection;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.annotation.Debug;
/*    */ import net.minecraft.util.collection.TypeFilterableList;
/*    */ import net.minecraft.util.function.LazyIterationConsumer;
/*    */ import net.minecraft.util.math.Box;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityTrackingSection<T extends EntityLike>
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final TypeFilterableList<T> collection;
/*    */   private EntityTrackingStatus status;
/*    */   
/*    */   public EntityTrackingSection(Class<T> entityClass, EntityTrackingStatus status) {
/* 22 */     this.status = status;
/* 23 */     this.collection = new TypeFilterableList(entityClass);
/*    */   }
/*    */   
/*    */   public void add(T entity) {
/* 27 */     this.collection.add(entity);
/*    */   }
/*    */   
/*    */   public boolean remove(T entity) {
/* 31 */     return this.collection.remove(entity);
/*    */   }
/*    */   
/*    */   public LazyIterationConsumer.NextIteration forEach(Box box, LazyIterationConsumer<T> consumer) {
/* 35 */     for (EntityLike entityLike : this.collection) {
/* 36 */       if (entityLike.getBoundingBox().intersects(box) && consumer.accept(entityLike).shouldAbort()) {
/* 37 */         return LazyIterationConsumer.NextIteration.ABORT;
/*    */       }
/*    */     } 
/*    */     
/* 41 */     return LazyIterationConsumer.NextIteration.CONTINUE;
/*    */   }
/*    */   
/*    */   public <U extends T> LazyIterationConsumer.NextIteration forEach(TypeFilter<T, U> type, Box box, LazyIterationConsumer<? super U> consumer) {
/* 45 */     Collection<? extends T> collection = this.collection.getAllOfType(type.getBaseClass());
/* 46 */     if (collection.isEmpty()) {
/* 47 */       return LazyIterationConsumer.NextIteration.CONTINUE;
/*    */     }
/* 49 */     for (EntityLike entityLike1 : collection) {
/* 50 */       EntityLike entityLike2 = (EntityLike)type.downcast(entityLike1);
/* 51 */       if (entityLike2 != null && entityLike1.getBoundingBox().intersects(box) && consumer.accept(entityLike2).shouldAbort()) {
/* 52 */         return LazyIterationConsumer.NextIteration.ABORT;
/*    */       }
/*    */     } 
/*    */     
/* 56 */     return LazyIterationConsumer.NextIteration.CONTINUE;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 61 */     return this.collection.isEmpty();
/*    */   }
/*    */   
/*    */   public Stream<T> stream() {
/* 65 */     return this.collection.stream();
/*    */   }
/*    */   
/*    */   public EntityTrackingStatus getStatus() {
/* 69 */     return this.status;
/*    */   }
/*    */   
/*    */   public EntityTrackingStatus swapStatus(EntityTrackingStatus status) {
/* 73 */     EntityTrackingStatus entityTrackingStatus = this.status;
/* 74 */     this.status = status;
/* 75 */     return entityTrackingStatus;
/*    */   }
/*    */   
/*    */   @Debug
/*    */   public int size() {
/* 80 */     return this.collection.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityTrackingSection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
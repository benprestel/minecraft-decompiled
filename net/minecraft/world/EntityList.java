/*    */ package net.minecraft.world;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.entity.Entity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityList
/*    */ {
/*    */   private Int2ObjectMap<Entity> entities = (Int2ObjectMap<Entity>)new Int2ObjectLinkedOpenHashMap();
/*    */   private Int2ObjectMap<Entity> temp = (Int2ObjectMap<Entity>)new Int2ObjectLinkedOpenHashMap();
/*    */   @Nullable
/*    */   private Int2ObjectMap<Entity> iterating;
/*    */   
/*    */   private void ensureSafe() {
/* 30 */     if (this.iterating == this.entities) {
/* 31 */       this.temp.clear();
/*    */       
/* 33 */       for (ObjectIterator<Int2ObjectMap.Entry<Entity>> objectIterator = Int2ObjectMaps.fastIterable(this.entities).iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<Entity> entry = objectIterator.next();
/* 34 */         this.temp.put(entry.getIntKey(), entry.getValue()); }
/*    */ 
/*    */       
/* 37 */       Int2ObjectMap<Entity> int2ObjectMap = this.entities;
/* 38 */       this.entities = this.temp;
/* 39 */       this.temp = int2ObjectMap;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void add(Entity entity) {
/* 44 */     ensureSafe();
/* 45 */     this.entities.put(entity.getId(), entity);
/*    */   }
/*    */   
/*    */   public void remove(Entity entity) {
/* 49 */     ensureSafe();
/* 50 */     this.entities.remove(entity.getId());
/*    */   }
/*    */   
/*    */   public boolean has(Entity entity) {
/* 54 */     return this.entities.containsKey(entity.getId());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void forEach(Consumer<Entity> action) {
/* 69 */     if (this.iterating != null) {
/* 70 */       throw new UnsupportedOperationException("Only one concurrent iteration supported");
/*    */     }
/* 72 */     this.iterating = this.entities;
/*    */     
/*    */     try {
/* 75 */       for (ObjectIterator<Entity> objectIterator = this.entities.values().iterator(); objectIterator.hasNext(); ) { Entity entity = objectIterator.next();
/* 76 */         action.accept(entity); }
/*    */     
/*    */     } finally {
/* 79 */       this.iterating = null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\EntityList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
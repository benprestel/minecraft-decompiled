/*    */ package net.minecraft.block.spawner;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.math.Box;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Selector
/*    */ {
/*    */   public static final Selector IN_WORLD = new Selector()
/*    */     {
/*    */       public List<ServerPlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/* 60 */         return world.getPlayers(predicate);
/*    */       }
/*    */ 
/*    */       
/*    */       public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate) {
/* 65 */         return world.getEntitiesByType(typeFilter, box, predicate);
/*    */       }
/*    */     };
/*    */   
/*    */   List<? extends PlayerEntity> getPlayers(ServerWorld paramServerWorld, Predicate<? super PlayerEntity> paramPredicate);
/*    */   
/*    */   <T extends Entity> List<T> getEntities(ServerWorld paramServerWorld, TypeFilter<Entity, T> paramTypeFilter, Box paramBox, Predicate<? super T> paramPredicate);
/*    */   
/*    */   static Selector ofPlayer(PlayerEntity player) {
/* 74 */     return ofPlayers(List.of(player));
/*    */   }
/*    */   
/*    */   static Selector ofPlayers(List<PlayerEntity> players) {
/* 78 */     return new Selector(players)
/*    */       {
/*    */         public List<PlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/* 81 */           return this.field_48863.stream().filter(predicate).toList();
/*    */         }
/*    */ 
/*    */         
/*    */         public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate) {
/* 86 */           Objects.requireNonNull(typeFilter); return this.field_48863.stream().map(typeFilter::downcast).filter(Objects::nonNull).filter(predicate).toList();
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\EntityDetector$Selector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
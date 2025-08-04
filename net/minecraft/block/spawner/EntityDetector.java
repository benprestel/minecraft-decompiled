/*    */ package net.minecraft.block.spawner;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.RaycastContext;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public interface EntityDetector {
/*    */   public static final EntityDetector SURVIVAL_PLAYERS;
/*    */   public static final EntityDetector NON_SPECTATOR_PLAYERS;
/*    */   public static final EntityDetector SHEEP;
/*    */   
/*    */   static {
/* 25 */     SURVIVAL_PLAYERS = ((world, selector, center, radius, spawner) -> selector.getPlayers(world, ()).stream().filter(()).map(Entity::getUuid).toList());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     NON_SPECTATOR_PLAYERS = ((world, selector, center, radius, spawner) -> selector.getPlayers(world, ()).stream().filter(()).map(Entity::getUuid).toList()); SHEEP = ((world, selector, center, radius, spawner) -> {
/*    */         Box box = (new Box(center)).expand(radius);
/*    */         return selector.<Entity>getEntities(world, (TypeFilter<Entity, Entity>)EntityType.SHEEP, box, LivingEntity::isAlive).stream().filter(()).map(Entity::getUuid).toList();
/*    */       });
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
/*    */   private static boolean hasLineOfSight(World world, Vec3d pos, Vec3d entityEyePos) {
/* 50 */     BlockHitResult blockHitResult = world.raycast(new RaycastContext(entityEyePos, pos, RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, ShapeContext.absent()));
/*    */ 
/*    */     
/* 53 */     return (blockHitResult.getBlockPos().equals(BlockPos.ofFloored((Position)pos)) || blockHitResult.getType() == HitResult.Type.MISS);
/*    */   }
/*    */   
/*    */   List<UUID> detect(ServerWorld paramServerWorld, Selector paramSelector, BlockPos paramBlockPos, double paramDouble, boolean paramBoolean);
/*    */   
/*    */   class null implements Selector {
/*    */     public List<ServerPlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/* 60 */       return world.getPlayers(predicate);
/*    */     }
/*    */     
/*    */     public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate)
/*    */     {
/* 65 */       return world.getEntitiesByType(typeFilter, box, predicate); } } public static interface Selector { public static final Selector IN_WORLD = new Selector() { public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate) { return world.getEntitiesByType(typeFilter, box, predicate); }
/*    */         
/*    */         public List<ServerPlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/*    */           return world.getPlayers(predicate);
/*    */         } }
/*    */     ;
/*    */     List<? extends PlayerEntity> getPlayers(ServerWorld param1ServerWorld, Predicate<? super PlayerEntity> param1Predicate);
/*    */     <T extends Entity> List<T> getEntities(ServerWorld param1ServerWorld, TypeFilter<Entity, T> param1TypeFilter, Box param1Box, Predicate<? super T> param1Predicate);
/*    */     static Selector ofPlayer(PlayerEntity player) {
/* 74 */       return ofPlayers(List.of(player));
/*    */     }
/*    */     
/*    */     static Selector ofPlayers(List<PlayerEntity> players) {
/* 78 */       return new Selector(players)
/*    */         {
/*    */           public List<PlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/* 81 */             return this.field_48863.stream().filter(predicate).toList();
/*    */           }
/*    */           
/*    */           public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate)
/*    */           {
/* 86 */             Objects.requireNonNull(typeFilter); return this.field_48863.stream().map(typeFilter::downcast).filter(Objects::nonNull).filter(predicate).toList(); } }; } } class null implements Selector { null(List list) {} public <T extends Entity> List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate) { Objects.requireNonNull(typeFilter); return this.field_48863.stream().map(typeFilter::downcast).filter(Objects::nonNull).filter(predicate).toList(); }
/*    */ 
/*    */     
/*    */     public List<PlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate) {
/*    */       return this.field_48863.stream().filter(predicate).toList();
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\EntityDetector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
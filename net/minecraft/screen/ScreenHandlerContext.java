/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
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
/*    */ public interface ScreenHandlerContext
/*    */ {
/*    */   public static final ScreenHandlerContext EMPTY = new ScreenHandlerContext()
/*    */     {
/*    */       public <T> Optional<T> get(BiFunction<World, BlockPos, T> getter) {
/* 26 */         return Optional.empty();
/*    */       }
/*    */     };
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static ScreenHandlerContext create(World world, BlockPos pos) {
/* 34 */     return new ScreenHandlerContext(world, pos)
/*    */       {
/*    */         public <T> Optional<T> get(BiFunction<World, BlockPos, T> getter) {
/* 37 */           return Optional.of(getter.apply(this.field_17305, this.field_17306));
/*    */         }
/*    */       };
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
/*    */   <T> Optional<T> get(BiFunction<World, BlockPos, T> paramBiFunction);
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
/*    */   default <T> T get(BiFunction<World, BlockPos, T> getter, T defaultValue) {
/* 64 */     return get(getter).orElse(defaultValue);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default void run(BiConsumer<World, BlockPos> function) {
/* 72 */     get((world, pos) -> {
/*    */           biConsumer.accept(world, pos);
/*    */           return Optional.empty();
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ScreenHandlerContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
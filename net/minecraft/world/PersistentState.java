/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class PersistentState {
/*    */   private boolean dirty;
/*    */   
/*    */   public void markDirty() {
/* 11 */     setDirty(true);
/*    */   }
/*    */   
/*    */   public void setDirty(boolean dirty) {
/* 15 */     this.dirty = dirty;
/*    */   }
/*    */   
/*    */   public boolean isDirty() {
/* 19 */     return this.dirty;
/*    */   }
/*    */   public static final class Context extends Record { @Nullable
/*    */     private final ServerWorld world;
/*    */     public Context(ServerWorld world) {
/* 24 */       this(world, world.getSeed());
/*    */     }
/*    */     private final long worldSeed;
/*    */     public ServerWorld getWorldOrThrow() {
/* 28 */       return Objects.<ServerWorld>requireNonNull(this.world);
/*    */     }
/*    */     
/*    */     public Context(@Nullable ServerWorld serverWorld, long l) {
/*    */       this.world = serverWorld;
/*    */       this.worldSeed = l;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/PersistentState$Context;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/PersistentState$Context;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/PersistentState$Context;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/PersistentState$Context;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/PersistentState$Context;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/PersistentState$Context;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public ServerWorld world() {
/*    */       return this.world;
/*    */     }
/*    */     
/*    */     public long worldSeed() {
/*    */       return this.worldSeed;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\PersistentState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
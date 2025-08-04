/*    */ package net.minecraft.command;
/*    */ 
/*    */ public interface PermissionLevelSource {
/*    */   boolean hasPermissionLevel(int paramInt);
/*    */   
/*    */   default boolean hasElevatedPermissions() {
/*  7 */     return hasPermissionLevel(2);
/*    */   }
/*    */   
/*    */   public static final class PermissionLevelSourcePredicate<T extends PermissionLevelSource> extends Record implements PermissionLevelPredicate<T> {
/*    */     public boolean test(T permissionLevelSource) {
/* 12 */       return permissionLevelSource.hasPermissionLevel(this.requiredLevel);
/*    */     }
/*    */     
/*    */     private final int requiredLevel;
/*    */     
/*    */     public PermissionLevelSourcePredicate(int i) {
/*    */       this.requiredLevel = i;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/command/PermissionLevelSource$PermissionLevelSourcePredicate<TT;>;
/*    */     }
/*    */     
/*    */     public int requiredLevel() {
/*    */       return this.requiredLevel;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\PermissionLevelSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
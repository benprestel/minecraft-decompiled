/*    */ package net.minecraft.world.explosion;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public interface Explosion
/*    */ {
/*    */   static DamageSource createDamageSource(World world, @Nullable Entity source) {
/* 15 */     return world.getDamageSources().explosion(source, (Entity)getCausingEntity(source));
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   static LivingEntity getCausingEntity(@Nullable Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: astore_1
/*    */     //   2: iconst_0
/*    */     //   3: istore_2
/*    */     //   4: aload_1
/*    */     //   5: iload_2
/*    */     //   6: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*    */     //   11: tableswitch default -> 104, -1 -> 104, 0 -> 40, 1 -> 52, 2 -> 63
/*    */     //   40: aload_1
/*    */     //   41: checkcast net/minecraft/entity/TntEntity
/*    */     //   44: astore_3
/*    */     //   45: aload_3
/*    */     //   46: invokevirtual getOwner : ()Lnet/minecraft/entity/LivingEntity;
/*    */     //   49: goto -> 108
/*    */     //   52: aload_1
/*    */     //   53: checkcast net/minecraft/entity/LivingEntity
/*    */     //   56: astore #4
/*    */     //   58: aload #4
/*    */     //   60: goto -> 108
/*    */     //   63: aload_1
/*    */     //   64: checkcast net/minecraft/entity/projectile/ProjectileEntity
/*    */     //   67: astore #5
/*    */     //   69: aload #5
/*    */     //   71: invokevirtual getOwner : ()Lnet/minecraft/entity/Entity;
/*    */     //   74: astore #7
/*    */     //   76: aload #7
/*    */     //   78: instanceof net/minecraft/entity/LivingEntity
/*    */     //   81: ifeq -> 94
/*    */     //   84: aload #7
/*    */     //   86: checkcast net/minecraft/entity/LivingEntity
/*    */     //   89: astore #6
/*    */     //   91: goto -> 99
/*    */     //   94: iconst_3
/*    */     //   95: istore_2
/*    */     //   96: goto -> 4
/*    */     //   99: aload #6
/*    */     //   101: goto -> 108
/*    */     //   104: aconst_null
/*    */     //   105: goto -> 108
/*    */     //   108: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #20	-> 0
/*    */     //   #21	-> 40
/*    */     //   #22	-> 52
/*    */     //   #23	-> 63
/*    */     //   #24	-> 104
/*    */     //   #20	-> 108
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	109	0	entity	Lnet/minecraft/entity/Entity;
/*    */     //   45	7	3	tntEntity	Lnet/minecraft/entity/TntEntity;
/*    */     //   58	5	4	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*    */     //   69	35	5	projectileEntity	Lnet/minecraft/entity/projectile/ProjectileEntity;
/*    */     //   91	3	6	livingEntity2	Lnet/minecraft/entity/LivingEntity;
/*    */     //   99	5	6	livingEntity2	Lnet/minecraft/entity/LivingEntity;
/*    */   }
/*    */ 
/*    */   
/*    */   ServerWorld getWorld();
/*    */ 
/*    */   
/*    */   DestructionType getDestructionType();
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   LivingEntity getCausingEntity();
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   Entity getEntity();
/*    */   
/*    */   float getPower();
/*    */   
/*    */   Vec3d getPosition();
/*    */   
/*    */   boolean canTriggerBlocks();
/*    */   
/*    */   boolean preservesDecorativeEntities();
/*    */   
/*    */   public enum DestructionType
/*    */   {
/*    */     KEEP(false),
/*    */     DESTROY(true),
/*    */     DESTROY_WITH_DECAY(true),
/*    */     TRIGGER_BLOCK(false);
/*    */     private final boolean destroysBlocks;
/*    */     
/*    */     DestructionType(boolean destroysBlocks) {
/* 55 */       this.destroysBlocks = destroysBlocks;
/*    */     }
/*    */     
/*    */     public boolean destroysBlocks() {
/* 59 */       return this.destroysBlocks;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\Explosion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
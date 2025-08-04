/*     */ package net.minecraft.item;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class RangedWeaponItem extends Item {
/*     */   public static final Predicate<ItemStack> BOW_PROJECTILES;
/*     */   
/*     */   static {
/*  20 */     BOW_PROJECTILES = (stack -> stack.isIn(ItemTags.ARROWS));
/*  21 */     CROSSBOW_HELD_PROJECTILES = BOW_PROJECTILES.or(stack -> stack.isOf(Items.FIREWORK_ROCKET));
/*     */   } public static final Predicate<ItemStack> CROSSBOW_HELD_PROJECTILES;
/*     */   public RangedWeaponItem(Item.Settings settings) {
/*  24 */     super(settings);
/*     */   }
/*     */   
/*     */   public Predicate<ItemStack> getHeldProjectiles() {
/*  28 */     return getProjectiles();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ItemStack getHeldProjectile(LivingEntity entity, Predicate<ItemStack> predicate) {
/*  34 */     if (predicate.test(entity.getStackInHand(Hand.OFF_HAND))) {
/*  35 */       return entity.getStackInHand(Hand.OFF_HAND);
/*     */     }
/*  37 */     return predicate.test(entity.getStackInHand(Hand.MAIN_HAND)) ? entity.getStackInHand(Hand.MAIN_HAND) : ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void shootAll(ServerWorld world, LivingEntity shooter, Hand hand, ItemStack stack, List<ItemStack> projectiles, float speed, float divergence, boolean critical, @Nullable LivingEntity target) {
/*  54 */     float f = EnchantmentHelper.getProjectileSpread(world, stack, (Entity)shooter, 0.0F);
/*  55 */     float g = (projectiles.size() == 1) ? 0.0F : (2.0F * f / (projectiles.size() - 1));
/*  56 */     float h = ((projectiles.size() - 1) % 2) * g / 2.0F;
/*  57 */     float i = 1.0F;
/*     */     
/*  59 */     for (int j = 0; j < projectiles.size(); j++) {
/*  60 */       ItemStack itemStack = projectiles.get(j);
/*  61 */       if (!itemStack.isEmpty()) {
/*  62 */         float k = h + i * ((j + 1) / 2) * g;
/*  63 */         i = -i;
/*  64 */         int l = j;
/*  65 */         ProjectileEntity.spawn(
/*  66 */             createArrowEntity((World)world, shooter, stack, itemStack, critical), world, itemStack, projectile -> shoot(livingEntity, projectile, i, f, g, h, livingEntity2));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  71 */         stack.damage(getWeaponStackDamage(itemStack), shooter, LivingEntity.getSlotForHand(hand));
/*  72 */         if (stack.isEmpty()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected int getWeaponStackDamage(ItemStack projectile) {
/*  80 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ProjectileEntity createArrowEntity(World world, LivingEntity shooter, ItemStack weaponStack, ItemStack projectileStack, boolean critical) {
/*  88 */     Item item = projectileStack.getItem(); ArrowItem arrowItem = (ArrowItem)item, arrowItem2 = (item instanceof ArrowItem) ? arrowItem : (ArrowItem)Items.ARROW;
/*  89 */     PersistentProjectileEntity persistentProjectileEntity = arrowItem2.createArrow(world, projectileStack, shooter, weaponStack);
/*  90 */     if (critical) {
/*  91 */       persistentProjectileEntity.setCritical(true);
/*     */     }
/*     */     
/*  94 */     return (ProjectileEntity)persistentProjectileEntity;
/*     */   }
/*     */   
/*     */   protected static List<ItemStack> load(ItemStack stack, ItemStack projectileStack, LivingEntity shooter) {
/*  98 */     if (projectileStack.isEmpty()) {
/*  99 */       return List.of();
/*     */     }
/* 101 */     World world = shooter.getWorld(); ServerWorld serverWorld = (ServerWorld)world; int i = (world instanceof ServerWorld) ? EnchantmentHelper.getProjectileCount(serverWorld, stack, (Entity)shooter, 1) : 1;
/* 102 */     List<ItemStack> list = new ArrayList<>(i);
/* 103 */     ItemStack itemStack = projectileStack.copy();
/*     */     
/* 105 */     for (int j = 0; j < i; j++) {
/* 106 */       ItemStack itemStack2 = getProjectile(stack, (j == 0) ? projectileStack : itemStack, shooter, (j > 0));
/* 107 */       if (!itemStack2.isEmpty()) {
/* 108 */         list.add(itemStack2);
/*     */       }
/*     */     } 
/*     */     
/* 112 */     return list;
/*     */   }
/*     */   
/*     */   protected static ItemStack getProjectile(ItemStack stack, ItemStack projectileStack, LivingEntity shooter, boolean multishot) {
/*     */     // Byte code:
/*     */     //   0: iload_3
/*     */     //   1: ifne -> 43
/*     */     //   4: aload_2
/*     */     //   5: invokevirtual isInCreativeMode : ()Z
/*     */     //   8: ifne -> 43
/*     */     //   11: aload_2
/*     */     //   12: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   15: astore #6
/*     */     //   17: aload #6
/*     */     //   19: instanceof net/minecraft/server/world/ServerWorld
/*     */     //   22: ifeq -> 43
/*     */     //   25: aload #6
/*     */     //   27: checkcast net/minecraft/server/world/ServerWorld
/*     */     //   30: astore #5
/*     */     //   32: aload #5
/*     */     //   34: aload_0
/*     */     //   35: aload_1
/*     */     //   36: iconst_1
/*     */     //   37: invokestatic getAmmoUse : (Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;I)I
/*     */     //   40: goto -> 44
/*     */     //   43: iconst_0
/*     */     //   44: istore #4
/*     */     //   46: iload #4
/*     */     //   48: aload_1
/*     */     //   49: invokevirtual getCount : ()I
/*     */     //   52: if_icmple -> 59
/*     */     //   55: getstatic net/minecraft/item/ItemStack.EMPTY : Lnet/minecraft/item/ItemStack;
/*     */     //   58: areturn
/*     */     //   59: iload #4
/*     */     //   61: ifne -> 86
/*     */     //   64: aload_1
/*     */     //   65: iconst_1
/*     */     //   66: invokevirtual copyWithCount : (I)Lnet/minecraft/item/ItemStack;
/*     */     //   69: astore #5
/*     */     //   71: aload #5
/*     */     //   73: getstatic net/minecraft/component/DataComponentTypes.INTANGIBLE_PROJECTILE : Lnet/minecraft/component/ComponentType;
/*     */     //   76: getstatic net/minecraft/util/Unit.INSTANCE : Lnet/minecraft/util/Unit;
/*     */     //   79: invokevirtual set : (Lnet/minecraft/component/ComponentType;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   82: pop
/*     */     //   83: aload #5
/*     */     //   85: areturn
/*     */     //   86: aload_1
/*     */     //   87: iload #4
/*     */     //   89: invokevirtual split : (I)Lnet/minecraft/item/ItemStack;
/*     */     //   92: astore #5
/*     */     //   94: aload_1
/*     */     //   95: invokevirtual isEmpty : ()Z
/*     */     //   98: ifeq -> 123
/*     */     //   101: aload_2
/*     */     //   102: instanceof net/minecraft/entity/player/PlayerEntity
/*     */     //   105: ifeq -> 123
/*     */     //   108: aload_2
/*     */     //   109: checkcast net/minecraft/entity/player/PlayerEntity
/*     */     //   112: astore #6
/*     */     //   114: aload #6
/*     */     //   116: invokevirtual getInventory : ()Lnet/minecraft/entity/player/PlayerInventory;
/*     */     //   119: aload_1
/*     */     //   120: invokevirtual removeOne : (Lnet/minecraft/item/ItemStack;)V
/*     */     //   123: aload #5
/*     */     //   125: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #117	-> 0
/*     */     //   #120	-> 46
/*     */     //   #121	-> 55
/*     */     //   #122	-> 59
/*     */     //   #123	-> 64
/*     */     //   #124	-> 71
/*     */     //   #125	-> 83
/*     */     //   #127	-> 86
/*     */     //   #128	-> 94
/*     */     //   #129	-> 114
/*     */     //   #132	-> 123
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	126	0	stack	Lnet/minecraft/item/ItemStack;
/*     */     //   0	126	1	projectileStack	Lnet/minecraft/item/ItemStack;
/*     */     //   0	126	2	shooter	Lnet/minecraft/entity/LivingEntity;
/*     */     //   0	126	3	multishot	Z
/*     */     //   32	11	5	serverWorld	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   46	80	4	i	I
/*     */     //   71	15	5	itemStack	Lnet/minecraft/item/ItemStack;
/*     */     //   94	32	5	itemStack	Lnet/minecraft/item/ItemStack;
/*     */     //   114	9	6	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*     */   }
/*     */   
/*     */   public abstract Predicate<ItemStack> getProjectiles();
/*     */   
/*     */   public abstract int getRange();
/*     */   
/*     */   protected abstract void shoot(LivingEntity paramLivingEntity1, ProjectileEntity paramProjectileEntity, int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, @Nullable LivingEntity paramLivingEntity2);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\RangedWeaponItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
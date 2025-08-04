/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BowItem extends RangedWeaponItem {
/*     */   public static final int TICKS_PER_SECOND = 20;
/*     */   
/*     */   public BowItem(Item.Settings settings) {
/*  23 */     super(settings);
/*     */   }
/*     */   public static final int RANGE = 15;
/*     */   
/*     */   public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
/*  28 */     if (!(user instanceof PlayerEntity))
/*  29 */       return false; 
/*     */     PlayerEntity playerEntity = (PlayerEntity)user;
/*  31 */     ItemStack itemStack = playerEntity.getProjectileType(stack);
/*  32 */     if (itemStack.isEmpty()) {
/*  33 */       return false;
/*     */     }
/*  35 */     int i = getMaxUseTime(stack, user) - remainingUseTicks;
/*  36 */     float f = getPullProgress(i);
/*  37 */     if (f < 0.1D) {
/*  38 */       return false;
/*     */     }
/*  40 */     List<ItemStack> list = load(stack, itemStack, (LivingEntity)playerEntity);
/*  41 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!list.isEmpty()) {
/*  42 */         shootAll(serverWorld, (LivingEntity)playerEntity, playerEntity.getActiveHand(), stack, list, f * 3.0F, 1.0F, (f == 1.0F), null);
/*     */       } }
/*     */     
/*  45 */     world.playSound(null, playerEntity.getX(), playerEntity.getY(), playerEntity.getZ(), SoundEvents.ENTITY_ARROW_SHOOT, SoundCategory.PLAYERS, 1.0F, 1.0F / (world.getRandom().nextFloat() * 0.4F + 1.2F) + f * 0.5F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     playerEntity.incrementStat(Stats.USED.getOrCreateStat(this));
/*  56 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, @Nullable LivingEntity target) {
/*  64 */     projectile.setVelocity((Entity)shooter, shooter.getPitch(), shooter.getYaw() + yaw, 0.0F, speed, divergence);
/*     */   }
/*     */   
/*     */   public static float getPullProgress(int useTicks) {
/*  68 */     float f = useTicks / 20.0F;
/*  69 */     f = (f * f + f * 2.0F) / 3.0F;
/*  70 */     if (f > 1.0F) {
/*  71 */       f = 1.0F;
/*     */     }
/*     */     
/*  74 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/*  79 */     return 72000;
/*     */   }
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/*  84 */     return UseAction.BOW;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*  89 */     ItemStack itemStack = user.getStackInHand(hand);
/*  90 */     boolean bl = !user.getProjectileType(itemStack).isEmpty();
/*  91 */     if (user.isInCreativeMode() || bl) {
/*     */ 
/*     */       
/*  94 */       user.setCurrentHand(hand);
/*  95 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*     */     return (ActionResult)ActionResult.FAIL;
/*     */   }
/*     */   
/*     */   public Predicate<ItemStack> getProjectiles() {
/* 101 */     return BOW_PROJECTILES;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRange() {
/* 106 */     return 15;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BowItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.item;
/*     */ import java.util.List;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.ToolComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.TridentEntity;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class TridentItem extends Item implements ProjectileItem {
/*     */   public static final int MIN_DRAW_DURATION = 10;
/*     */   public static final float ATTACK_DAMAGE = 8.0F;
/*     */   public static final float THROW_SPEED = 2.5F;
/*     */   
/*     */   public TridentItem(Item.Settings settings) {
/*  38 */     super(settings);
/*     */   }
/*     */   
/*     */   public static AttributeModifiersComponent createAttributeModifiers() {
/*  42 */     return AttributeModifiersComponent.builder()
/*  43 */       .add(EntityAttributes.ATTACK_DAMAGE, new EntityAttributeModifier(BASE_ATTACK_DAMAGE_MODIFIER_ID, 8.0D, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  48 */       .add(EntityAttributes.ATTACK_SPEED, new EntityAttributeModifier(BASE_ATTACK_SPEED_MODIFIER_ID, -2.9000000953674316D, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  53 */       .build();
/*     */   }
/*     */   
/*     */   public static ToolComponent createToolComponent() {
/*  57 */     return new ToolComponent(List.of(), 1.0F, 2, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/*  62 */     return UseAction.SPEAR;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/*  67 */     return 72000;
/*     */   }
/*     */   
/*     */   public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
/*     */     PlayerEntity playerEntity;
/*  72 */     if (user instanceof PlayerEntity) { playerEntity = (PlayerEntity)user;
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
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 125 */       return false; }  int i = getMaxUseTime(stack, user) - remainingUseTicks; if (i < 10)
/*     */       return false;  float f = EnchantmentHelper.getTridentSpinAttackStrength(stack, (LivingEntity)playerEntity); if (f > 0.0F && !playerEntity.isTouchingWaterOrRain())
/*     */       return false;  if (stack.willBreakNextUse())
/*     */       return false;  RegistryEntry<SoundEvent> registryEntry = EnchantmentHelper.getEffect(stack, EnchantmentEffectComponentTypes.TRIDENT_SOUND).orElse(SoundEvents.ITEM_TRIDENT_THROW); playerEntity.incrementStat(Stats.USED.getOrCreateStat(this)); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; stack.damage(1, playerEntity); if (f == 0.0F) { ItemStack itemStack = stack.splitUnlessCreative(1, (LivingEntity)playerEntity); TridentEntity tridentEntity = (TridentEntity)ProjectileEntity.spawnWithVelocity(TridentEntity::new, serverWorld, itemStack, (LivingEntity)playerEntity, 0.0F, 2.5F, 1.0F); if (playerEntity.isInCreativeMode())
/*     */           tridentEntity.pickupType = PersistentProjectileEntity.PickupPermission.CREATIVE_ONLY;  world.playSoundFromEntity(null, (Entity)tridentEntity, (SoundEvent)registryEntry.value(), SoundCategory.PLAYERS, 1.0F, 1.0F); return true; }  }  if (f > 0.0F) { float g = playerEntity.getYaw(); float h = playerEntity.getPitch(); float j = -MathHelper.sin(g * 0.017453292F) * MathHelper.cos(h * 0.017453292F); float k = -MathHelper.sin(h * 0.017453292F); float l = MathHelper.cos(g * 0.017453292F) * MathHelper.cos(h * 0.017453292F); float m = MathHelper.sqrt(j * j + k * k + l * l); j *= f / m; k *= f / m; l *= f / m; playerEntity.addVelocity(j, k, l); playerEntity.useRiptide(20, 8.0F, stack); if (playerEntity.isOnGround()) { float n = 1.1999999F; playerEntity.move(MovementType.SELF, new Vec3d(0.0D, 1.1999999284744263D, 0.0D)); }
/*     */        world.playSoundFromEntity(null, (Entity)playerEntity, (SoundEvent)registryEntry.value(), SoundCategory.PLAYERS, 1.0F, 1.0F); return true; }
/* 131 */      return false; } public ActionResult use(World world, PlayerEntity user, Hand hand) { ItemStack itemStack = user.getStackInHand(hand);
/* 132 */     if (itemStack.willBreakNextUse())
/* 133 */       return (ActionResult)ActionResult.FAIL; 
/* 134 */     if (EnchantmentHelper.getTridentSpinAttackStrength(itemStack, (LivingEntity)user) > 0.0F && !user.isTouchingWaterOrRain()) {
/* 135 */       return (ActionResult)ActionResult.FAIL;
/*     */     }
/* 137 */     user.setCurrentHand(hand);
/* 138 */     return (ActionResult)ActionResult.CONSUME; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 144 */     TridentEntity tridentEntity = new TridentEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack.copyWithCount(1));
/* 145 */     tridentEntity.pickupType = PersistentProjectileEntity.PickupPermission.ALLOWED;
/* 146 */     return (ProjectileEntity)tridentEntity;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\TridentItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
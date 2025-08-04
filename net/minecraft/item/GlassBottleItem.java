/*    */ package net.minecraft.item;
/*    */ import java.util.List;
/*    */ import net.minecraft.advancement.criterion.Criteria;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.entity.AreaEffectCloudEntity;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.potion.Potions;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.RaycastContext;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class GlassBottleItem extends Item {
/*    */   public GlassBottleItem(Item.Settings settings) {
/* 26 */     super(settings);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 34 */     List<AreaEffectCloudEntity> list = world.getEntitiesByClass(AreaEffectCloudEntity.class, user.getBoundingBox().expand(2.0D), entity -> (entity != null && entity.isAlive() && entity.getOwner() instanceof net.minecraft.entity.boss.dragon.EnderDragonEntity));
/*    */     
/* 36 */     ItemStack itemStack = user.getStackInHand(hand);
/* 37 */     if (!list.isEmpty()) {
/* 38 */       AreaEffectCloudEntity areaEffectCloudEntity = list.get(0);
/* 39 */       areaEffectCloudEntity.setRadius(areaEffectCloudEntity.getRadius() - 0.5F);
/* 40 */       world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ITEM_BOTTLE_FILL_DRAGONBREATH, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/* 41 */       world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.FLUID_PICKUP, user.getPos());
/* 42 */       if (user instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)user;
/* 43 */         Criteria.PLAYER_INTERACTED_WITH_ENTITY.trigger(serverPlayerEntity, itemStack, (Entity)areaEffectCloudEntity); }
/*    */ 
/*    */       
/* 46 */       return (ActionResult)ActionResult.SUCCESS.withNewHandStack(fill(itemStack, user, new ItemStack(Items.DRAGON_BREATH)));
/*    */     } 
/* 48 */     BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
/* 49 */     if (blockHitResult.getType() == HitResult.Type.MISS) {
/* 50 */       return (ActionResult)ActionResult.PASS;
/*    */     }
/* 52 */     if (blockHitResult.getType() == HitResult.Type.BLOCK) {
/* 53 */       BlockPos blockPos = blockHitResult.getBlockPos();
/* 54 */       if (!world.canEntityModifyAt((Entity)user, blockPos)) {
/* 55 */         return (ActionResult)ActionResult.PASS;
/*    */       }
/*    */       
/* 58 */       if (world.getFluidState(blockPos).isIn(FluidTags.WATER)) {
/* 59 */         world.playSound((Entity)user, user.getX(), user.getY(), user.getZ(), SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/* 60 */         world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.FLUID_PICKUP, blockPos);
/* 61 */         return (ActionResult)ActionResult.SUCCESS.withNewHandStack(fill(itemStack, user, PotionContentsComponent.createStack(Items.POTION, Potions.WATER)));
/*    */       } 
/*    */     } 
/*    */     
/* 65 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ItemStack fill(ItemStack stack, PlayerEntity player, ItemStack outputStack) {
/* 71 */     player.incrementStat(Stats.USED.getOrCreateStat(this));
/* 72 */     return ItemUsage.exchangeStack(stack, player, outputStack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\GlassBottleItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
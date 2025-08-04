/*    */ package net.minecraft.entity.effect;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.StringHelper;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class StatusEffectUtil {
/*    */   public static Text getDurationText(StatusEffectInstance effect, float multiplier, float tickRate) {
/* 17 */     if (effect.isInfinite()) {
/* 18 */       return (Text)Text.translatable("effect.duration.infinite");
/*    */     }
/* 20 */     int i = MathHelper.floor(effect.getDuration() * multiplier);
/* 21 */     return (Text)Text.literal(StringHelper.formatTicks(i, tickRate));
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean hasHaste(LivingEntity entity) {
/* 26 */     return (entity.hasStatusEffect(StatusEffects.HASTE) || entity.hasStatusEffect(StatusEffects.CONDUIT_POWER));
/*    */   }
/*    */   
/*    */   public static int getHasteAmplifier(LivingEntity entity) {
/* 30 */     int i = 0, j = 0;
/*    */     
/* 32 */     if (entity.hasStatusEffect(StatusEffects.HASTE)) {
/* 33 */       i = entity.getStatusEffect(StatusEffects.HASTE).getAmplifier();
/*    */     }
/*    */     
/* 36 */     if (entity.hasStatusEffect(StatusEffects.CONDUIT_POWER)) {
/* 37 */       j = entity.getStatusEffect(StatusEffects.CONDUIT_POWER).getAmplifier();
/*    */     }
/*    */     
/* 40 */     return Math.max(i, j);
/*    */   }
/*    */   
/*    */   public static boolean hasWaterBreathing(LivingEntity entity) {
/* 44 */     return (entity.hasStatusEffect(StatusEffects.WATER_BREATHING) || entity.hasStatusEffect(StatusEffects.CONDUIT_POWER));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static List<ServerPlayerEntity> addEffectToPlayersWithinDistance(ServerWorld world, @Nullable Entity entity, Vec3d origin, double range, StatusEffectInstance statusEffectInstance, int duration) {
/* 50 */     RegistryEntry<StatusEffect> registryEntry = statusEffectInstance.getEffectType();
/* 51 */     List<ServerPlayerEntity> list = world.getPlayers(player -> 
/* 52 */         (player.interactionManager.isSurvivalLike() && (entity == null || !entity.isTeammate((Entity)player)) && vec3d.isInRange((Position)player.getPos(), d) && (!player.hasStatusEffect(registryEntry) || player.getStatusEffect(registryEntry).getAmplifier() < statusEffectInstance.getAmplifier() || player.getStatusEffect(registryEntry).isDurationBelow(i - 1))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 61 */     list.forEach(player -> player.addStatusEffect(new StatusEffectInstance(statusEffectInstance), entity));
/* 62 */     return list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\StatusEffectUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
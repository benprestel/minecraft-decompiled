/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.NavigationConditions;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractPiglinEntity extends HostileEntity {
/*     */   protected static final TrackedData<Boolean> IMMUNE_TO_ZOMBIFICATION = DataTracker.registerData(AbstractPiglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   public static final int TIME_TO_ZOMBIFY = 300;
/*     */   private static final boolean DEFAULT_IS_IMMUNE_TO_ZOMBIFICATION = false;
/*     */   private static final boolean field_60362 = true;
/*     */   private static final int DEFAULT_TIME_IN_OVERWORLD = 0;
/*     */   protected int timeInOverworld;
/*     */   
/*     */   public AbstractPiglinEntity(EntityType<? extends AbstractPiglinEntity> entityType, World world) {
/*  31 */     super((EntityType)entityType, world); this.timeInOverworld = 0;
/*  32 */     setCanPickUpLoot(true);
/*  33 */     setCanPathThroughDoors();
/*  34 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 16.0F);
/*  35 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
/*     */   }
/*     */   
/*     */   private void setCanPathThroughDoors() {
/*  39 */     if (NavigationConditions.hasMobNavigation(this)) {
/*  40 */       getNavigation().setCanOpenDoors(true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setImmuneToZombification(boolean immuneToZombification) {
/*  47 */     getDataTracker().set(IMMUNE_TO_ZOMBIFICATION, Boolean.valueOf(immuneToZombification));
/*     */   }
/*     */   
/*     */   protected boolean isImmuneToZombification() {
/*  51 */     return ((Boolean)getDataTracker().get(IMMUNE_TO_ZOMBIFICATION)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  56 */     super.initDataTracker(builder);
/*  57 */     builder.add(IMMUNE_TO_ZOMBIFICATION, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  62 */     super.writeCustomData(view);
/*  63 */     view.putBoolean("IsImmuneToZombification", isImmuneToZombification());
/*  64 */     view.putInt("TimeInOverworld", this.timeInOverworld);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  69 */     super.readCustomData(view);
/*  70 */     setCanPickUpLoot(view.getBoolean("CanPickUpLoot", true));
/*  71 */     setImmuneToZombification(view.getBoolean("IsImmuneToZombification", false));
/*  72 */     this.timeInOverworld = view.getInt("TimeInOverworld", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  77 */     super.mobTick(world);
/*  78 */     if (shouldZombify()) {
/*  79 */       this.timeInOverworld++;
/*     */     } else {
/*  81 */       this.timeInOverworld = 0;
/*     */     } 
/*     */     
/*  84 */     if (this.timeInOverworld > 300) {
/*  85 */       playZombificationSound();
/*  86 */       zombify(world);
/*     */     } 
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setTimeInOverworld(int timeInOverworld) {
/*  92 */     this.timeInOverworld = timeInOverworld;
/*     */   }
/*     */   
/*     */   public boolean shouldZombify() {
/*  96 */     return (!getWorld().getDimension().piglinSafe() && !isImmuneToZombification() && !isAiDisabled());
/*     */   }
/*     */   
/*     */   protected void zombify(ServerWorld world) {
/* 100 */     convertTo(EntityType.ZOMBIFIED_PIGLIN, 
/*     */         
/* 102 */         EntityConversionContext.create(this, true, true), zombifiedPiglin -> zombifiedPiglin.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAdult() {
/* 108 */     return !isBaby();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 116 */     return getTargetInBrain();
/*     */   }
/*     */   
/*     */   protected boolean isHoldingTool() {
/* 120 */     return getMainHandStack().contains(DataComponentTypes.TOOL);
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAmbientSound() {
/* 125 */     if (PiglinBrain.hasIdleActivity(this)) {
/* 126 */       super.playAmbientSound();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 132 */     super.sendAiDebugData();
/* 133 */     DebugInfoSender.sendBrainDebugData(this);
/*     */   }
/*     */   
/*     */   protected abstract boolean canHunt();
/*     */   
/*     */   public abstract PiglinActivity getActivity();
/*     */   
/*     */   protected abstract void playZombificationSound();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\AbstractPiglinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import java.lang.reflect.Constructor;
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ 
/*    */ public class PhaseType<T extends Phase> {
/*    */   private static PhaseType<?>[] types = (PhaseType<?>[])new PhaseType[0];
/*    */   public static final PhaseType<HoldingPatternPhase> HOLDING_PATTERN = register(HoldingPatternPhase.class, "HoldingPattern");
/*    */   public static final PhaseType<StrafePlayerPhase> STRAFE_PLAYER = register(StrafePlayerPhase.class, "StrafePlayer");
/*    */   public static final PhaseType<LandingApproachPhase> LANDING_APPROACH = register(LandingApproachPhase.class, "LandingApproach");
/*    */   public static final PhaseType<LandingPhase> LANDING = register(LandingPhase.class, "Landing");
/*    */   public static final PhaseType<TakeoffPhase> TAKEOFF = register(TakeoffPhase.class, "Takeoff");
/*    */   public static final PhaseType<SittingFlamingPhase> SITTING_FLAMING = register(SittingFlamingPhase.class, "SittingFlaming");
/*    */   public static final PhaseType<SittingScanningPhase> SITTING_SCANNING = register(SittingScanningPhase.class, "SittingScanning");
/*    */   public static final PhaseType<SittingAttackingPhase> SITTING_ATTACKING = register(SittingAttackingPhase.class, "SittingAttacking");
/*    */   public static final PhaseType<ChargingPlayerPhase> CHARGING_PLAYER = register(ChargingPlayerPhase.class, "ChargingPlayer");
/*    */   public static final PhaseType<DyingPhase> DYING = register(DyingPhase.class, "Dying");
/*    */   public static final PhaseType<HoverPhase> HOVER = register(HoverPhase.class, "Hover");
/*    */   private final Class<? extends Phase> phaseClass;
/*    */   private final int id;
/*    */   private final String name;
/*    */   
/*    */   private PhaseType(int id, Class<? extends Phase> phaseClass, String name) {
/* 25 */     this.id = id;
/* 26 */     this.phaseClass = phaseClass;
/* 27 */     this.name = name;
/*    */   }
/*    */   
/*    */   public Phase create(EnderDragonEntity dragon) {
/*    */     try {
/* 32 */       Constructor<? extends Phase> constructor = getConstructor();
/* 33 */       return constructor.newInstance(new Object[] { dragon });
/* 34 */     } catch (Exception exception) {
/* 35 */       throw new Error(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   protected Constructor<? extends Phase> getConstructor() throws NoSuchMethodException {
/* 40 */     return this.phaseClass.getConstructor(new Class[] { EnderDragonEntity.class });
/*    */   }
/*    */   
/*    */   public int getTypeId() {
/* 44 */     return this.id;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 48 */     return this.name + " (#" + this.name + ")";
/*    */   }
/*    */   
/*    */   public static PhaseType<?> getFromId(int id) {
/* 52 */     return (id < 0 || id >= types.length) ? HOLDING_PATTERN : types[id];
/*    */   }
/*    */   
/*    */   public static int count() {
/* 56 */     return types.length;
/*    */   }
/*    */   
/*    */   private static <T extends Phase> PhaseType<T> register(Class<T> phaseClass, String name) {
/* 60 */     PhaseType<T> phaseType = new PhaseType<>(types.length, phaseClass, name);
/* 61 */     types = (PhaseType<?>[])Arrays.<PhaseType>copyOf((PhaseType[])types, types.length + 1);
/* 62 */     types[phaseType.getTypeId()] = phaseType;
/* 63 */     return phaseType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\PhaseType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
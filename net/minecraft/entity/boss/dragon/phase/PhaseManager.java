/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class PhaseManager {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final EnderDragonEntity dragon;
/*    */   private final Phase[] phases;
/*    */   @Nullable
/*    */   private Phase current;
/*    */   
/*    */   public PhaseManager(EnderDragonEntity dragon) {
/* 16 */     this.phases = new Phase[PhaseType.count()]; this.dragon = dragon;
/* 17 */     setPhase(PhaseType.HOVER);
/*    */   }
/*    */   
/*    */   public void setPhase(PhaseType<?> type) {
/* 21 */     if (this.current != null && type == this.current.getType())
/* 22 */       return;  if (this.current != null) {
/* 23 */       this.current.endPhase();
/*    */     }
/*    */     
/* 26 */     this.current = create(type);
/* 27 */     if (!(this.dragon.getWorld()).isClient) {
/* 28 */       this.dragon.getDataTracker().set(EnderDragonEntity.PHASE_TYPE, Integer.valueOf(type.getTypeId()));
/*    */     }
/*    */     
/* 31 */     LOGGER.debug("Dragon is now in phase {} on the {}", type, (this.dragon.getWorld()).isClient ? "client" : "server");
/* 32 */     this.current.beginPhase();
/*    */   }
/*    */ 
/*    */   
/*    */   public Phase getCurrent() {
/* 37 */     return this.current;
/*    */   }
/*    */   
/*    */   public <T extends Phase> T create(PhaseType<T> type) {
/* 41 */     int i = type.getTypeId();
/* 42 */     if (this.phases[i] == null) {
/* 43 */       this.phases[i] = type.create(this.dragon);
/*    */     }
/*    */     
/* 46 */     return (T)this.phases[i];
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\PhaseManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.entity.passive;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.storage.NbtWriteView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.world.World;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public abstract class TameableShoulderEntity extends TameableEntity {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final int READY_TO_SIT_COOLDOWN = 100;
/*    */   private int ticks;
/*    */   
/*    */   protected TameableShoulderEntity(EntityType<? extends TameableShoulderEntity> entityType, World world) {
/* 17 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public boolean mountOnto(ServerPlayerEntity player) {
/* 21 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getErrorReporterContext(), LOGGER); 
/* 22 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)getRegistryManager());
/* 23 */       writeData((WriteView)nbtWriteView);
/* 24 */       nbtWriteView.putString("id", getSavedEntityId());
/* 25 */       if (player.addShoulderEntity(nbtWriteView.getNbt()))
/* 26 */       { discard();
/* 27 */         boolean bool = true;
/*    */ 
/*    */ 
/*    */         
/* 31 */         logging.close(); return bool; }  logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 36 */     this.ticks++;
/* 37 */     super.tick();
/*    */   }
/*    */   
/*    */   public boolean isReadyToSitOnPlayer() {
/* 41 */     return (this.ticks > 100);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TameableShoulderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
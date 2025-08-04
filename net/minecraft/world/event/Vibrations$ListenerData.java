/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.world.event.listener.Vibration;
/*     */ import net.minecraft.world.event.listener.VibrationSelector;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public final class ListenerData
/*     */ {
/*     */   public static Codec<ListenerData> CODEC;
/*     */   public static final String LISTENER_NBT_KEY = "listener";
/*     */   @Nullable
/*     */   Vibration vibration;
/*     */   private int delay;
/*     */   final VibrationSelector vibrationSelector;
/*     */   private boolean spawnParticle;
/*     */   
/*     */   static {
/* 186 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Vibration.CODEC.lenientOptionalFieldOf("event").forGetter(()), (App)VibrationSelector.CODEC.fieldOf("selector").forGetter(ListenerData::getSelector), (App)Codecs.NON_NEGATIVE_INT.fieldOf("event_delay").orElse(Integer.valueOf(0)).forGetter(ListenerData::getDelay)).apply((Applicative)instance, ()));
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
/*     */   private ListenerData(@Nullable Vibration vibration, VibrationSelector vibrationSelector, int delay, boolean spawnParticle) {
/* 201 */     this.vibration = vibration;
/* 202 */     this.delay = delay;
/* 203 */     this.vibrationSelector = vibrationSelector;
/* 204 */     this.spawnParticle = spawnParticle;
/*     */   }
/*     */   
/*     */   public ListenerData() {
/* 208 */     this(null, new VibrationSelector(), 0, false);
/*     */   }
/*     */   
/*     */   public VibrationSelector getSelector() {
/* 212 */     return this.vibrationSelector;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Vibration getVibration() {
/* 217 */     return this.vibration;
/*     */   }
/*     */   
/*     */   public void setVibration(@Nullable Vibration vibration) {
/* 221 */     this.vibration = vibration;
/*     */   }
/*     */   
/*     */   public int getDelay() {
/* 225 */     return this.delay;
/*     */   }
/*     */   
/*     */   public void setDelay(int delay) {
/* 229 */     this.delay = delay;
/*     */   }
/*     */   
/*     */   public void tickDelay() {
/* 233 */     this.delay = Math.max(0, this.delay - 1);
/*     */   }
/*     */   
/*     */   public boolean shouldSpawnParticle() {
/* 237 */     return this.spawnParticle;
/*     */   }
/*     */   
/*     */   public void setSpawnParticle(boolean spawnParticle) {
/* 241 */     this.spawnParticle = spawnParticle;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\Vibrations$ListenerData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
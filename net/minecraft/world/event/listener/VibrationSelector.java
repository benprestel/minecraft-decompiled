/*    */ package net.minecraft.world.event.listener;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.world.event.Vibrations;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ 
/*    */ public class VibrationSelector {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Vibration.CODEC.lenientOptionalFieldOf("event").forGetter(()), (App)Codec.LONG.fieldOf("tick").forGetter(())).apply((Applicative)instance, VibrationSelector::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<VibrationSelector> CODEC;
/*    */   
/*    */   private Optional<Pair<Vibration, Long>> current;
/*    */   
/*    */   public VibrationSelector(Optional<Vibration> vibration, long tick) {
/* 23 */     this.current = vibration.map(vibration2 -> Pair.of(vibration2, Long.valueOf(l)));
/*    */   }
/*    */   
/*    */   public VibrationSelector() {
/* 27 */     this.current = Optional.empty();
/*    */   }
/*    */   
/*    */   public void tryAccept(Vibration vibration, long tick) {
/* 31 */     if (shouldSelect(vibration, tick)) {
/* 32 */       this.current = Optional.of(Pair.of(vibration, Long.valueOf(tick)));
/*    */     }
/*    */   }
/*    */   
/*    */   private boolean shouldSelect(Vibration vibration, long tick) {
/* 37 */     if (this.current.isEmpty()) {
/* 38 */       return true;
/*    */     }
/* 40 */     Pair<Vibration, Long> pair = this.current.get();
/* 41 */     long l = ((Long)pair.getRight()).longValue();
/* 42 */     if (tick != l) {
/* 43 */       return false;
/*    */     }
/* 45 */     Vibration vibration2 = (Vibration)pair.getLeft();
/* 46 */     if (vibration.distance() < vibration2.distance()) {
/* 47 */       return true;
/*    */     }
/* 49 */     if (vibration.distance() > vibration2.distance())
/* 50 */       return false; 
/* 51 */     return (Vibrations.getFrequency(vibration.gameEvent()) > Vibrations.getFrequency(vibration2.gameEvent()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Optional<Vibration> getVibrationToTick(long currentTick) {
/* 58 */     if (this.current.isEmpty()) {
/* 59 */       return Optional.empty();
/*    */     }
/* 61 */     return (((Long)((Pair)this.current.get()).getRight()).longValue() < currentTick) ? Optional.of((Vibration)((Pair)this.current.get()).getLeft()) : Optional.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 66 */     this.current = Optional.empty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\VibrationSelector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
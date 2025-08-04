/*    */ package net.minecraft.entity.ai.brain;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.annotation.Debug;
/*    */ 
/*    */ public class Memory<T> {
/*    */   private final T value;
/*    */   
/*    */   public Memory(T value, long expiry) {
/* 13 */     this.value = value;
/* 14 */     this.expiry = expiry;
/*    */   }
/*    */   private long expiry;
/*    */   public void tick() {
/* 18 */     if (isTimed()) {
/* 19 */       this.expiry--;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> Memory<T> permanent(T value) {
/* 27 */     return new Memory<>(value, Long.MAX_VALUE);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> Memory<T> timed(T value, long expiry) {
/* 34 */     return new Memory<>(value, expiry);
/*    */   }
/*    */   
/*    */   public long getExpiry() {
/* 38 */     return this.expiry;
/*    */   }
/*    */   
/*    */   public T getValue() {
/* 42 */     return this.value;
/*    */   }
/*    */   
/*    */   public boolean isExpired() {
/* 46 */     return (this.expiry <= 0L);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 50 */     return String.valueOf(this.value) + String.valueOf(this.value);
/*    */   }
/*    */   
/*    */   @Debug
/*    */   public boolean isTimed() {
/* 55 */     return (this.expiry != Long.MAX_VALUE);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T> Codec<Memory<T>> createCodec(Codec<T> codec) {
/* 60 */     return RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("value").forGetter(()), (App)Codec.LONG.lenientOptionalFieldOf("ttl").forGetter(())).apply((Applicative)instance, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\Memory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
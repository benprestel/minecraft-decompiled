/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class WolfSoundVariants {
/*    */   public static final RegistryKey<WolfSoundVariant> CLASSIC = of(Type.CLASSIC);
/*    */   public static final RegistryKey<WolfSoundVariant> PUGLIN = of(Type.PUGLIN);
/*    */   public static final RegistryKey<WolfSoundVariant> SAD = of(Type.SAD);
/*    */   public static final RegistryKey<WolfSoundVariant> ANGRY = of(Type.ANGRY);
/*    */   public static final RegistryKey<WolfSoundVariant> GRUMPY = of(Type.GRUMPY);
/*    */   public static final RegistryKey<WolfSoundVariant> BIG = of(Type.BIG);
/*    */   public static final RegistryKey<WolfSoundVariant> CUTE = of(Type.CUTE);
/*    */   
/*    */   private static RegistryKey<WolfSoundVariant> of(Type type) {
/* 22 */     return RegistryKey.of(RegistryKeys.WOLF_SOUND_VARIANT, Identifier.ofVanilla(type.getId()));
/*    */   }
/*    */   
/*    */   public static void bootstrap(Registerable<WolfSoundVariant> registry) {
/* 26 */     register(registry, CLASSIC, Type.CLASSIC);
/* 27 */     register(registry, PUGLIN, Type.PUGLIN);
/* 28 */     register(registry, SAD, Type.SAD);
/* 29 */     register(registry, ANGRY, Type.ANGRY);
/* 30 */     register(registry, GRUMPY, Type.GRUMPY);
/* 31 */     register(registry, BIG, Type.BIG);
/* 32 */     register(registry, CUTE, Type.CUTE);
/*    */   }
/*    */   
/*    */   private static void register(Registerable<WolfSoundVariant> registry, RegistryKey<WolfSoundVariant> key, Type type) {
/* 36 */     registry.register(key, SoundEvents.WOLF_SOUNDS.get(type));
/*    */   }
/*    */ 
/*    */   
/*    */   public enum Type
/*    */   {
/*    */     CLASSIC("classic", ""),
/*    */     PUGLIN("puglin", "_puglin"),
/*    */     SAD("sad", "_sad"),
/*    */     ANGRY("angry", "_angry"),
/*    */     GRUMPY("grumpy", "_grumpy"),
/*    */     BIG("big", "_big"),
/*    */     CUTE("cute", "_cute");
/*    */     
/*    */     private final String id;
/*    */     
/*    */     private final String suffix;
/*    */ 
/*    */     
/*    */     Type(String id, String suffix) {
/* 56 */       this.id = id;
/* 57 */       this.suffix = suffix;
/*    */     }
/*    */     
/*    */     public String getId() {
/* 61 */       return this.id;
/*    */     }
/*    */     
/*    */     public String getSoundEventSuffix() {
/* 65 */       return this.suffix; } } public static RegistryEntry<WolfSoundVariant> select(DynamicRegistryManager registries, Random random) { return registries.getOrThrow(RegistryKeys.WOLF_SOUND_VARIANT).getRandom(random).orElseThrow(); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfSoundVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
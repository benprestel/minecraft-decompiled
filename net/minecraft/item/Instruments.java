/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public interface Instruments {
/*    */   public static final int GOAT_HORN_RANGE = 256;
/*    */   public static final float GOAT_HORN_USE_DURATION = 7.0F;
/*    */   public static final RegistryKey<Instrument> PONDER_GOAT_HORN = of("ponder_goat_horn");
/*    */   public static final RegistryKey<Instrument> SING_GOAT_HORN = of("sing_goat_horn");
/*    */   public static final RegistryKey<Instrument> SEEK_GOAT_HORN = of("seek_goat_horn");
/*    */   public static final RegistryKey<Instrument> FEEL_GOAT_HORN = of("feel_goat_horn");
/*    */   public static final RegistryKey<Instrument> ADMIRE_GOAT_HORN = of("admire_goat_horn");
/*    */   public static final RegistryKey<Instrument> CALL_GOAT_HORN = of("call_goat_horn");
/*    */   public static final RegistryKey<Instrument> YEARN_GOAT_HORN = of("yearn_goat_horn");
/*    */   public static final RegistryKey<Instrument> DREAM_GOAT_HORN = of("dream_goat_horn");
/*    */   
/*    */   private static RegistryKey<Instrument> of(String id) {
/* 27 */     return RegistryKey.of(RegistryKeys.INSTRUMENT, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   static void bootstrap(Registerable<Instrument> registry) {
/* 31 */     register(registry, PONDER_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(0), 7.0F, 256.0F);
/* 32 */     register(registry, SING_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(1), 7.0F, 256.0F);
/* 33 */     register(registry, SEEK_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(2), 7.0F, 256.0F);
/* 34 */     register(registry, FEEL_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(3), 7.0F, 256.0F);
/* 35 */     register(registry, ADMIRE_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(4), 7.0F, 256.0F);
/* 36 */     register(registry, CALL_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(5), 7.0F, 256.0F);
/* 37 */     register(registry, YEARN_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(6), 7.0F, 256.0F);
/* 38 */     register(registry, DREAM_GOAT_HORN, (RegistryEntry<SoundEvent>)SoundEvents.GOAT_HORN_SOUNDS.get(7), 7.0F, 256.0F);
/*    */   }
/*    */   
/*    */   static void register(Registerable<Instrument> registry, RegistryKey<Instrument> key, RegistryEntry<SoundEvent> sound, float useDuration, float range) {
/* 42 */     MutableText mutableText = Text.translatable(Util.createTranslationKey("instrument", key.getValue()));
/* 43 */     registry.register(key, new Instrument(sound, useDuration, range, (Text)mutableText));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\Instruments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
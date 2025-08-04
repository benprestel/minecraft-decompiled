/*    */ package net.minecraft.sound;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class MusicType {
/*    */   private static final int MENU_MIN_DELAY = 20;
/*    */   private static final int MENU_MAX_DELAY = 600;
/*    */   private static final int GAME_MIN_DELAY = 12000;
/*    */   private static final int GAME_MAX_DELAY = 24000;
/*    */   private static final int END_MIN_DELAY = 6000;
/*    */   public static final MusicSound MENU = new MusicSound((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_MENU, 20, 600, true);
/*    */   public static final MusicSound CREATIVE = new MusicSound((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_CREATIVE, 12000, 24000, false);
/*    */   public static final MusicSound CREDITS = new MusicSound((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_CREDITS, 0, 0, true);
/*    */   public static final MusicSound DRAGON = new MusicSound((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_DRAGON, 0, 0, true);
/*    */   public static final MusicSound END = new MusicSound((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_END, 6000, 24000, true);
/*    */   public static final MusicSound UNDERWATER = createIngameMusic((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_UNDER_WATER);
/*    */   public static final MusicSound GAME = createIngameMusic((RegistryEntry<SoundEvent>)SoundEvents.MUSIC_GAME);
/*    */   
/*    */   public static MusicSound createIngameMusic(RegistryEntry<SoundEvent> sound) {
/* 20 */     return new MusicSound(sound, 12000, 24000, false);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\MusicType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
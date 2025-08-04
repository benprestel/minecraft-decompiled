/*    */ package net.minecraft.block.jukebox;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public interface JukeboxSongs {
/*    */   public static final RegistryKey<JukeboxSong> THIRTEEN = of("13");
/*    */   public static final RegistryKey<JukeboxSong> CAT = of("cat");
/*    */   public static final RegistryKey<JukeboxSong> BLOCKS = of("blocks");
/*    */   public static final RegistryKey<JukeboxSong> CHIRP = of("chirp");
/*    */   public static final RegistryKey<JukeboxSong> FAR = of("far");
/*    */   public static final RegistryKey<JukeboxSong> MALL = of("mall");
/*    */   public static final RegistryKey<JukeboxSong> MELLOHI = of("mellohi");
/*    */   public static final RegistryKey<JukeboxSong> STAL = of("stal");
/*    */   public static final RegistryKey<JukeboxSong> STRAD = of("strad");
/*    */   public static final RegistryKey<JukeboxSong> WARD = of("ward");
/*    */   public static final RegistryKey<JukeboxSong> ELEVEN = of("11");
/*    */   public static final RegistryKey<JukeboxSong> WAIT = of("wait");
/*    */   public static final RegistryKey<JukeboxSong> PIGSTEP = of("pigstep");
/*    */   public static final RegistryKey<JukeboxSong> OTHERSIDE = of("otherside");
/*    */   public static final RegistryKey<JukeboxSong> FIVE = of("5");
/*    */   public static final RegistryKey<JukeboxSong> RELIC = of("relic");
/*    */   public static final RegistryKey<JukeboxSong> PRECIPICE = of("precipice");
/*    */   public static final RegistryKey<JukeboxSong> CREATOR = of("creator");
/*    */   public static final RegistryKey<JukeboxSong> CREATOR_MUSIC_BOX = of("creator_music_box");
/*    */   public static final RegistryKey<JukeboxSong> TEARS = of("tears");
/*    */   public static final RegistryKey<JukeboxSong> LAVA_CHICKEN = of("lava_chicken");
/*    */   
/*    */   private static RegistryKey<JukeboxSong> of(String id) {
/* 37 */     return RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.ofVanilla(id));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static void register(Registerable<JukeboxSong> registry, RegistryKey<JukeboxSong> key, RegistryEntry.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
/* 43 */     registry.register(key, new JukeboxSong((RegistryEntry<SoundEvent>)soundEvent, (Text)Text.translatable(Util.createTranslationKey("jukebox_song", key.getValue())), lengthInSeconds, comparatorOutput));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   static void bootstrap(Registerable<JukeboxSong> registry) {
/* 49 */     register(registry, THIRTEEN, SoundEvents.MUSIC_DISC_13, 178, 1);
/* 50 */     register(registry, CAT, SoundEvents.MUSIC_DISC_CAT, 185, 2);
/* 51 */     register(registry, BLOCKS, SoundEvents.MUSIC_DISC_BLOCKS, 345, 3);
/* 52 */     register(registry, CHIRP, SoundEvents.MUSIC_DISC_CHIRP, 185, 4);
/* 53 */     register(registry, FAR, SoundEvents.MUSIC_DISC_FAR, 174, 5);
/* 54 */     register(registry, MALL, SoundEvents.MUSIC_DISC_MALL, 197, 6);
/* 55 */     register(registry, MELLOHI, SoundEvents.MUSIC_DISC_MELLOHI, 96, 7);
/* 56 */     register(registry, STAL, SoundEvents.MUSIC_DISC_STAL, 150, 8);
/* 57 */     register(registry, STRAD, SoundEvents.MUSIC_DISC_STRAD, 188, 9);
/* 58 */     register(registry, WARD, SoundEvents.MUSIC_DISC_WARD, 251, 10);
/* 59 */     register(registry, ELEVEN, SoundEvents.MUSIC_DISC_11, 71, 11);
/* 60 */     register(registry, WAIT, SoundEvents.MUSIC_DISC_WAIT, 238, 12);
/* 61 */     register(registry, PIGSTEP, SoundEvents.MUSIC_DISC_PIGSTEP, 149, 13);
/* 62 */     register(registry, OTHERSIDE, SoundEvents.MUSIC_DISC_OTHERSIDE, 195, 14);
/* 63 */     register(registry, FIVE, SoundEvents.MUSIC_DISC_5, 178, 15);
/* 64 */     register(registry, RELIC, SoundEvents.MUSIC_DISC_RELIC, 218, 14);
/* 65 */     register(registry, PRECIPICE, SoundEvents.MUSIC_DISC_PRECIPICE, 299, 13);
/* 66 */     register(registry, CREATOR, SoundEvents.MUSIC_DISC_CREATOR, 176, 12);
/* 67 */     register(registry, CREATOR_MUSIC_BOX, SoundEvents.MUSIC_DISC_CREATOR_MUSIC_BOX, 73, 11);
/* 68 */     register(registry, TEARS, SoundEvents.MUSIC_DISC_TEARS, 175, 10);
/* 69 */     register(registry, LAVA_CHICKEN, SoundEvents.MUSIC_DISC_LAVA_CHICKEN, 134, 9);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\jukebox\JukeboxSongs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
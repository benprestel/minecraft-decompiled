/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NameGenerator
/*    */ {
/*    */   private static final String[] PREFIX = new String[] { 
/*    */       "Slim", "Far", "River", "Silly", "Fat", "Thin", "Fish", "Bat", "Dark", "Oak", 
/*    */       "Sly", "Bush", "Zen", "Bark", "Cry", "Slack", "Soup", "Grim", "Hook", "Dirt", 
/*    */       "Mud", "Sad", "Hard", "Crook", "Sneak", "Stink", "Weird", "Fire", "Soot", "Soft", 
/*    */       "Rough", "Cling", "Scar" };
/*    */   private static final String[] SUFFIX = new String[] { 
/*    */       "Fox", "Tail", "Jaw", "Whisper", "Twig", "Root", "Finder", "Nose", "Brow", "Blade", 
/*    */       "Fry", "Seek", "Wart", "Tooth", "Foot", "Leaf", "Stone", "Fall", "Face", "Tongue", 
/*    */       "Voice", "Lip", "Mouth", "Snail", "Toe", "Ear", "Hair", "Beard", "Shirt", "Fist" };
/*    */   
/*    */   public static String name(Entity entity) {
/* 79 */     if (entity instanceof net.minecraft.entity.player.PlayerEntity) {
/* 80 */       return entity.getName().getString();
/*    */     }
/* 82 */     Text text = entity.getCustomName();
/* 83 */     return (text != null) ? text.getString() : name(entity.getUuid());
/*    */   }
/*    */ 
/*    */   
/*    */   public static String name(UUID uuid) {
/* 88 */     Random random = randomFromUuid(uuid);
/* 89 */     return getRandom(random, PREFIX) + getRandom(random, PREFIX);
/*    */   }
/*    */   
/*    */   private static String getRandom(Random random, String[] options) {
/* 93 */     return Util.<String>getRandom(options, random);
/*    */   }
/*    */   
/*    */   private static Random randomFromUuid(UUID uuid) {
/* 97 */     return Random.create((uuid.hashCode() >> 2));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\NameGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
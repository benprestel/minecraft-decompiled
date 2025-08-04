/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class GameEventTags {
/*    */   public static final TagKey<GameEvent> VIBRATIONS = of("vibrations");
/*    */   public static final TagKey<GameEvent> WARDEN_CAN_LISTEN = of("warden_can_listen");
/*    */   public static final TagKey<GameEvent> SHRIEKER_CAN_LISTEN = of("shrieker_can_listen");
/*    */   public static final TagKey<GameEvent> IGNORE_VIBRATIONS_SNEAKING = of("ignore_vibrations_sneaking");
/*    */   public static final TagKey<GameEvent> ALLAY_CAN_LISTEN = of("allay_can_listen");
/*    */   
/*    */   private static TagKey<GameEvent> of(String id) {
/* 15 */     return TagKey.of(RegistryKeys.GAME_EVENT, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\GameEventTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
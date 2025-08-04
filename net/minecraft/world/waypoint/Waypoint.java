/*    */ package net.minecraft.world.waypoint;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.AttributeModifierSlot;
/*    */ import net.minecraft.component.type.AttributeModifiersComponent;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.scoreboard.Team;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public interface Waypoint {
/*    */   public static final int DEFAULT_PLAYER_RANGE = 60000000;
/*    */   public static final EntityAttributeModifier DISABLE_TRACKING = new EntityAttributeModifier(Identifier.ofVanilla("waypoint_transmit_range_hide"), -1.0D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
/*    */   
/*    */   static Item.Settings disableTracking(Item.Settings settings) {
/* 27 */     return settings.component(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.builder().add(EntityAttributes.WAYPOINT_TRANSMIT_RANGE, DISABLE_TRACKING, AttributeModifierSlot.HEAD, AttributeModifiersComponent.Display.getHidden()).build());
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Config
/*    */   {
/*    */     public static final Codec<Config> CODEC;
/*    */     public static final PacketCodec<ByteBuf, Config> PACKET_CODEC;
/*    */     
/*    */     static {
/* 37 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryKey.createCodec(WaypointStyles.REGISTRY).fieldOf("style").forGetter(()), (App)Codecs.RGB.optionalFieldOf("color").forGetter(())).apply((Applicative)instance, Config::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       PACKET_CODEC = PacketCodec.tuple(RegistryKey.createPacketCodec(WaypointStyles.REGISTRY), config -> config.style, PacketCodecs.optional(PacketCodecs.RGB), config -> config.color, Config::new); } public static final Config DEFAULT = new Config();
/*    */     
/*    */     public RegistryKey<WaypointStyle> style;
/*    */     
/*    */     public Optional<Integer> color;
/*    */ 
/*    */     
/*    */     public Config() {
/* 55 */       this.style = WaypointStyles.DEFAULT; this.color = Optional.empty();
/*    */     }
/*    */     private Config(RegistryKey<WaypointStyle> style, Optional<Integer> color) {
/* 58 */       this.style = WaypointStyles.DEFAULT; this.color = Optional.empty(); this.style = style;
/* 59 */       this.color = color;
/*    */     }
/*    */     
/*    */     public boolean hasCustomStyle() {
/* 63 */       return (this.style != WaypointStyles.DEFAULT || this.color.isPresent());
/*    */     }
/*    */     
/*    */     public Config withTeamColorOf(LivingEntity entity) {
/* 67 */       RegistryKey<WaypointStyle> registryKey = getStyle();
/* 68 */       Optional<Integer> optional = this.color.or(() -> Optional.<Team>ofNullable(livingEntity.getScoreboardTeam()).map(()).map(()));
/*    */       
/* 70 */       return (registryKey == this.style && optional.isEmpty()) ? this : new Config(registryKey, optional);
/*    */     }
/*    */     
/*    */     private RegistryKey<WaypointStyle> getStyle() {
/* 74 */       return (this.style != WaypointStyles.DEFAULT) ? this.style : WaypointStyles.DEFAULT;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\Waypoint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.entity.boss;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function10;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Uuids;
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
/*     */ public final class Serialized
/*     */   extends Record
/*     */ {
/*     */   final Text name;
/*     */   final boolean visible;
/*     */   final int value;
/*     */   final int max;
/*     */   final BossBar.Color color;
/*     */   final BossBar.Style overlay;
/*     */   final boolean darkenScreen;
/*     */   final boolean playBossMusic;
/*     */   final boolean createWorldFog;
/*     */   final Set<UUID> players;
/*     */   public static final Codec<Serialized> CODEC;
/*     */   
/*     */   public Serialized(Text text, boolean bl, int i, int j, BossBar.Color color, BossBar.Style style, boolean bl2, boolean bl3, boolean bl4, Set<UUID> set) {
/*     */     this.name = text;
/*     */     this.visible = bl;
/*     */     this.value = i;
/*     */     this.max = j;
/*     */     this.color = color;
/*     */     this.overlay = style;
/*     */     this.darkenScreen = bl2;
/*     */     this.playBossMusic = bl3;
/*     */     this.createWorldFog = bl4;
/*     */     this.players = set;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Text name() {
/*     */     return this.name;
/*     */   }
/*     */   
/*     */   public boolean visible() {
/*     */     return this.visible;
/*     */   }
/*     */   
/*     */   public int value() {
/*     */     return this.value;
/*     */   }
/*     */   
/*     */   public int max() {
/*     */     return this.max;
/*     */   }
/*     */   
/*     */   public BossBar.Color color() {
/*     */     return this.color;
/*     */   }
/*     */   
/*     */   public BossBar.Style overlay() {
/*     */     return this.overlay;
/*     */   }
/*     */   
/*     */   public boolean darkenScreen() {
/*     */     return this.darkenScreen;
/*     */   }
/*     */   
/*     */   public boolean playBossMusic() {
/*     */     return this.playBossMusic;
/*     */   }
/*     */   
/*     */   public boolean createWorldFog() {
/*     */     return this.createWorldFog;
/*     */   }
/*     */   
/*     */   public Set<UUID> players() {
/*     */     return this.players;
/*     */   }
/*     */   
/*     */   static {
/* 188 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("Name").forGetter(Serialized::name), (App)Codec.BOOL.optionalFieldOf("Visible", Boolean.valueOf(false)).forGetter(Serialized::visible), (App)Codec.INT.optionalFieldOf("Value", Integer.valueOf(0)).forGetter(Serialized::value), (App)Codec.INT.optionalFieldOf("Max", Integer.valueOf(100)).forGetter(Serialized::max), (App)BossBar.Color.CODEC.optionalFieldOf("Color", BossBar.Color.WHITE).forGetter(Serialized::color), (App)BossBar.Style.CODEC.optionalFieldOf("Overlay", BossBar.Style.PROGRESS).forGetter(Serialized::overlay), (App)Codec.BOOL.optionalFieldOf("DarkenScreen", Boolean.valueOf(false)).forGetter(Serialized::darkenScreen), (App)Codec.BOOL.optionalFieldOf("PlayBossMusic", Boolean.valueOf(false)).forGetter(Serialized::playBossMusic), (App)Codec.BOOL.optionalFieldOf("CreateWorldFog", Boolean.valueOf(false)).forGetter(Serialized::createWorldFog), (App)Uuids.SET_CODEC.optionalFieldOf("Players", Set.of()).forGetter(Serialized::players)).apply((Applicative)instance, Serialized::new));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\CommandBossBar$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
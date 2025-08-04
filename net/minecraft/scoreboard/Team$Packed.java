/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Formatting;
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
/*     */ public final class Packed
/*     */   extends Record
/*     */ {
/*     */   private final String name;
/*     */   private final Optional<Text> displayName;
/*     */   private final Optional<Formatting> color;
/*     */   private final boolean allowFriendlyFire;
/*     */   private final boolean seeFriendlyInvisibles;
/*     */   private final Text memberNamePrefix;
/*     */   private final Text memberNameSuffix;
/*     */   private final AbstractTeam.VisibilityRule nameTagVisibility;
/*     */   private final AbstractTeam.VisibilityRule deathMessageVisibility;
/*     */   private final AbstractTeam.CollisionRule collisionRule;
/*     */   private final List<String> players;
/*     */   public static final Codec<Packed> CODEC;
/*     */   
/*     */   public Packed(String string, Optional<Text> optional, Optional<Formatting> optional2, boolean bl, boolean bl2, Text text, Text text2, AbstractTeam.VisibilityRule visibilityRule, AbstractTeam.VisibilityRule visibilityRule2, AbstractTeam.CollisionRule collisionRule, List<String> list) {
/*     */     this.name = string;
/*     */     this.displayName = optional;
/*     */     this.color = optional2;
/*     */     this.allowFriendlyFire = bl;
/*     */     this.seeFriendlyInvisibles = bl2;
/*     */     this.memberNamePrefix = text;
/*     */     this.memberNameSuffix = text2;
/*     */     this.nameTagVisibility = visibilityRule;
/*     */     this.deathMessageVisibility = visibilityRule2;
/*     */     this.collisionRule = collisionRule;
/*     */     this.players = list;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/Team$Packed;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/Team$Packed;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/Team$Packed;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String name() {
/*     */     return this.name;
/*     */   }
/*     */   
/*     */   public Optional<Text> displayName() {
/*     */     return this.displayName;
/*     */   }
/*     */   
/*     */   public Optional<Formatting> color() {
/*     */     return this.color;
/*     */   }
/*     */   
/*     */   public boolean allowFriendlyFire() {
/*     */     return this.allowFriendlyFire;
/*     */   }
/*     */   
/*     */   public boolean seeFriendlyInvisibles() {
/*     */     return this.seeFriendlyInvisibles;
/*     */   }
/*     */   
/*     */   public Text memberNamePrefix() {
/*     */     return this.memberNamePrefix;
/*     */   }
/*     */   
/*     */   public Text memberNameSuffix() {
/*     */     return this.memberNameSuffix;
/*     */   }
/*     */   
/*     */   public AbstractTeam.VisibilityRule nameTagVisibility() {
/*     */     return this.nameTagVisibility;
/*     */   }
/*     */   
/*     */   public AbstractTeam.VisibilityRule deathMessageVisibility() {
/*     */     return this.deathMessageVisibility;
/*     */   }
/*     */   
/*     */   public AbstractTeam.CollisionRule collisionRule() {
/*     */     return this.collisionRule;
/*     */   }
/*     */   
/*     */   public List<String> players() {
/*     */     return this.players;
/*     */   }
/*     */   
/*     */   static {
/* 229 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("Name").forGetter(Packed::name), (App)TextCodecs.CODEC.optionalFieldOf("DisplayName").forGetter(Packed::displayName), (App)Formatting.COLOR_CODEC.optionalFieldOf("TeamColor").forGetter(Packed::color), (App)Codec.BOOL.optionalFieldOf("AllowFriendlyFire", Boolean.valueOf(true)).forGetter(Packed::allowFriendlyFire), (App)Codec.BOOL.optionalFieldOf("SeeFriendlyInvisibles", Boolean.valueOf(true)).forGetter(Packed::seeFriendlyInvisibles), (App)TextCodecs.CODEC.optionalFieldOf("MemberNamePrefix", ScreenTexts.EMPTY).forGetter(Packed::memberNamePrefix), (App)TextCodecs.CODEC.optionalFieldOf("MemberNameSuffix", ScreenTexts.EMPTY).forGetter(Packed::memberNameSuffix), (App)AbstractTeam.VisibilityRule.CODEC.optionalFieldOf("NameTagVisibility", AbstractTeam.VisibilityRule.ALWAYS).forGetter(Packed::nameTagVisibility), (App)AbstractTeam.VisibilityRule.CODEC.optionalFieldOf("DeathMessageVisibility", AbstractTeam.VisibilityRule.ALWAYS).forGetter(Packed::deathMessageVisibility), (App)AbstractTeam.CollisionRule.CODEC.optionalFieldOf("CollisionRule", AbstractTeam.CollisionRule.ALWAYS).forGetter(Packed::collisionRule), (App)Codec.STRING.listOf().optionalFieldOf("Players", List.of()).forGetter(Packed::players)).apply((Applicative)instance, Packed::new));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\Team$Packed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
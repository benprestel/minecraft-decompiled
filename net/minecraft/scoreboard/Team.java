/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Team
/*     */   extends AbstractTeam
/*     */ {
/*     */   private static final int field_31884 = 0;
/*     */   private static final int field_31885 = 1;
/*     */   private final Scoreboard scoreboard;
/*     */   private final String name;
/*     */   private final Set<String> playerList;
/*     */   private Text displayName;
/*     */   private Text prefix;
/*     */   
/*     */   public Team(Scoreboard scoreboard, String name) {
/*  38 */     this.playerList = Sets.newHashSet(); this.prefix = ScreenTexts.EMPTY; this.suffix = ScreenTexts.EMPTY; this.friendlyFire = true; this.showFriendlyInvisibles = true; this.nameTagVisibilityRule = AbstractTeam.VisibilityRule.ALWAYS; this.deathMessageVisibilityRule = AbstractTeam.VisibilityRule.ALWAYS; this.color = Formatting.RESET; this.collisionRule = AbstractTeam.CollisionRule.ALWAYS; this.scoreboard = scoreboard;
/*  39 */     this.name = name;
/*  40 */     this.displayName = (Text)Text.literal(name);
/*  41 */     this.nameStyle = Style.EMPTY.withInsertion(name).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.literal(name)));
/*     */   }
/*     */   private Text suffix; private boolean friendlyFire; private boolean showFriendlyInvisibles; private AbstractTeam.VisibilityRule nameTagVisibilityRule; private AbstractTeam.VisibilityRule deathMessageVisibilityRule; private Formatting color; private AbstractTeam.CollisionRule collisionRule; private final Style nameStyle;
/*     */   public Packed pack() {
/*  45 */     return new Packed(this.name, 
/*     */         
/*  47 */         Optional.of(this.displayName), 
/*  48 */         (this.color != Formatting.RESET) ? Optional.<Formatting>of(this.color) : Optional.<Formatting>empty(), this.friendlyFire, this.showFriendlyInvisibles, this.prefix, this.suffix, this.nameTagVisibilityRule, this.deathMessageVisibilityRule, this.collisionRule, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  56 */         List.copyOf(this.playerList));
/*     */   }
/*     */ 
/*     */   
/*     */   public Scoreboard getScoreboard() {
/*  61 */     return this.scoreboard;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  66 */     return this.name;
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/*  70 */     return this.displayName;
/*     */   }
/*     */   
/*     */   public MutableText getFormattedName() {
/*  74 */     MutableText mutableText = Texts.bracketed((Text)this.displayName.copy().fillStyle(this.nameStyle));
/*  75 */     Formatting formatting = getColor();
/*  76 */     if (formatting != Formatting.RESET) {
/*  77 */       mutableText.formatted(formatting);
/*     */     }
/*     */     
/*  80 */     return mutableText;
/*     */   }
/*     */   
/*     */   public void setDisplayName(Text displayName) {
/*  84 */     if (displayName == null) {
/*  85 */       throw new IllegalArgumentException("Name cannot be null");
/*     */     }
/*  87 */     this.displayName = displayName;
/*  88 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPrefix(@Nullable Text prefix) {
/*  93 */     this.prefix = (prefix == null) ? ScreenTexts.EMPTY : prefix;
/*  94 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */   
/*     */   public Text getPrefix() {
/*  98 */     return this.prefix;
/*     */   }
/*     */   
/*     */   public void setSuffix(@Nullable Text suffix) {
/* 102 */     this.suffix = (suffix == null) ? ScreenTexts.EMPTY : suffix;
/* 103 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */   
/*     */   public Text getSuffix() {
/* 107 */     return this.suffix;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getPlayerList() {
/* 112 */     return this.playerList;
/*     */   }
/*     */ 
/*     */   
/*     */   public MutableText decorateName(Text name) {
/* 117 */     MutableText mutableText = Text.empty().append(this.prefix).append(name).append(this.suffix);
/* 118 */     Formatting formatting = getColor();
/* 119 */     if (formatting != Formatting.RESET) {
/* 120 */       mutableText.formatted(formatting);
/*     */     }
/*     */     
/* 123 */     return mutableText;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MutableText decorateName(@Nullable AbstractTeam team, Text name) {
/* 134 */     return (team == null) ? name.copy() : team.decorateName(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFriendlyFireAllowed() {
/* 139 */     return this.friendlyFire;
/*     */   }
/*     */   
/*     */   public void setFriendlyFireAllowed(boolean friendlyFire) {
/* 143 */     this.friendlyFire = friendlyFire;
/* 144 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldShowFriendlyInvisibles() {
/* 149 */     return this.showFriendlyInvisibles;
/*     */   }
/*     */   
/*     */   public void setShowFriendlyInvisibles(boolean showFriendlyInvisible) {
/* 153 */     this.showFriendlyInvisibles = showFriendlyInvisible;
/* 154 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractTeam.VisibilityRule getNameTagVisibilityRule() {
/* 159 */     return this.nameTagVisibilityRule;
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractTeam.VisibilityRule getDeathMessageVisibilityRule() {
/* 164 */     return this.deathMessageVisibilityRule;
/*     */   }
/*     */   
/*     */   public void setNameTagVisibilityRule(AbstractTeam.VisibilityRule nameTagVisibilityRule) {
/* 168 */     this.nameTagVisibilityRule = nameTagVisibilityRule;
/* 169 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */   
/*     */   public void setDeathMessageVisibilityRule(AbstractTeam.VisibilityRule deathMessageVisibilityRule) {
/* 173 */     this.deathMessageVisibilityRule = deathMessageVisibilityRule;
/* 174 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractTeam.CollisionRule getCollisionRule() {
/* 179 */     return this.collisionRule;
/*     */   }
/*     */   
/*     */   public void setCollisionRule(AbstractTeam.CollisionRule collisionRule) {
/* 183 */     this.collisionRule = collisionRule;
/* 184 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */   
/*     */   public int getFriendlyFlagsBitwise() {
/* 188 */     int i = 0;
/* 189 */     if (isFriendlyFireAllowed()) {
/* 190 */       i |= 0x1;
/*     */     }
/*     */     
/* 193 */     if (shouldShowFriendlyInvisibles()) {
/* 194 */       i |= 0x2;
/*     */     }
/*     */     
/* 197 */     return i;
/*     */   }
/*     */   
/*     */   public void setFriendlyFlagsBitwise(int flags) {
/* 201 */     setFriendlyFireAllowed(((flags & 0x1) > 0));
/* 202 */     setShowFriendlyInvisibles(((flags & 0x2) > 0));
/*     */   }
/*     */   
/*     */   public void setColor(Formatting color) {
/* 206 */     this.color = color;
/* 207 */     this.scoreboard.updateScoreboardTeam(this);
/*     */   }
/*     */   
/*     */   public Formatting getColor()
/*     */   {
/* 212 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class Packed
/*     */     extends Record
/*     */   {
/*     */     private final String name;
/*     */     
/*     */     private final Optional<Text> displayName;
/*     */     
/*     */     private final Optional<Formatting> color;
/*     */     private final boolean allowFriendlyFire;
/*     */     private final boolean seeFriendlyInvisibles;
/*     */     private final Text memberNamePrefix;
/*     */     
/*     */     static {
/* 229 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("Name").forGetter(Packed::name), (App)TextCodecs.CODEC.optionalFieldOf("DisplayName").forGetter(Packed::displayName), (App)Formatting.COLOR_CODEC.optionalFieldOf("TeamColor").forGetter(Packed::color), (App)Codec.BOOL.optionalFieldOf("AllowFriendlyFire", Boolean.valueOf(true)).forGetter(Packed::allowFriendlyFire), (App)Codec.BOOL.optionalFieldOf("SeeFriendlyInvisibles", Boolean.valueOf(true)).forGetter(Packed::seeFriendlyInvisibles), (App)TextCodecs.CODEC.optionalFieldOf("MemberNamePrefix", ScreenTexts.EMPTY).forGetter(Packed::memberNamePrefix), (App)TextCodecs.CODEC.optionalFieldOf("MemberNameSuffix", ScreenTexts.EMPTY).forGetter(Packed::memberNameSuffix), (App)AbstractTeam.VisibilityRule.CODEC.optionalFieldOf("NameTagVisibility", AbstractTeam.VisibilityRule.ALWAYS).forGetter(Packed::nameTagVisibility), (App)AbstractTeam.VisibilityRule.CODEC.optionalFieldOf("DeathMessageVisibility", AbstractTeam.VisibilityRule.ALWAYS).forGetter(Packed::deathMessageVisibility), (App)AbstractTeam.CollisionRule.CODEC.optionalFieldOf("CollisionRule", AbstractTeam.CollisionRule.ALWAYS).forGetter(Packed::collisionRule), (App)Codec.STRING.listOf().optionalFieldOf("Players", List.of()).forGetter(Packed::players)).apply((Applicative)instance, Packed::new));
/*     */     }
/*     */     
/*     */     private final Text memberNameSuffix;
/*     */     private final AbstractTeam.VisibilityRule nameTagVisibility;
/*     */     private final AbstractTeam.VisibilityRule deathMessageVisibility;
/*     */     private final AbstractTeam.CollisionRule collisionRule;
/*     */     private final List<String> players;
/*     */     public static final Codec<Packed> CODEC;
/*     */     
/*     */     public Packed(String string, Optional<Text> optional, Optional<Formatting> optional2, boolean bl, boolean bl2, Text text, Text text2, AbstractTeam.VisibilityRule visibilityRule, AbstractTeam.VisibilityRule visibilityRule2, AbstractTeam.CollisionRule collisionRule, List<String> list) {
/*     */       this.name = string;
/*     */       this.displayName = optional;
/*     */       this.color = optional2;
/*     */       this.allowFriendlyFire = bl;
/*     */       this.seeFriendlyInvisibles = bl2;
/*     */       this.memberNamePrefix = text;
/*     */       this.memberNameSuffix = text2;
/*     */       this.nameTagVisibility = visibilityRule;
/*     */       this.deathMessageVisibility = visibilityRule2;
/*     */       this.collisionRule = collisionRule;
/*     */       this.players = list;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/Team$Packed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/Team$Packed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/Team$Packed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/scoreboard/Team$Packed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public Optional<Text> displayName() {
/*     */       return this.displayName;
/*     */     }
/*     */     
/*     */     public Optional<Formatting> color() {
/*     */       return this.color;
/*     */     }
/*     */     
/*     */     public boolean allowFriendlyFire() {
/*     */       return this.allowFriendlyFire;
/*     */     }
/*     */     
/*     */     public boolean seeFriendlyInvisibles() {
/*     */       return this.seeFriendlyInvisibles;
/*     */     }
/*     */     
/*     */     public Text memberNamePrefix() {
/*     */       return this.memberNamePrefix;
/*     */     }
/*     */     
/*     */     public Text memberNameSuffix() {
/*     */       return this.memberNameSuffix;
/*     */     }
/*     */     
/*     */     public AbstractTeam.VisibilityRule nameTagVisibility() {
/*     */       return this.nameTagVisibility;
/*     */     }
/*     */     
/*     */     public AbstractTeam.VisibilityRule deathMessageVisibility() {
/*     */       return this.deathMessageVisibility;
/*     */     }
/*     */     
/*     */     public AbstractTeam.CollisionRule collisionRule() {
/*     */       return this.collisionRule;
/*     */     }
/*     */     
/*     */     public List<String> players() {
/*     */       return this.players;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\Team.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
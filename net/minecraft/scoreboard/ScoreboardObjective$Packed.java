/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.scoreboard.number.NumberFormat;
/*     */ import net.minecraft.scoreboard.number.NumberFormatTypes;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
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
/*     */   private final ScoreboardCriterion criteria;
/*     */   private final Text displayName;
/*     */   private final ScoreboardCriterion.RenderType renderType;
/*     */   private final boolean displayAutoUpdate;
/*     */   private final Optional<NumberFormat> numberFormat;
/*     */   public static final Codec<Packed> CODEC;
/*     */   
/*     */   public Packed(String string, ScoreboardCriterion scoreboardCriterion, Text text, ScoreboardCriterion.RenderType renderType, boolean bl, Optional<NumberFormat> optional) {
/*     */     this.name = string;
/*     */     this.criteria = scoreboardCriterion;
/*     */     this.displayName = text;
/*     */     this.renderType = renderType;
/*     */     this.displayAutoUpdate = bl;
/*     */     this.numberFormat = optional;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/scoreboard/ScoreboardObjective$Packed;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String name() {
/*     */     return this.name;
/*     */   }
/*     */   
/*     */   public ScoreboardCriterion criteria() {
/*     */     return this.criteria;
/*     */   }
/*     */   
/*     */   public Text displayName() {
/*     */     return this.displayName;
/*     */   }
/*     */   
/*     */   public ScoreboardCriterion.RenderType renderType() {
/*     */     return this.renderType;
/*     */   }
/*     */   
/*     */   public boolean displayAutoUpdate() {
/*     */     return this.displayAutoUpdate;
/*     */   }
/*     */   
/*     */   public Optional<NumberFormat> numberFormat() {
/*     */     return this.numberFormat;
/*     */   }
/*     */   
/*     */   static {
/* 122 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("Name").forGetter(Packed::name), (App)ScoreboardCriterion.CODEC.optionalFieldOf("CriteriaName", ScoreboardCriterion.DUMMY).forGetter(Packed::criteria), (App)TextCodecs.CODEC.fieldOf("DisplayName").forGetter(Packed::displayName), (App)ScoreboardCriterion.RenderType.CODEC.optionalFieldOf("RenderType", ScoreboardCriterion.RenderType.INTEGER).forGetter(Packed::renderType), (App)Codec.BOOL.optionalFieldOf("display_auto_update", Boolean.valueOf(false)).forGetter(Packed::displayAutoUpdate), (App)NumberFormatTypes.CODEC.optionalFieldOf("format").forGetter(Packed::numberFormat)).apply((Applicative)instance, Packed::new));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardObjective$Packed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
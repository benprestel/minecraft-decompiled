/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum VisibilityRule
/*     */   implements StringIdentifiable
/*     */ {
/*     */   public static final Codec<VisibilityRule> CODEC;
/*     */   private static final IntFunction<VisibilityRule> INDEX_MAPPER;
/*  81 */   ALWAYS("always", 0), NEVER("never", 1), HIDE_FOR_OTHER_TEAMS("hideForOtherTeams", 2), HIDE_FOR_OWN_TEAM("hideForOwnTeam", 3); static { CODEC = (Codec<VisibilityRule>)StringIdentifiable.createCodec(VisibilityRule::values); INDEX_MAPPER = ValueLists.createIndexToValueFunction(visibilityRule -> visibilityRule.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */ 
/*     */     
/*  84 */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, visibilityRule -> visibilityRule.index); }
/*     */   
/*     */   public static final PacketCodec<ByteBuf, VisibilityRule> PACKET_CODEC; public final String name;
/*     */   public final int index;
/*     */   
/*     */   VisibilityRule(String name, int index) {
/*  90 */     this.name = name;
/*  91 */     this.index = index;
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/*  95 */     return (Text)Text.translatable("team.visibility." + this.name);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 100 */     return this.name;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\AbstractTeam$VisibilityRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
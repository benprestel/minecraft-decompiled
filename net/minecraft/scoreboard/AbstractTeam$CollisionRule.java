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
/*     */ public enum CollisionRule
/*     */   implements StringIdentifiable
/*     */ {
/*  52 */   ALWAYS("always", 0), NEVER("never", 1), PUSH_OTHER_TEAMS("pushOtherTeams", 2), PUSH_OWN_TEAM("pushOwnTeam", 3); public static final Codec<CollisionRule> CODEC; private static final IntFunction<CollisionRule> INDEX_MAPPER; static { CODEC = (Codec<CollisionRule>)StringIdentifiable.createCodec(CollisionRule::values); INDEX_MAPPER = ValueLists.createIndexToValueFunction(collisionRule -> collisionRule.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     
/*  54 */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, collisionRule -> collisionRule.index); }
/*     */   
/*     */   public static final PacketCodec<ByteBuf, CollisionRule> PACKET_CODEC; public final String name; public final int index;
/*     */   
/*     */   CollisionRule(String name, int index) {
/*  59 */     this.name = name;
/*  60 */     this.index = index;
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/*  64 */     return (Text)Text.translatable("team.collision." + this.name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String asString() {
/* 100 */     return this.name;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\AbstractTeam$CollisionRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.player.PlayerAbilities;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import org.jetbrains.annotations.Contract;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public enum GameMode
/*     */   implements StringIdentifiable
/*     */ {
/*     */   SURVIVAL(0, "survival"),
/*     */   CREATIVE(1, "creative"),
/*     */   ADVENTURE(2, "adventure"),
/*     */   SPECTATOR(3, "spectator");
/*     */   public static final GameMode DEFAULT;
/*     */   public static final StringIdentifiable.EnumCodec<GameMode> CODEC;
/*     */   private static final IntFunction<GameMode> INDEX_MAPPER;
/*     */   public static final PacketCodec<ByteBuf, GameMode> PACKET_CODEC;
/*     */   @Deprecated
/*     */   public static final Codec<GameMode> INDEX_CODEC;
/*     */   private static final int UNKNOWN = -1;
/*     */   private final int index;
/*     */   private final String id;
/*     */   private final Text simpleTranslatableName;
/*     */   private final Text translatableName;
/*     */   
/*     */   GameMode(int index, String id) {
/*  37 */     this.index = index;
/*  38 */     this.id = id;
/*  39 */     this.simpleTranslatableName = (Text)Text.translatable("selectWorld.gameMode." + id);
/*  40 */     this.translatableName = (Text)Text.translatable("gameMode." + id);
/*     */   }
/*     */   
/*     */   public int getIndex() {
/*  44 */     return this.index;
/*     */   }
/*     */   
/*     */   public String getId() {
/*  48 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  53 */     return this.id;
/*     */   }
/*     */   
/*     */   public Text getTranslatableName() {
/*  57 */     return this.translatableName;
/*     */   }
/*     */   
/*     */   public Text getSimpleTranslatableName() {
/*  61 */     return this.simpleTranslatableName;
/*     */   }
/*     */   
/*     */   public void setAbilities(PlayerAbilities abilities) {
/*  65 */     if (this == CREATIVE) {
/*  66 */       abilities.allowFlying = true;
/*  67 */       abilities.creativeMode = true;
/*  68 */       abilities.invulnerable = true;
/*  69 */     } else if (this == SPECTATOR) {
/*  70 */       abilities.allowFlying = true;
/*  71 */       abilities.creativeMode = false;
/*  72 */       abilities.invulnerable = true;
/*  73 */       abilities.flying = true;
/*     */     } else {
/*  75 */       abilities.allowFlying = false;
/*  76 */       abilities.creativeMode = false;
/*  77 */       abilities.invulnerable = false;
/*  78 */       abilities.flying = false;
/*     */     } 
/*     */     
/*  81 */     abilities.allowModifyWorld = !isBlockBreakingRestricted();
/*     */   }
/*     */   
/*     */   public boolean isBlockBreakingRestricted() {
/*  85 */     return (this == ADVENTURE || this == SPECTATOR);
/*     */   }
/*     */   
/*     */   public boolean isCreative() {
/*  89 */     return (this == CREATIVE);
/*     */   }
/*     */   
/*     */   public boolean isSurvivalLike() {
/*  93 */     return (this == SURVIVAL || this == ADVENTURE);
/*     */   }
/*     */   
/*     */   public static GameMode byIndex(int index) {
/*  97 */     return INDEX_MAPPER.apply(index);
/*     */   }
/*     */   
/*     */   public static GameMode byId(String id) {
/* 101 */     return byId(id, SURVIVAL);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,!null->!null;_,null->_")
/*     */   public static GameMode byId(String id, @Nullable GameMode fallback) {
/* 107 */     GameMode gameMode = (GameMode)CODEC.byId(id);
/* 108 */     return (gameMode != null) ? gameMode : fallback;
/*     */   }
/*     */   
/*     */   public static int getId(@Nullable GameMode gameMode) {
/* 112 */     return (gameMode != null) ? gameMode.index : -1;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static GameMode getOrNull(int index) {
/* 117 */     return (index == -1) ? null : byIndex(index);
/*     */   }
/*     */   
/*     */   public static boolean isValid(int index) {
/* 121 */     return Arrays.<GameMode>stream(values()).anyMatch(gameMode -> (gameMode.index == i));
/*     */   }
/*     */   
/*     */   static {
/*     */     DEFAULT = SURVIVAL;
/*     */     CODEC = StringIdentifiable.createCodec(GameMode::values);
/*     */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(GameMode::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, GameMode::getIndex);
/*     */     INDEX_CODEC = Codec.INT.xmap(GameMode::byIndex, GameMode::getIndex);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\GameMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.stat.StatType;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScoreboardCriterion
/*     */ {
/*     */   private static final Map<String, ScoreboardCriterion> SIMPLE_CRITERIA = Maps.newHashMap();
/*     */   private static final Map<String, ScoreboardCriterion> CRITERIA = Maps.newHashMap();
/*     */   public static final Codec<ScoreboardCriterion> CODEC;
/*     */   public static final ScoreboardCriterion DUMMY = create("dummy");
/*     */   public static final ScoreboardCriterion TRIGGER = create("trigger");
/*     */   public static final ScoreboardCriterion DEATH_COUNT = create("deathCount");
/*     */   public static final ScoreboardCriterion PLAYER_KILL_COUNT = create("playerKillCount");
/*     */   public static final ScoreboardCriterion TOTAL_KILL_COUNT = create("totalKillCount");
/*     */   public static final ScoreboardCriterion HEALTH = create("health", true, RenderType.HEARTS);
/*     */   public static final ScoreboardCriterion FOOD = create("food", true, RenderType.INTEGER);
/*     */   public static final ScoreboardCriterion AIR = create("air", true, RenderType.INTEGER);
/*     */   public static final ScoreboardCriterion ARMOR = create("armor", true, RenderType.INTEGER);
/*     */   public static final ScoreboardCriterion XP = create("xp", true, RenderType.INTEGER);
/*     */   public static final ScoreboardCriterion LEVEL = create("level", true, RenderType.INTEGER);
/*     */   public static final ScoreboardCriterion[] TEAM_KILLS = new ScoreboardCriterion[] { 
/*     */       create("teamkill." + Formatting.BLACK.getName()), create("teamkill." + Formatting.DARK_BLUE.getName()), create("teamkill." + Formatting.DARK_GREEN.getName()), create("teamkill." + Formatting.DARK_AQUA.getName()), create("teamkill." + Formatting.DARK_RED.getName()), create("teamkill." + Formatting.DARK_PURPLE.getName()), create("teamkill." + Formatting.GOLD.getName()), create("teamkill." + Formatting.GRAY.getName()), create("teamkill." + Formatting.DARK_GRAY.getName()), create("teamkill." + Formatting.BLUE.getName()), 
/*     */       create("teamkill." + Formatting.GREEN.getName()), create("teamkill." + Formatting.AQUA.getName()), create("teamkill." + Formatting.RED.getName()), create("teamkill." + Formatting.LIGHT_PURPLE.getName()), create("teamkill." + Formatting.YELLOW.getName()), create("teamkill." + Formatting.WHITE.getName()) };
/*     */   public static final ScoreboardCriterion[] KILLED_BY_TEAMS = new ScoreboardCriterion[] { 
/*     */       create("killedByTeam." + Formatting.BLACK.getName()), create("killedByTeam." + Formatting.DARK_BLUE.getName()), create("killedByTeam." + Formatting.DARK_GREEN.getName()), create("killedByTeam." + Formatting.DARK_AQUA.getName()), create("killedByTeam." + Formatting.DARK_RED.getName()), create("killedByTeam." + Formatting.DARK_PURPLE.getName()), create("killedByTeam." + Formatting.GOLD.getName()), create("killedByTeam." + Formatting.GRAY.getName()), create("killedByTeam." + Formatting.DARK_GRAY.getName()), create("killedByTeam." + Formatting.BLUE.getName()), 
/*     */       create("killedByTeam." + Formatting.GREEN.getName()), create("killedByTeam." + Formatting.AQUA.getName()), create("killedByTeam." + Formatting.RED.getName()), create("killedByTeam." + Formatting.LIGHT_PURPLE.getName()), create("killedByTeam." + Formatting.YELLOW.getName()), create("killedByTeam." + Formatting.WHITE.getName()) };
/*     */   private final String name;
/*     */   private final boolean readOnly;
/*     */   private final RenderType defaultRenderType;
/*     */   
/*     */   public static ScoreboardCriterion create(String name, boolean readOnly, RenderType defaultRenderType) {
/*  85 */     ScoreboardCriterion scoreboardCriterion = new ScoreboardCriterion(name, readOnly, defaultRenderType);
/*  86 */     SIMPLE_CRITERIA.put(name, scoreboardCriterion);
/*  87 */     return scoreboardCriterion;
/*     */   }
/*     */   
/*     */   public static ScoreboardCriterion create(String name) {
/*  91 */     return create(name, false, RenderType.INTEGER);
/*     */   }
/*     */   
/*     */   protected ScoreboardCriterion(String name) {
/*  95 */     this(name, false, RenderType.INTEGER);
/*     */   }
/*     */   
/*     */   protected ScoreboardCriterion(String name, boolean readOnly, RenderType defaultRenderType) {
/*  99 */     this.name = name;
/* 100 */     this.readOnly = readOnly;
/* 101 */     this.defaultRenderType = defaultRenderType;
/* 102 */     CRITERIA.put(name, this);
/*     */   }
/*     */   
/*     */   public static Set<String> getAllSimpleCriteria() {
/* 106 */     return (Set<String>)ImmutableSet.copyOf(SIMPLE_CRITERIA.keySet());
/*     */   }
/*     */   
/*     */   public static Optional<ScoreboardCriterion> getOrCreateStatCriterion(String name) {
/* 110 */     ScoreboardCriterion scoreboardCriterion = CRITERIA.get(name);
/* 111 */     if (scoreboardCriterion != null) {
/* 112 */       return Optional.of(scoreboardCriterion);
/*     */     }
/* 114 */     int i = name.indexOf(':');
/* 115 */     if (i < 0)
/* 116 */       return Optional.empty(); 
/* 117 */     return Registries.STAT_TYPE.getOptionalValue(Identifier.splitOn(name.substring(0, i), '.'))
/*     */       
/* 119 */       .flatMap(type -> getOrCreateStatCriterion(type, Identifier.splitOn(string.substring(i + 1), '.')));
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T> Optional<ScoreboardCriterion> getOrCreateStatCriterion(StatType<T> statType, Identifier id) {
/* 124 */     Objects.requireNonNull(statType); return statType.getRegistry().getOptionalValue(id).map(statType::getOrCreateStat);
/*     */   }
/*     */   
/*     */   public String getName() {
/* 128 */     return this.name;
/*     */   }
/*     */   
/*     */   public boolean isReadOnly() {
/* 132 */     return this.readOnly;
/*     */   }
/*     */   
/*     */   public RenderType getDefaultRenderType() {
/* 136 */     return this.defaultRenderType;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.STRING.comapFlatMap(name -> (DataResult)getOrCreateStatCriterion(name).<DataResult>map(DataResult::success).orElse(DataResult.error(())), ScoreboardCriterion::getName);
/*     */   }
/*     */   
/*     */   public enum RenderType implements StringIdentifiable { INTEGER("integer"),
/*     */     HEARTS("hearts");
/*     */     private final String name;
/*     */     public static final StringIdentifiable.EnumCodec<RenderType> CODEC = StringIdentifiable.createCodec(RenderType::values);
/*     */     
/*     */     RenderType(String name) {
/* 149 */       this.name = name;
/*     */     }
/*     */     
/*     */     public String getName() {
/* 153 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 158 */       return this.name;
/*     */     }
/*     */     
/*     */     public static RenderType getType(String name) {
/* 162 */       return (RenderType)CODEC.byId(name, INTEGER);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
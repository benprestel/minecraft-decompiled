/*    */ package net.minecraft.scoreboard;
/*    */ 
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public enum ScoreboardDisplaySlot
/*    */   implements StringIdentifiable
/*    */ {
/*    */   LIST(0, "list"),
/*    */   SIDEBAR(1, "sidebar"),
/*    */   BELOW_NAME(2, "below_name"),
/*    */   TEAM_BLACK(3, "sidebar.team.black"),
/*    */   TEAM_DARK_BLUE(4, "sidebar.team.dark_blue"),
/*    */   TEAM_DARK_GREEN(5, "sidebar.team.dark_green"),
/*    */   TEAM_DARK_AQUA(6, "sidebar.team.dark_aqua"),
/*    */   TEAM_DARK_RED(7, "sidebar.team.dark_red"),
/*    */   TEAM_DARK_PURPLE(8, "sidebar.team.dark_purple"),
/*    */   TEAM_GOLD(9, "sidebar.team.gold"),
/*    */   TEAM_GRAY(10, "sidebar.team.gray"),
/*    */   TEAM_DARK_GRAY(11, "sidebar.team.dark_gray"),
/*    */   TEAM_BLUE(12, "sidebar.team.blue"),
/*    */   TEAM_GREEN(13, "sidebar.team.green"),
/*    */   TEAM_AQUA(14, "sidebar.team.aqua"),
/*    */   TEAM_RED(15, "sidebar.team.red"),
/*    */   TEAM_LIGHT_PURPLE(16, "sidebar.team.light_purple"),
/*    */   TEAM_YELLOW(17, "sidebar.team.yellow"),
/*    */   TEAM_WHITE(18, "sidebar.team.white");
/*    */   public static final StringIdentifiable.EnumCodec<ScoreboardDisplaySlot> CODEC;
/*    */   public static final IntFunction<ScoreboardDisplaySlot> FROM_ID;
/*    */   private final int id;
/*    */   private final String name;
/*    */   
/*    */   ScoreboardDisplaySlot(int id, String name) {
/* 38 */     this.id = id;
/* 39 */     this.name = name;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 43 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 48 */     return this.name;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static ScoreboardDisplaySlot fromFormatting(Formatting formatting) {
/* 53 */     switch (null.field_45180[formatting.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: case 17: case 18: case 19: case 20: case 21: case 22: break; }  return 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 70 */       null;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = StringIdentifiable.createCodec(ScoreboardDisplaySlot::values);
/*    */     FROM_ID = ValueLists.createIndexToValueFunction(ScoreboardDisplaySlot::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardDisplaySlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
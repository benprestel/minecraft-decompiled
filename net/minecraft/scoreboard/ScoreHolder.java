/*    */ package net.minecraft.scoreboard;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import net.minecraft.text.HoverEvent;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public interface ScoreHolder {
/*    */   public static final String WILDCARD_NAME = "*";
/*    */   
/*    */   public static final ScoreHolder WILDCARD = new ScoreHolder() {
/*    */       public String getNameForScoreboard() {
/* 13 */         return "*";
/*    */       }
/*    */     };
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
/*    */   @Nullable
/*    */   default Text getDisplayName() {
/* 30 */     return null;
/*    */   }
/*    */   
/*    */   default Text getStyledDisplayName() {
/* 34 */     Text text = getDisplayName();
/* 35 */     if (text != null)
/* 36 */       return (Text)text.copy().styled(style -> style.withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.literal(getNameForScoreboard())))); 
/* 37 */     return (Text)Text.literal(getNameForScoreboard());
/*    */   }
/*    */   
/*    */   static ScoreHolder fromName(String name) {
/* 41 */     if (name.equals("*")) {
/* 42 */       return WILDCARD;
/*    */     }
/* 44 */     MutableText mutableText = Text.literal(name);
/* 45 */     return new ScoreHolder(name, (Text)mutableText)
/*    */       {
/*    */         public String getNameForScoreboard() {
/* 48 */           return this.field_47539;
/*    */         }
/*    */ 
/*    */         
/*    */         public Text getStyledDisplayName() {
/* 53 */           return this.field_47540;
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */   
/*    */   static ScoreHolder fromProfile(GameProfile gameProfile) {
/* 60 */     String string = gameProfile.getName();
/* 61 */     return new ScoreHolder(string)
/*    */       {
/*    */         public String getNameForScoreboard() {
/* 64 */           return this.field_47541;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   String getNameForScoreboard();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
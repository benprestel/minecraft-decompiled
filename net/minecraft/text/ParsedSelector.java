/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import net.minecraft.command.EntitySelector;
/*    */ import net.minecraft.command.EntitySelectorReader;
/*    */ 
/*    */ public final class ParsedSelector extends Record {
/*    */   private final String comp_3067;
/*    */   
/*    */   public static DataResult<ParsedSelector> parse(String selector) {
/*    */     try {
/* 15 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(new StringReader(selector), true);
/* 16 */       return DataResult.success(new ParsedSelector(selector, entitySelectorReader.read()));
/* 17 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 18 */       return DataResult.error(() -> "Invalid selector component: " + string + ": " + commandSyntaxException.getMessage());
/*    */     } 
/*    */   }
/*    */   private final EntitySelector comp_3068; public static final Codec<ParsedSelector> CODEC = Codec.STRING.comapFlatMap(ParsedSelector::parse, ParsedSelector::comp_3067);
/*    */   public boolean equals(Object o) {
/* 23 */     if (o instanceof ParsedSelector) { ParsedSelector parsedSelector = (ParsedSelector)o; if (this.comp_3067.equals(parsedSelector.comp_3067)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 27 */     return this.comp_3067.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 31 */     return this.comp_3067;
/*    */   }
/*    */   
/*    */   public ParsedSelector(String string, EntitySelector entitySelector) {
/*    */     this.comp_3067 = string;
/*    */     this.comp_3068 = entitySelector;
/*    */   }
/*    */   
/*    */   public String comp_3067() {
/*    */     return this.comp_3067;
/*    */   }
/*    */   
/*    */   public EntitySelector comp_3068() {
/*    */     return this.comp_3068;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\ParsedSelector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
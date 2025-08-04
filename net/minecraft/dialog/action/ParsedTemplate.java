/*    */ package net.minecraft.dialog.action;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.Map;
/*    */ import net.minecraft.command.MacroInvocation;
/*    */ 
/*    */ public class ParsedTemplate {
/*    */   public static final Codec<ParsedTemplate> CODEC;
/*    */   public static final Codec<String> NAME_CODEC;
/*    */   
/*    */   static {
/* 12 */     CODEC = Codec.STRING.comapFlatMap(ParsedTemplate::parse, parsedTemplate -> parsedTemplate.raw); NAME_CODEC = Codec.STRING.validate(name -> MacroInvocation.isValidMacroName(name) ? DataResult.success(name) : DataResult.error(()));
/*    */   }
/*    */   private final String raw; private final MacroInvocation parsed;
/*    */   
/*    */   private ParsedTemplate(String raw, MacroInvocation parsed) {
/* 17 */     this.raw = raw;
/* 18 */     this.parsed = parsed;
/*    */   }
/*    */   
/*    */   private static DataResult<ParsedTemplate> parse(String raw) {
/*    */     MacroInvocation macroInvocation;
/*    */     try {
/* 24 */       macroInvocation = MacroInvocation.parse(raw);
/* 25 */     } catch (Exception exception) {
/* 26 */       return DataResult.error(() -> "Failed to parse template " + string + ": " + exception.getMessage());
/*    */     } 
/*    */     
/* 29 */     return DataResult.success(new ParsedTemplate(raw, macroInvocation));
/*    */   }
/*    */   
/*    */   public String apply(Map<String, String> args) {
/* 33 */     List<String> list = this.parsed.variables().stream().map(variable -> (String)map.getOrDefault(variable, "")).toList();
/* 34 */     return this.parsed.apply(list);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\ParsedTemplate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
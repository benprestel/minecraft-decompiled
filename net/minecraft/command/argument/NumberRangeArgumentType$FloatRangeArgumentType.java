/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FloatRangeArgumentType
/*    */   implements NumberRangeArgumentType<NumberRange.DoubleRange>
/*    */ {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0..5.2", "0", "-5.4", "-100.76..", "..100" });
/*    */   
/*    */   public static NumberRange.DoubleRange getRangeArgument(CommandContext<ServerCommandSource> context, String name) {
/* 25 */     return (NumberRange.DoubleRange)context.getArgument(name, NumberRange.DoubleRange.class);
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange parse(StringReader stringReader) throws CommandSyntaxException {
/* 29 */     return NumberRange.DoubleRange.parse(stringReader);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 34 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NumberRangeArgumentType$FloatRangeArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
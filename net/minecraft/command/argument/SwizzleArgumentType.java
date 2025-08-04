/*    */ package net.minecraft.command.argument;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class SwizzleArgumentType implements ArgumentType<EnumSet<Direction.Axis>> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "xyz", "x" });
/*    */   private static final SimpleCommandExceptionType INVALID_SWIZZLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.swizzle.invalid"));
/*    */   
/*    */   public static SwizzleArgumentType swizzle() {
/* 20 */     return new SwizzleArgumentType();
/*    */   }
/*    */   
/*    */   public static EnumSet<Direction.Axis> getSwizzle(CommandContext<ServerCommandSource> context, String name) {
/* 24 */     return (EnumSet<Direction.Axis>)context.getArgument(name, EnumSet.class);
/*    */   }
/*    */   
/*    */   public EnumSet<Direction.Axis> parse(StringReader stringReader) throws CommandSyntaxException {
/* 28 */     EnumSet<Direction.Axis> enumSet = EnumSet.noneOf(Direction.Axis.class);
/*    */     
/* 30 */     while (stringReader.canRead() && stringReader.peek() != ' ') {
/* 31 */       Direction.Axis axis; char c = stringReader.read();
/*    */       
/* 33 */       switch (c) { case 'x':
/* 34 */           axis = Direction.Axis.X; break;
/* 35 */         case 'y': axis = Direction.Axis.Y; break;
/* 36 */         case 'z': axis = Direction.Axis.Z; break;
/* 37 */         default: throw INVALID_SWIZZLE_EXCEPTION.createWithContext(stringReader); }
/*    */       
/* 39 */       if (enumSet.contains(axis)) {
/* 40 */         throw INVALID_SWIZZLE_EXCEPTION.createWithContext(stringReader);
/*    */       }
/*    */       
/* 43 */       enumSet.add(axis);
/*    */     } 
/*    */     
/* 46 */     return enumSet;
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 51 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\SwizzleArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class AngleArgumentType
/*    */   implements ArgumentType<AngleArgumentType.Angle> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0", "~", "~-5" });
/*    */   
/*    */   public static AngleArgumentType angle() {
/* 20 */     return new AngleArgumentType();
/*    */   }
/*    */   public static final SimpleCommandExceptionType INCOMPLETE_ANGLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.angle.incomplete")); public static final SimpleCommandExceptionType INVALID_ANGLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.angle.invalid"));
/*    */   public static float getAngle(CommandContext<ServerCommandSource> context, String name) {
/* 24 */     return ((Angle)context.getArgument(name, Angle.class)).getAngle((ServerCommandSource)context.getSource());
/*    */   }
/*    */   
/*    */   public Angle parse(StringReader stringReader) throws CommandSyntaxException {
/* 28 */     if (!stringReader.canRead()) {
/* 29 */       throw INCOMPLETE_ANGLE_EXCEPTION.createWithContext(stringReader);
/*    */     }
/* 31 */     boolean bl = CoordinateArgument.isRelative(stringReader);
/* 32 */     float f = (stringReader.canRead() && stringReader.peek() != ' ') ? stringReader.readFloat() : 0.0F;
/* 33 */     if (Float.isNaN(f) || Float.isInfinite(f))
/*    */     {
/*    */       
/* 36 */       throw INVALID_ANGLE_EXCEPTION.createWithContext(stringReader);
/*    */     }
/*    */     return new Angle(f, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 43 */     return EXAMPLES;
/*    */   }
/*    */   
/*    */   public static final class Angle {
/*    */     private final float angle;
/*    */     private final boolean relative;
/*    */     
/*    */     Angle(float angle, boolean relative) {
/* 51 */       this.angle = angle;
/* 52 */       this.relative = relative;
/*    */     }
/*    */     
/*    */     public float getAngle(ServerCommandSource source) {
/* 56 */       return MathHelper.wrapDegrees(this.relative ? (this.angle + (source.getRotation()).y) : this.angle);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\AngleArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
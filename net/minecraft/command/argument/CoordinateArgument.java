/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ public class CoordinateArgument
/*    */ {
/*    */   private static final char TILDE = '~';
/*    */   public static final SimpleCommandExceptionType MISSING_COORDINATE = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.missing.double"));
/*    */   
/*    */   public CoordinateArgument(boolean relative, double value) {
/* 16 */     this.relative = relative;
/* 17 */     this.value = value;
/*    */   }
/*    */   public static final SimpleCommandExceptionType MISSING_BLOCK_POSITION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.missing.int")); private final boolean relative; private final double value;
/*    */   public double toAbsoluteCoordinate(double offset) {
/* 21 */     return this.relative ? (this.value + offset) : this.value;
/*    */   }
/*    */   
/*    */   public static CoordinateArgument parse(StringReader reader, boolean centerIntegers) throws CommandSyntaxException {
/* 25 */     if (reader.canRead() && reader.peek() == '^')
/* 26 */       throw Vec3ArgumentType.MIXED_COORDINATE_EXCEPTION.createWithContext(reader); 
/* 27 */     if (!reader.canRead()) {
/* 28 */       throw MISSING_COORDINATE.createWithContext(reader);
/*    */     }
/* 30 */     boolean bl = isRelative(reader);
/* 31 */     int i = reader.getCursor();
/* 32 */     double d = (reader.canRead() && reader.peek() != ' ') ? reader.readDouble() : 0.0D;
/* 33 */     String string = reader.getString().substring(i, reader.getCursor());
/* 34 */     if (bl && string.isEmpty()) {
/* 35 */       return new CoordinateArgument(true, 0.0D);
/*    */     }
/* 37 */     if (!string.contains(".") && !bl && centerIntegers) {
/* 38 */       d += 0.5D;
/*    */     }
/*    */     
/* 41 */     return new CoordinateArgument(bl, d);
/*    */   }
/*    */ 
/*    */   
/*    */   public static CoordinateArgument parse(StringReader reader) throws CommandSyntaxException {
/*    */     double d;
/* 47 */     if (reader.canRead() && reader.peek() == '^')
/* 48 */       throw Vec3ArgumentType.MIXED_COORDINATE_EXCEPTION.createWithContext(reader); 
/* 49 */     if (!reader.canRead()) {
/* 50 */       throw MISSING_BLOCK_POSITION.createWithContext(reader);
/*    */     }
/* 52 */     boolean bl = isRelative(reader);
/*    */     
/* 54 */     if (reader.canRead() && reader.peek() != ' ') {
/* 55 */       d = bl ? reader.readDouble() : reader.readInt();
/*    */     } else {
/* 57 */       d = 0.0D;
/*    */     } 
/*    */     
/* 60 */     return new CoordinateArgument(bl, d);
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean isRelative(StringReader reader) {
/*    */     boolean bl;
/* 66 */     if (reader.peek() == '~') {
/* 67 */       bl = true;
/* 68 */       reader.skip();
/*    */     } else {
/* 70 */       bl = false;
/*    */     } 
/*    */     
/* 73 */     return bl;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 77 */     if (this == o)
/* 78 */       return true; 
/* 79 */     if (!(o instanceof CoordinateArgument))
/* 80 */       return false; 
/*    */     CoordinateArgument coordinateArgument = (CoordinateArgument)o;
/* 82 */     return (this.relative != coordinateArgument.relative) ? false : ((Double.compare(coordinateArgument.value, this.value) == 0));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 87 */     i = this.relative ? 1 : 0;
/* 88 */     long l = Double.doubleToLongBits(this.value);
/* 89 */     return 31 * i + (int)(l ^ l >>> 32L);
/*    */   }
/*    */   
/*    */   public boolean isRelative() {
/* 93 */     return this.relative;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\CoordinateArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
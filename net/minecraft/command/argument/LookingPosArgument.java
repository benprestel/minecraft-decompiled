/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class LookingPosArgument implements PosArgument {
/*     */   public static final char CARET = '^';
/*     */   private final double x;
/*     */   private final double y;
/*     */   private final double z;
/*     */   
/*     */   public LookingPosArgument(double x, double y, double z) {
/*  18 */     this.x = x;
/*  19 */     this.y = y;
/*  20 */     this.z = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getPos(ServerCommandSource source) {
/*  25 */     Vec2f vec2f = source.getRotation();
/*  26 */     Vec3d vec3d = source.getEntityAnchor().positionAt(source);
/*  27 */     float f = MathHelper.cos((vec2f.y + 90.0F) * 0.017453292F);
/*  28 */     float g = MathHelper.sin((vec2f.y + 90.0F) * 0.017453292F);
/*  29 */     float h = MathHelper.cos(-vec2f.x * 0.017453292F);
/*  30 */     float i = MathHelper.sin(-vec2f.x * 0.017453292F);
/*  31 */     float j = MathHelper.cos((-vec2f.x + 90.0F) * 0.017453292F);
/*  32 */     float k = MathHelper.sin((-vec2f.x + 90.0F) * 0.017453292F);
/*  33 */     Vec3d vec3d2 = new Vec3d((f * h), i, (g * h));
/*  34 */     Vec3d vec3d3 = new Vec3d((f * j), k, (g * j));
/*  35 */     Vec3d vec3d4 = vec3d2.crossProduct(vec3d3).multiply(-1.0D);
/*  36 */     double d = vec3d2.x * this.z + vec3d3.x * this.y + vec3d4.x * this.x;
/*  37 */     double e = vec3d2.y * this.z + vec3d3.y * this.y + vec3d4.y * this.x;
/*  38 */     double l = vec3d2.z * this.z + vec3d3.z * this.y + vec3d4.z * this.x;
/*  39 */     return new Vec3d(vec3d.x + d, vec3d.y + e, vec3d.z + l);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec2f getRotation(ServerCommandSource source) {
/*  44 */     return Vec2f.ZERO;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isXRelative() {
/*  49 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isYRelative() {
/*  54 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isZRelative() {
/*  59 */     return true;
/*     */   }
/*     */   
/*     */   public static LookingPosArgument parse(StringReader reader) throws CommandSyntaxException {
/*  63 */     int i = reader.getCursor();
/*  64 */     double d = readCoordinate(reader, i);
/*  65 */     if (!reader.canRead() || reader.peek() != ' ') {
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
/*  77 */       reader.setCursor(i);
/*  78 */       throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip(); double e = readCoordinate(reader, i); if (!reader.canRead() || reader.peek() != ' ') {
/*     */       reader.setCursor(i); throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip();
/*     */     double f = readCoordinate(reader, i);
/*  83 */     return new LookingPosArgument(d, e, f); } private static double readCoordinate(StringReader reader, int startingCursorPos) throws CommandSyntaxException { if (!reader.canRead())
/*  84 */       throw CoordinateArgument.MISSING_COORDINATE.createWithContext(reader); 
/*  85 */     if (reader.peek() != '^') {
/*  86 */       reader.setCursor(startingCursorPos);
/*  87 */       throw Vec3ArgumentType.MIXED_COORDINATE_EXCEPTION.createWithContext(reader);
/*     */     } 
/*  89 */     reader.skip();
/*  90 */     return (reader.canRead() && reader.peek() != ' ') ? reader.readDouble() : 0.0D; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  95 */     if (this == o) {
/*  96 */       return true;
/*     */     }
/*  98 */     if (!(o instanceof LookingPosArgument))
/*  99 */       return false;  LookingPosArgument lookingPosArgument = (LookingPosArgument)o;
/* 100 */     return (this.x == lookingPosArgument.x && this.y == lookingPosArgument.y && this.z == lookingPosArgument.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 105 */     return Objects.hash(new Object[] { Double.valueOf(this.x), Double.valueOf(this.y), Double.valueOf(this.z) });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\LookingPosArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class DefaultPosArgument implements PosArgument {
/*     */   private final CoordinateArgument x;
/*     */   private final CoordinateArgument y;
/*     */   private final CoordinateArgument z;
/*     */   
/*     */   public DefaultPosArgument(CoordinateArgument x, CoordinateArgument y, CoordinateArgument z) {
/*  15 */     this.x = x;
/*  16 */     this.y = y;
/*  17 */     this.z = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getPos(ServerCommandSource source) {
/*  22 */     Vec3d vec3d = source.getPosition();
/*  23 */     return new Vec3d(this.x.toAbsoluteCoordinate(vec3d.x), this.y.toAbsoluteCoordinate(vec3d.y), this.z.toAbsoluteCoordinate(vec3d.z));
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec2f getRotation(ServerCommandSource source) {
/*  28 */     Vec2f vec2f = source.getRotation();
/*  29 */     return new Vec2f((float)this.x.toAbsoluteCoordinate(vec2f.x), (float)this.y.toAbsoluteCoordinate(vec2f.y));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isXRelative() {
/*  34 */     return this.x.isRelative();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isYRelative() {
/*  39 */     return this.y.isRelative();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isZRelative() {
/*  44 */     return this.z.isRelative();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  48 */     if (this == o)
/*  49 */       return true; 
/*  50 */     if (!(o instanceof DefaultPosArgument))
/*  51 */       return false;  DefaultPosArgument defaultPosArgument = (DefaultPosArgument)o;
/*  52 */     if (!this.x.equals(defaultPosArgument.x)) {
/*  53 */       return false;
/*     */     }
/*  55 */     return !this.y.equals(defaultPosArgument.y) ? false : this.z.equals(defaultPosArgument.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DefaultPosArgument parse(StringReader reader) throws CommandSyntaxException {
/*  60 */     int i = reader.getCursor();
/*  61 */     CoordinateArgument coordinateArgument = CoordinateArgument.parse(reader);
/*  62 */     if (!reader.canRead() || reader.peek() != ' ') {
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
/*  74 */       reader.setCursor(i);
/*  75 */       throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip(); CoordinateArgument coordinateArgument2 = CoordinateArgument.parse(reader); if (!reader.canRead() || reader.peek() != ' ') {
/*     */       reader.setCursor(i); throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip();
/*     */     CoordinateArgument coordinateArgument3 = CoordinateArgument.parse(reader);
/*  80 */     return new DefaultPosArgument(coordinateArgument, coordinateArgument2, coordinateArgument3); } public static DefaultPosArgument parse(StringReader reader, boolean centerIntegers) throws CommandSyntaxException { int i = reader.getCursor();
/*  81 */     CoordinateArgument coordinateArgument = CoordinateArgument.parse(reader, centerIntegers);
/*  82 */     if (!reader.canRead() || reader.peek() != ' ') {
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
/*  94 */       reader.setCursor(i);
/*  95 */       throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip(); CoordinateArgument coordinateArgument2 = CoordinateArgument.parse(reader, false); if (!reader.canRead() || reader.peek() != ' ') {
/*     */       reader.setCursor(i); throw Vec3ArgumentType.INCOMPLETE_EXCEPTION.createWithContext(reader);
/*     */     }  reader.skip();
/*     */     CoordinateArgument coordinateArgument3 = CoordinateArgument.parse(reader, centerIntegers);
/* 100 */     return new DefaultPosArgument(coordinateArgument, coordinateArgument2, coordinateArgument3); } public static DefaultPosArgument absolute(double x, double y, double z) { return new DefaultPosArgument(new CoordinateArgument(false, x), new CoordinateArgument(false, y), new CoordinateArgument(false, z)); }
/*     */ 
/*     */   
/*     */   public static DefaultPosArgument absolute(Vec2f vec) {
/* 104 */     return new DefaultPosArgument(new CoordinateArgument(false, vec.x), new CoordinateArgument(false, vec.y), new CoordinateArgument(true, 0.0D));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 108 */     i = this.x.hashCode();
/* 109 */     i = 31 * i + this.y.hashCode();
/* 110 */     return 31 * i + this.z.hashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\DefaultPosArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
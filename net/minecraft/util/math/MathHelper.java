/*      */ package net.minecraft.util.math;
/*      */ 
/*      */ import java.util.Locale;
/*      */ import java.util.UUID;
/*      */ import java.util.function.IntPredicate;
/*      */ import java.util.stream.IntStream;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import org.apache.commons.lang3.math.Fraction;
/*      */ import org.apache.commons.lang3.math.NumberUtils;
/*      */ import org.joml.Math;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MathHelper
/*      */ {
/*      */   private static final long field_29852 = 61440L;
/*      */   private static final long HALF_PI_RADIANS_SINE_TABLE_INDEX = 16384L;
/*      */   private static final long field_29854 = -4611686018427387904L;
/*      */   private static final long field_29855 = -9223372036854775808L;
/*      */   public static final float PI = 3.1415927F;
/*      */   public static final float HALF_PI = 1.5707964F;
/*      */   public static final float TAU = 6.2831855F;
/*      */   public static final float RADIANS_PER_DEGREE = 0.017453292F;
/*      */   public static final float DEGREES_PER_RADIAN = 57.295776F;
/*      */   public static final float EPSILON = 1.0E-5F;
/*      */   public static final float SQUARE_ROOT_OF_TWO;
/*      */   private static final float DEGREES_TO_SINE_TABLE_INDEX = 10430.378F;
/*      */   public static final Vector3f Y_AXIS;
/*      */   public static final Vector3f X_AXIS;
/*      */   public static final Vector3f Z_AXIS;
/*      */   private static final float[] SINE_TABLE;
/*      */   private static final Random RANDOM;
/*      */   private static final int[] MULTIPLY_DE_BRUIJN_BIT_POSITION;
/*      */   private static final double ARCSINE_MACLAURIN_3 = 0.16666666666666666D;
/*      */   private static final int field_29858 = 8;
/*      */   private static final int ARCSINE_TABLE_LENGTH = 257;
/*      */   private static final double ROUNDER_256THS;
/*      */   private static final double[] ARCSINE_TABLE;
/*      */   private static final double[] COSINE_OF_ARCSINE_TABLE;
/*      */   
/*      */   public static float sin(float value) {
/*   93 */     return SINE_TABLE[(int)(value * 10430.378F) & 0xFFFF];
/*      */   }
/*      */   
/*      */   public static float cos(float value) {
/*   97 */     return SINE_TABLE[(int)(value * 10430.378F + 16384.0F) & 0xFFFF];
/*      */   }
/*      */   
/*      */   public static float sqrt(float value) {
/*  101 */     return (float)Math.sqrt(value);
/*      */   }
/*      */   
/*      */   public static int floor(float value) {
/*  105 */     int i = (int)value;
/*  106 */     return (value < i) ? (i - 1) : i;
/*      */   }
/*      */   
/*      */   public static int floor(double value) {
/*  110 */     int i = (int)value;
/*  111 */     return (value < i) ? (i - 1) : i;
/*      */   }
/*      */   
/*      */   public static long lfloor(double value) {
/*  115 */     long l = (long)value;
/*  116 */     return (value < l) ? (l - 1L) : l;
/*      */   }
/*      */   
/*      */   public static float abs(float value) {
/*  120 */     return Math.abs(value);
/*      */   }
/*      */   
/*      */   public static int abs(int value) {
/*  124 */     return Math.abs(value);
/*      */   }
/*      */   
/*      */   public static int ceil(float value) {
/*  128 */     int i = (int)value;
/*  129 */     return (value > i) ? (i + 1) : i;
/*      */   }
/*      */   
/*      */   public static int ceil(double value) {
/*  133 */     int i = (int)value;
/*  134 */     return (value > i) ? (i + 1) : i;
/*      */   }
/*      */   
/*      */   public static int clamp(int value, int min, int max) {
/*  138 */     return Math.min(Math.max(value, min), max);
/*      */   }
/*      */   
/*      */   public static long clamp(long value, long min, long max) {
/*  142 */     return Math.min(Math.max(value, min), max);
/*      */   }
/*      */   
/*      */   public static float clamp(float value, float min, float max) {
/*  146 */     return (value < min) ? min : Math.min(value, max);
/*      */   }
/*      */   
/*      */   public static double clamp(double value, double min, double max) {
/*  150 */     return (value < min) ? min : Math.min(value, max);
/*      */   }
/*      */   
/*      */   public static double clampedLerp(double start, double end, double delta) {
/*  154 */     if (delta < 0.0D) {
/*  155 */       return start;
/*      */     }
/*  157 */     return (delta > 1.0D) ? end : lerp(delta, start, end);
/*      */   }
/*      */ 
/*      */   
/*      */   public static float clampedLerp(float start, float end, float delta) {
/*  162 */     if (delta < 0.0F) {
/*  163 */       return start;
/*      */     }
/*  165 */     return (delta > 1.0F) ? end : lerp(delta, start, end);
/*      */   }
/*      */ 
/*      */   
/*      */   public static double absMax(double a, double b) {
/*  170 */     if (a < 0.0D) {
/*  171 */       a = -a;
/*      */     }
/*      */     
/*  174 */     if (b < 0.0D) {
/*  175 */       b = -b;
/*      */     }
/*      */     
/*  178 */     return Math.max(a, b);
/*      */   }
/*      */   
/*      */   public static int floorDiv(int dividend, int divisor) {
/*  182 */     return Math.floorDiv(dividend, divisor);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nextInt(Random random, int min, int max) {
/*  194 */     return (min >= max) ? min : (random.nextInt(max - min + 1) + min);
/*      */   }
/*      */   
/*      */   public static float nextFloat(Random random, float min, float max) {
/*  198 */     return (min >= max) ? min : (random.nextFloat() * (max - min) + min);
/*      */   }
/*      */   
/*      */   public static double nextDouble(Random random, double min, double max) {
/*  202 */     return (min >= max) ? min : (random.nextDouble() * (max - min) + min);
/*      */   }
/*      */   
/*      */   public static boolean approximatelyEquals(float a, float b) {
/*  206 */     return (Math.abs(b - a) < 1.0E-5F);
/*      */   }
/*      */   
/*      */   public static boolean approximatelyEquals(double a, double b) {
/*  210 */     return (Math.abs(b - a) < 9.999999747378752E-6D);
/*      */   }
/*      */   
/*      */   public static int floorMod(int dividend, int divisor) {
/*  214 */     return Math.floorMod(dividend, divisor);
/*      */   }
/*      */   
/*      */   public static float floorMod(float dividend, float divisor) {
/*  218 */     return (dividend % divisor + divisor) % divisor;
/*      */   }
/*      */   
/*      */   public static double floorMod(double dividend, double divisor) {
/*  222 */     return (dividend % divisor + divisor) % divisor;
/*      */   }
/*      */   
/*      */   public static boolean isMultipleOf(int a, int b) {
/*  226 */     return (a % b == 0);
/*      */   }
/*      */   
/*      */   public static byte packDegrees(float degrees) {
/*  230 */     return (byte)floor(degrees * 256.0F / 360.0F);
/*      */   }
/*      */   
/*      */   public static float unpackDegrees(byte packedDegrees) {
/*  234 */     return (packedDegrees * 360) / 256.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int wrapDegrees(int degrees) {
/*  241 */     int i = degrees % 360;
/*  242 */     if (i >= 180) {
/*  243 */       i -= 360;
/*      */     }
/*      */     
/*  246 */     if (i < -180) {
/*  247 */       i += 360;
/*      */     }
/*      */     
/*  250 */     return i;
/*      */   }
/*      */   
/*      */   public static float wrapDegrees(long degrees) {
/*  254 */     float f = (float)(degrees % 360L);
/*  255 */     if (f >= 180.0F) {
/*  256 */       f -= 360.0F;
/*      */     }
/*      */     
/*  259 */     if (f < -180.0F) {
/*  260 */       f += 360.0F;
/*      */     }
/*      */     
/*  263 */     return f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float wrapDegrees(float degrees) {
/*  270 */     float f = degrees % 360.0F;
/*  271 */     if (f >= 180.0F) {
/*  272 */       f -= 360.0F;
/*      */     }
/*      */     
/*  275 */     if (f < -180.0F) {
/*  276 */       f += 360.0F;
/*      */     }
/*      */     
/*  279 */     return f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double wrapDegrees(double degrees) {
/*  286 */     double d = degrees % 360.0D;
/*  287 */     if (d >= 180.0D) {
/*  288 */       d -= 360.0D;
/*      */     }
/*      */     
/*  291 */     if (d < -180.0D) {
/*  292 */       d += 360.0D;
/*      */     }
/*      */     
/*  295 */     return d;
/*      */   }
/*      */   
/*      */   public static float subtractAngles(float start, float end) {
/*  299 */     return wrapDegrees(end - start);
/*      */   }
/*      */   
/*      */   public static float angleBetween(float first, float second) {
/*  303 */     return abs(subtractAngles(first, second));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float clampAngle(float value, float mean, float delta) {
/*  317 */     float f = subtractAngles(value, mean);
/*  318 */     float g = clamp(f, -delta, delta);
/*  319 */     return mean - g;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float stepTowards(float from, float to, float step) {
/*  326 */     step = abs(step);
/*  327 */     return (from < to) ? clamp(from + step, from, to) : clamp(from - step, to, from);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float stepUnwrappedAngleTowards(float from, float to, float step) {
/*  334 */     float f = subtractAngles(from, to);
/*  335 */     return stepTowards(from, from + f, step);
/*      */   }
/*      */   
/*      */   public static int parseInt(String string, int fallback) {
/*  339 */     return NumberUtils.toInt(string, fallback);
/*      */   }
/*      */   
/*      */   public static int smallestEncompassingPowerOfTwo(int value) {
/*  343 */     int i = value - 1;
/*  344 */     i |= i >> 1;
/*  345 */     i |= i >> 2;
/*  346 */     i |= i >> 4;
/*  347 */     i |= i >> 8;
/*  348 */     i |= i >> 16;
/*  349 */     return i + 1;
/*      */   }
/*      */   
/*      */   public static int smallestEncompassingSquareSideLength(int value) {
/*  353 */     if (value < 0) {
/*  354 */       throw new IllegalArgumentException("itemCount must be greater than or equal to zero");
/*      */     }
/*  356 */     return ceil(Math.sqrt(value));
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean isPowerOfTwo(int value) {
/*  361 */     return (value != 0 && (value & value - 1) == 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int ceilLog2(int value) {
/*  374 */     value = isPowerOfTwo(value) ? value : smallestEncompassingPowerOfTwo(value);
/*  375 */     return MULTIPLY_DE_BRUIJN_BIT_POSITION[(int)(value * 125613361L >> 27L) & 0x1F];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int floorLog2(int value) {
/*  388 */     return ceilLog2(value) - (isPowerOfTwo(value) ? 0 : 1);
/*      */   }
/*      */   
/*      */   public static float fractionalPart(float value) {
/*  392 */     return value - floor(value);
/*      */   }
/*      */   
/*      */   public static double fractionalPart(double value) {
/*  396 */     return value - lfloor(value);
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public static long hashCode(Vec3i vec) {
/*  401 */     return hashCode(vec.getX(), vec.getY(), vec.getZ());
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public static long hashCode(int x, int y, int z) {
/*  406 */     long l = (x * 3129871) ^ z * 116129781L ^ y;
/*  407 */     l = l * l * 42317861L + l * 11L;
/*  408 */     return l >> 16L;
/*      */   }
/*      */   
/*      */   public static UUID randomUuid(Random random) {
/*  412 */     long l = random.nextLong() & 0xFFFFFFFFFFFF0FFFL | 0x4000L;
/*  413 */     long m = random.nextLong() & 0x3FFFFFFFFFFFFFFFL | Long.MIN_VALUE;
/*  414 */     return new UUID(l, m);
/*      */   }
/*      */   
/*      */   public static UUID randomUuid() {
/*  418 */     return randomUuid(RANDOM);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double getLerpProgress(double value, double start, double end) {
/*  431 */     return (value - start) / (end - start);
/*      */   }
/*      */   
/*      */   public static float getLerpProgress(float value, float start, float end) {
/*  435 */     return (value - start) / (end - start);
/*      */   }
/*      */   
/*      */   public static boolean method_34945(Vec3d origin, Vec3d direction, Box box) {
/*  439 */     double d = (box.minX + box.maxX) * 0.5D;
/*  440 */     double e = (box.maxX - box.minX) * 0.5D;
/*  441 */     double f = origin.x - d;
/*  442 */     if (Math.abs(f) > e && f * direction.x >= 0.0D) {
/*  443 */       return false;
/*      */     }
/*  445 */     double g = (box.minY + box.maxY) * 0.5D;
/*  446 */     double h = (box.maxY - box.minY) * 0.5D;
/*  447 */     double i = origin.y - g;
/*  448 */     if (Math.abs(i) > h && i * direction.y >= 0.0D) {
/*  449 */       return false;
/*      */     }
/*  451 */     double j = (box.minZ + box.maxZ) * 0.5D;
/*  452 */     double k = (box.maxZ - box.minZ) * 0.5D;
/*  453 */     double l = origin.z - j;
/*  454 */     if (Math.abs(l) > k && l * direction.z >= 0.0D) {
/*  455 */       return false;
/*      */     }
/*  457 */     double m = Math.abs(direction.x);
/*  458 */     double n = Math.abs(direction.y);
/*  459 */     double o = Math.abs(direction.z);
/*  460 */     double p = direction.y * l - direction.z * i;
/*  461 */     if (Math.abs(p) > h * o + k * n) {
/*  462 */       return false;
/*      */     }
/*  464 */     p = direction.z * f - direction.x * l;
/*  465 */     if (Math.abs(p) > e * o + k * m) {
/*  466 */       return false;
/*      */     }
/*  468 */     p = direction.x * i - direction.y * f;
/*  469 */     return (Math.abs(p) < e * n + h * m);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double atan2(double y, double x) {
/*  492 */     double d = x * x + y * y;
/*  493 */     if (Double.isNaN(d)) {
/*  494 */       return Double.NaN;
/*      */     }
/*  496 */     boolean bl = (y < 0.0D);
/*  497 */     if (bl) {
/*  498 */       y = -y;
/*      */     }
/*      */     
/*  501 */     boolean bl2 = (x < 0.0D);
/*  502 */     if (bl2) {
/*  503 */       x = -x;
/*      */     }
/*      */     
/*  506 */     boolean bl3 = (y > x);
/*  507 */     if (bl3) {
/*  508 */       double d1 = x;
/*  509 */       x = y;
/*  510 */       y = d1;
/*      */     } 
/*      */     
/*  513 */     double e = fastInverseSqrt(d);
/*  514 */     x *= e;
/*  515 */     y *= e;
/*  516 */     double f = ROUNDER_256THS + y;
/*  517 */     int i = (int)Double.doubleToRawLongBits(f);
/*  518 */     double g = ARCSINE_TABLE[i];
/*  519 */     double h = COSINE_OF_ARCSINE_TABLE[i];
/*  520 */     double j = f - ROUNDER_256THS;
/*  521 */     double k = y * h - x * j;
/*  522 */     double l = (6.0D + k * k) * k * 0.16666666666666666D;
/*  523 */     double m = g + l;
/*  524 */     if (bl3) {
/*  525 */       m = 1.5707963267948966D - m;
/*      */     }
/*      */     
/*  528 */     if (bl2) {
/*  529 */       m = Math.PI - m;
/*      */     }
/*      */     
/*  532 */     if (bl) {
/*  533 */       m = -m;
/*      */     }
/*      */     
/*  536 */     return m;
/*      */   }
/*      */ 
/*      */   
/*      */   public static float inverseSqrt(float x) {
/*  541 */     return Math.invsqrt(x);
/*      */   }
/*      */   
/*      */   public static double inverseSqrt(double x) {
/*  545 */     return Math.invsqrt(x);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static double fastInverseSqrt(double x) {
/*  553 */     double d = 0.5D * x;
/*  554 */     long l = Double.doubleToRawLongBits(x);
/*  555 */     l = 6910469410427058090L - (l >> 1L);
/*  556 */     x = Double.longBitsToDouble(l);
/*  557 */     x *= 1.5D - d * x * x; return x;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float fastInverseCbrt(float x) {
/*  564 */     int i = Float.floatToIntBits(x);
/*  565 */     i = 1419967116 - i / 3;
/*  566 */     f = Float.intBitsToFloat(i);
/*  567 */     f = 0.6666667F * f + 1.0F / 3.0F * f * f * x;
/*  568 */     return 0.6666667F * f + 1.0F / 3.0F * f * f * x;
/*      */   }
/*      */   
/*      */   public static int hsvToRgb(float hue, float saturation, float value) {
/*  572 */     return hsvToArgb(hue, saturation, value, 0);
/*      */   }
/*      */   public static int hsvToArgb(float hue, float saturation, float value, int alpha) {
/*      */     float k, l, m;
/*  576 */     int i = (int)(hue * 6.0F) % 6;
/*  577 */     float f = hue * 6.0F - i;
/*  578 */     float g = value * (1.0F - saturation);
/*  579 */     float h = value * (1.0F - f * saturation);
/*  580 */     float j = value * (1.0F - (1.0F - f) * saturation);
/*      */ 
/*      */ 
/*      */     
/*  584 */     switch (i) {
/*      */       case 0:
/*  586 */         k = value;
/*  587 */         l = j;
/*  588 */         m = g;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  619 */         return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));case 1: k = h; l = value; m = g; return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));case 2: k = g; l = value; m = j; return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));case 3: k = g; l = h; m = value; return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));case 4: k = j; l = g; m = value; return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));case 5: k = value; l = g; m = h; return ColorHelper.getArgb(alpha, clamp((int)(k * 255.0F), 0, 255), clamp((int)(l * 255.0F), 0, 255), clamp((int)(m * 255.0F), 0, 255));
/*      */     } 
/*      */     throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + hue + ", " + saturation + ", " + value);
/*      */   } public static int idealHash(int value) {
/*  623 */     value ^= value >>> 16;
/*  624 */     value *= -2048144789;
/*  625 */     value ^= value >>> 13;
/*  626 */     value *= -1028477387;
/*  627 */     value ^= value >>> 16; return value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int binarySearch(int min, int max, IntPredicate predicate) {
/*  653 */     int i = max - min;
/*      */     
/*  655 */     while (i > 0) {
/*  656 */       int j = i / 2;
/*  657 */       int k = min + j;
/*  658 */       if (predicate.test(k)) {
/*  659 */         i = j; continue;
/*      */       } 
/*  661 */       min = k + 1;
/*  662 */       i -= j + 1;
/*      */     } 
/*      */ 
/*      */     
/*  666 */     return min;
/*      */   }
/*      */   
/*      */   public static int lerp(float delta, int start, int end) {
/*  670 */     return start + floor(delta * (end - start));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int lerpPositive(float delta, int start, int end) {
/*  687 */     int i = end - start;
/*  688 */     return start + floor(delta * (i - 1)) + ((delta > 0.0F) ? 1 : 0);
/*      */   }
/*      */   
/*      */   public static float lerp(float delta, float start, float end) {
/*  692 */     return start + delta * (end - start);
/*      */   }
/*      */   
/*      */   public static Vec3d lerp(double delta, Vec3d start, Vec3d end) {
/*  696 */     return new Vec3d(lerp(delta, start.x, end.x), lerp(delta, start.y, end.y), lerp(delta, start.z, end.z));
/*      */   }
/*      */   
/*      */   public static double lerp(double delta, double start, double end) {
/*  700 */     return start + delta * (end - start);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double lerp2(double deltaX, double deltaY, double x0y0, double x1y0, double x0y1, double x1y1) {
/*  714 */     return lerp(deltaY, lerp(deltaX, x0y0, x1y0), lerp(deltaX, x0y1, x1y1));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double lerp3(double deltaX, double deltaY, double deltaZ, double x0y0z0, double x1y0z0, double x0y1z0, double x1y1z0, double x0y0z1, double x1y0z1, double x0y1z1, double x1y1z1) {
/*  745 */     return lerp(deltaZ, lerp2(deltaX, deltaY, x0y0z0, x1y0z0, x0y1z0, x1y1z0), lerp2(deltaX, deltaY, x0y0z1, x1y0z1, x0y1z1, x1y1z1));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float catmullRom(float delta, float p0, float p1, float p2, float p3) {
/*  765 */     return 0.5F * (2.0F * p1 + (p2 - p0) * delta + (2.0F * p0 - 5.0F * p1 + 4.0F * p2 - p3) * delta * delta + (3.0F * p1 - p0 - 3.0F * p2 + p3) * delta * delta * delta);
/*      */   }
/*      */ 
/*      */   
/*      */   public static double perlinFade(double value) {
/*  770 */     return value * value * value * (value * (value * 6.0D - 15.0D) + 10.0D);
/*      */   }
/*      */   
/*      */   public static double perlinFadeDerivative(double value) {
/*  774 */     return 30.0D * value * value * (value - 1.0D) * (value - 1.0D);
/*      */   }
/*      */   
/*      */   public static int sign(double value) {
/*  778 */     if (value == 0.0D) {
/*  779 */       return 0;
/*      */     }
/*  781 */     return (value > 0.0D) ? 1 : -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public static float lerpAngleDegrees(float delta, float start, float end) {
/*  786 */     return start + delta * wrapDegrees(end - start);
/*      */   }
/*      */   
/*      */   public static double lerpAngleDegrees(double delta, double start, double end) {
/*  790 */     return start + delta * wrapDegrees(end - start);
/*      */   }
/*      */   
/*      */   public static float lerpAngleRadians(float delta, float start, float end) {
/*  794 */     float f = end - start;
/*      */     
/*  796 */     while (f < -3.1415927F) {
/*  797 */       f += 6.2831855F;
/*      */     }
/*      */     
/*  800 */     while (f >= 3.1415927F) {
/*  801 */       f -= 6.2831855F;
/*      */     }
/*      */     
/*  804 */     return start + delta * f;
/*      */   }
/*      */   
/*      */   public static float wrap(float value, float maxDeviation) {
/*  808 */     return (Math.abs(value % maxDeviation - maxDeviation * 0.5F) - maxDeviation * 0.25F) / maxDeviation * 0.25F;
/*      */   }
/*      */   
/*      */   public static float square(float n) {
/*  812 */     return n * n;
/*      */   }
/*      */   
/*      */   public static double square(double n) {
/*  816 */     return n * n;
/*      */   }
/*      */   
/*      */   public static int square(int n) {
/*  820 */     return n * n;
/*      */   }
/*      */   
/*      */   public static long square(long n) {
/*  824 */     return n * n;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double clampedMap(double value, double oldStart, double oldEnd, double newStart, double newEnd) {
/*  841 */     return clampedLerp(newStart, newEnd, getLerpProgress(value, oldStart, oldEnd));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float clampedMap(float value, float oldStart, float oldEnd, float newStart, float newEnd) {
/*  858 */     return clampedLerp(newStart, newEnd, getLerpProgress(value, oldStart, oldEnd));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double map(double value, double oldStart, double oldEnd, double newStart, double newEnd) {
/*  877 */     return lerp(getLerpProgress(value, oldStart, oldEnd), newStart, newEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float map(float value, float oldStart, float oldEnd, float newStart, float newEnd) {
/*  896 */     return lerp(getLerpProgress(value, oldStart, oldEnd), newStart, newEnd);
/*      */   }
/*      */   
/*      */   public static double method_34957(double d) {
/*  900 */     return d + (2.0D * Random.create(floor(d * 3000.0D)).nextDouble() - 1.0D) * 1.0E-7D / 2.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int roundUpToMultiple(int value, int divisor) {
/*  908 */     return ceilDiv(value, divisor) * divisor;
/*      */   }
/*      */   
/*      */   public static int ceilDiv(int a, int b) {
/*  912 */     return -Math.floorDiv(-a, b);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nextBetween(Random random, int min, int max) {
/*  926 */     return random.nextInt(max - min + 1) + min;
/*      */   }
/*      */   
/*      */   public static float nextBetween(Random random, float min, float max) {
/*  930 */     return random.nextFloat() * (max - min) + min;
/*      */   }
/*      */   
/*      */   public static float nextGaussian(Random random, float mean, float deviation) {
/*  934 */     return mean + (float)random.nextGaussian() * deviation;
/*      */   }
/*      */   
/*      */   public static double squaredHypot(double a, double b) {
/*  938 */     return a * a + b * b;
/*      */   }
/*      */   
/*      */   public static double hypot(double a, double b) {
/*  942 */     return Math.sqrt(squaredHypot(a, b));
/*      */   }
/*      */   
/*      */   public static float hypot(float a, float b) {
/*  946 */     return (float)Math.sqrt(squaredHypot(a, b));
/*      */   }
/*      */   
/*      */   public static double squaredMagnitude(double a, double b, double c) {
/*  950 */     return a * a + b * b + c * c;
/*      */   }
/*      */   
/*      */   public static double magnitude(double a, double b, double c) {
/*  954 */     return Math.sqrt(squaredMagnitude(a, b, c));
/*      */   }
/*      */   
/*      */   public static float magnitude(float a, float b, float c) {
/*  958 */     return a * a + b * b + c * c;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int roundDownToMultiple(double a, int b) {
/*  965 */     return floor(a / b) * b;
/*      */   }
/*      */   
/*      */   public static IntStream stream(int seed, int lowerBound, int upperBound) {
/*  969 */     return stream(seed, lowerBound, upperBound, 1);
/*      */   }
/*      */   
/*      */   public static IntStream stream(int seed, int lowerBound, int upperBound, int steps) {
/*  973 */     if (lowerBound > upperBound)
/*  974 */       throw new IllegalArgumentException(String.format(Locale.ROOT, "upperbound %d expected to be > lowerBound %d", new Object[] { Integer.valueOf(upperBound), Integer.valueOf(lowerBound) })); 
/*  975 */     if (steps < 1) {
/*  976 */       throw new IllegalArgumentException(String.format(Locale.ROOT, "steps expected to be >= 1, was %d", new Object[] { Integer.valueOf(steps) }));
/*      */     }
/*  978 */     if (seed < lowerBound || seed > upperBound)
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  993 */       return IntStream.empty(); }  return IntStream.iterate(seed, i -> { int m = Math.abs(j - i); return (j - m >= k || j + m <= l);
/*      */         }i -> { boolean bl = (i <= j); int n = Math.abs(j - i); boolean bl2 = (j + n + k <= l); if (!bl || !bl2) {
/*      */             int o = j - n - (bl ? k : 0); if (o >= m)
/*      */               return o; 
/*      */           }  return j + n + k;
/*  998 */         }); } public static Quaternionf rotateAround(Vector3f axis, Quaternionf rotation, Quaternionf result) { float f = axis.dot(rotation.x, rotation.y, rotation.z);
/*  999 */     return result.set(axis.x * f, axis.y * f, axis.z * f, rotation.w).normalize(); }
/*      */ 
/*      */   
/*      */   public static int multiplyFraction(Fraction fraction, int multiplier) {
/* 1003 */     return fraction.getNumerator() * multiplier / fraction.getDenominator();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*      */     int i;
/* 1011 */     for (SQUARE_ROOT_OF_TWO = sqrt(2.0F), Y_AXIS = new Vector3f(0.0F, 1.0F, 0.0F), X_AXIS = new Vector3f(1.0F, 0.0F, 0.0F), Z_AXIS = new Vector3f(0.0F, 0.0F, 1.0F), SINE_TABLE = (float[])Util.make(new float[65536], sineTable -> { for (int i = 0; i < sineTable.length; i++) sineTable[i] = (float)Math.sin(i * Math.PI * 2.0D / 65536.0D);  }), RANDOM = Random.createThreadSafe(), MULTIPLY_DE_BRUIJN_BIT_POSITION = new int[] { 0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9 }, ROUNDER_256THS = Double.longBitsToDouble(4805340802404319232L), ARCSINE_TABLE = new double[257], COSINE_OF_ARCSINE_TABLE = new double[257], i = 0; i < 257; i++) {
/* 1012 */       double d = i / 256.0D;
/* 1013 */       double e = Math.asin(d);
/* 1014 */       COSINE_OF_ARCSINE_TABLE[i] = Math.cos(e);
/* 1015 */       ARCSINE_TABLE[i] = e;
/*      */     }  } public static float easeInOutSine(float value) {
/* 1017 */     return -(cos(3.1415927F * value) - 1.0F) / 2.0F;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\MathHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
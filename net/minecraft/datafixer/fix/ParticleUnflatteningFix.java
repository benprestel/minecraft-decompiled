/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ParticleUnflatteningFix extends DataFix {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public ParticleUnflatteningFix(Schema outputSchema) {
/*  28 */     super(outputSchema, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  33 */     Type<?> type = getInputSchema().getType(TypeReferences.PARTICLE);
/*  34 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.PARTICLE);
/*  35 */     return writeFixAndRead("ParticleUnflatteningFix", type, type2, this::fixParticle);
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixParticle(Dynamic<T> dynamic) {
/*  39 */     Optional<String> optional = dynamic.asString().result();
/*  40 */     if (optional.isEmpty()) {
/*  41 */       return dynamic;
/*     */     }
/*  43 */     String string = optional.get();
/*  44 */     String[] strings = string.split(" ", 2);
/*  45 */     String string2 = IdentifierNormalizingSchema.normalize(strings[0]);
/*  46 */     Dynamic<T> dynamic2 = dynamic.createMap(Map.of(dynamic.createString("type"), dynamic.createString(string2)));
/*     */     
/*  48 */     switch (string2) { case "minecraft:item": return 
/*  49 */           (strings.length > 1) ? fixItemParticle(dynamic2, strings[1]) : dynamic2;
/*  50 */       case "minecraft:block": case "minecraft:block_marker": case "minecraft:falling_dust": case "minecraft:dust_pillar": return (strings.length > 1) ? fixBlockParticle(dynamic2, strings[1]) : dynamic2;
/*     */       
/*     */       case "minecraft:dust":
/*  53 */         return (strings.length > 1) ? fixDustParticle(dynamic2, strings[1]) : dynamic2;
/*  54 */       case "minecraft:dust_color_transition": return (strings.length > 1) ? fixDustColorTransitionParticle(dynamic2, strings[1]) : dynamic2;
/*  55 */       case "minecraft:sculk_charge": return (strings.length > 1) ? fixSculkChargeParticle(dynamic2, strings[1]) : dynamic2;
/*  56 */       case "minecraft:vibration": return (strings.length > 1) ? fixVibrationParticle(dynamic2, strings[1]) : dynamic2;
/*  57 */       case "minecraft:shriek": return (strings.length > 1) ? fixShriekParticle(dynamic2, strings[1]) : dynamic2; }
/*  58 */      return dynamic2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <T> Dynamic<T> fixItemParticle(Dynamic<T> dynamic, String params) {
/*  64 */     int i = params.indexOf("{");
/*  65 */     Dynamic<T> dynamic2 = dynamic.createMap(Map.of(dynamic.createString("Count"), dynamic.createInt(1)));
/*  66 */     if (i == -1) {
/*  67 */       dynamic2 = dynamic2.set("id", dynamic.createString(params));
/*     */     } else {
/*  69 */       dynamic2 = dynamic2.set("id", dynamic.createString(params.substring(0, i)));
/*  70 */       Dynamic<T> dynamic3 = tryParse(dynamic.getOps(), params.substring(i));
/*  71 */       if (dynamic3 != null) {
/*  72 */         dynamic2 = dynamic2.set("tag", dynamic3);
/*     */       }
/*     */     } 
/*     */     
/*  76 */     return dynamic.set("item", dynamic2);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static <T> Dynamic<T> tryParse(DynamicOps<T> dynamicOps, String string) {
/*     */     try {
/*  82 */       return new Dynamic(dynamicOps, StringNbtReader.fromOps(dynamicOps).read(string));
/*  83 */     } catch (Exception exception) {
/*  84 */       LOGGER.warn("Failed to parse tag: {}", string, exception);
/*  85 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixBlockParticle(Dynamic<T> dynamic, String params) {
/*  90 */     int i = params.indexOf("[");
/*  91 */     Dynamic<T> dynamic2 = dynamic.emptyMap();
/*  92 */     if (i == -1) {
/*  93 */       dynamic2 = dynamic2.set("Name", dynamic.createString(IdentifierNormalizingSchema.normalize(params)));
/*     */     } else {
/*  95 */       dynamic2 = dynamic2.set("Name", dynamic.createString(IdentifierNormalizingSchema.normalize(params.substring(0, i))));
/*  96 */       Map<Dynamic<T>, Dynamic<T>> map = parseBlockProperties(dynamic, params.substring(i));
/*  97 */       if (!map.isEmpty()) {
/*  98 */         dynamic2 = dynamic2.set("Properties", dynamic.createMap(map));
/*     */       }
/*     */     } 
/*     */     
/* 102 */     return dynamic.set("block_state", dynamic2);
/*     */   }
/*     */   
/*     */   private static <T> Map<Dynamic<T>, Dynamic<T>> parseBlockProperties(Dynamic<T> dynamic, String propertiesStr) {
/*     */     try {
/* 107 */       Map<Dynamic<T>, Dynamic<T>> map = new HashMap<>();
/* 108 */       StringReader stringReader = new StringReader(propertiesStr);
/* 109 */       stringReader.expect('[');
/* 110 */       stringReader.skipWhitespace();
/*     */       
/* 112 */       while (stringReader.canRead() && stringReader.peek() != ']') {
/* 113 */         stringReader.skipWhitespace();
/* 114 */         String string = stringReader.readString();
/* 115 */         stringReader.skipWhitespace();
/* 116 */         stringReader.expect('=');
/* 117 */         stringReader.skipWhitespace();
/* 118 */         String string2 = stringReader.readString();
/* 119 */         stringReader.skipWhitespace();
/* 120 */         map.put(dynamic.createString(string), dynamic.createString(string2));
/* 121 */         if (stringReader.canRead()) {
/* 122 */           if (stringReader.peek() == ',') {
/*     */ 
/*     */ 
/*     */             
/* 126 */             stringReader.skip(); continue;
/*     */           }  break;
/*     */         } 
/*     */       } 
/* 130 */       stringReader.expect(']');
/* 131 */       return map;
/* 132 */     } catch (Exception exception) {
/* 133 */       LOGGER.warn("Failed to parse block properties: {}", propertiesStr, exception);
/* 134 */       return Map.of();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> parseColor(Dynamic<T> dynamic, StringReader paramsReader) throws CommandSyntaxException {
/* 139 */     float f = paramsReader.readFloat();
/* 140 */     paramsReader.expect(' ');
/* 141 */     float g = paramsReader.readFloat();
/* 142 */     paramsReader.expect(' ');
/* 143 */     float h = paramsReader.readFloat();
/* 144 */     Objects.requireNonNull(dynamic); return dynamic.createList(Stream.<Float>of(new Float[] { Float.valueOf(f), Float.valueOf(g), Float.valueOf(h) }).map(dynamic::createFloat));
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixDustParticle(Dynamic<T> dynamic, String params) {
/*     */     try {
/* 149 */       StringReader stringReader = new StringReader(params);
/* 150 */       Dynamic<T> dynamic2 = parseColor(dynamic, stringReader);
/* 151 */       stringReader.expect(' ');
/* 152 */       float f = stringReader.readFloat();
/* 153 */       return dynamic.set("color", dynamic2).set("scale", dynamic.createFloat(f));
/* 154 */     } catch (Exception exception) {
/* 155 */       LOGGER.warn("Failed to parse particle options: {}", params, exception);
/* 156 */       return dynamic;
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixDustColorTransitionParticle(Dynamic<T> dynamic, String params) {
/*     */     try {
/* 162 */       StringReader stringReader = new StringReader(params);
/* 163 */       Dynamic<T> dynamic2 = parseColor(dynamic, stringReader);
/* 164 */       stringReader.expect(' ');
/* 165 */       float f = stringReader.readFloat();
/* 166 */       stringReader.expect(' ');
/* 167 */       Dynamic<T> dynamic3 = parseColor(dynamic, stringReader);
/* 168 */       return dynamic.set("from_color", dynamic2).set("to_color", dynamic3).set("scale", dynamic.createFloat(f));
/* 169 */     } catch (Exception exception) {
/* 170 */       LOGGER.warn("Failed to parse particle options: {}", params, exception);
/* 171 */       return dynamic;
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixSculkChargeParticle(Dynamic<T> dynamic, String params) {
/*     */     try {
/* 177 */       StringReader stringReader = new StringReader(params);
/* 178 */       float f = stringReader.readFloat();
/* 179 */       return dynamic.set("roll", dynamic.createFloat(f));
/* 180 */     } catch (Exception exception) {
/* 181 */       LOGGER.warn("Failed to parse particle options: {}", params, exception);
/* 182 */       return dynamic;
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixVibrationParticle(Dynamic<T> dynamic, String params) {
/*     */     try {
/* 188 */       StringReader stringReader = new StringReader(params);
/* 189 */       float f = (float)stringReader.readDouble();
/* 190 */       stringReader.expect(' ');
/* 191 */       float g = (float)stringReader.readDouble();
/* 192 */       stringReader.expect(' ');
/* 193 */       float h = (float)stringReader.readDouble();
/* 194 */       stringReader.expect(' ');
/* 195 */       int i = stringReader.readInt();
/* 196 */       Dynamic<T> dynamic2 = dynamic.createIntList(IntStream.of(new int[] { MathHelper.floor(f), MathHelper.floor(g), MathHelper.floor(h) }));
/* 197 */       Dynamic<T> dynamic3 = dynamic.createMap(Map.of(dynamic.createString("type"), dynamic.createString("minecraft:block"), dynamic.createString("pos"), dynamic2));
/* 198 */       return dynamic.set("destination", dynamic3).set("arrival_in_ticks", dynamic.createInt(i));
/* 199 */     } catch (Exception exception) {
/* 200 */       LOGGER.warn("Failed to parse particle options: {}", params, exception);
/* 201 */       return dynamic;
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> fixShriekParticle(Dynamic<T> dynamic, String params) {
/*     */     try {
/* 207 */       StringReader stringReader = new StringReader(params);
/* 208 */       int i = stringReader.readInt();
/* 209 */       return dynamic.set("delay", dynamic.createInt(i));
/* 210 */     } catch (Exception exception) {
/* 211 */       LOGGER.warn("Failed to parse particle options: {}", params, exception);
/* 212 */       return dynamic;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ParticleUnflatteningFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
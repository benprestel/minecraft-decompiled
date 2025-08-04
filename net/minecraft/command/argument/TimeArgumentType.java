/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class TimeArgumentType
/*     */   implements ArgumentType<Integer>
/*     */ {
/*  27 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0d", "0s", "0t", "0" }); private static final SimpleCommandExceptionType INVALID_UNIT_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.time.invalid_unit")); private static final Dynamic2CommandExceptionType TICK_COUNT_TOO_LOW_EXCEPTION; private static final Object2IntMap<String> UNITS = (Object2IntMap<String>)new Object2IntOpenHashMap(); final int minimum; static { TICK_COUNT_TOO_LOW_EXCEPTION = new Dynamic2CommandExceptionType((value, minimum) -> Text.stringifiedTranslatable("argument.time.tick_count_too_low", new Object[] { minimum, value })); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private TimeArgumentType(int minimum) {
/*  33 */     this.minimum = minimum;
/*     */   }
/*     */   
/*     */   public static TimeArgumentType time() {
/*  37 */     return new TimeArgumentType(0);
/*     */   }
/*     */   
/*     */   public static TimeArgumentType time(int minimum) {
/*  41 */     return new TimeArgumentType(minimum);
/*     */   }
/*     */   
/*     */   public Integer parse(StringReader stringReader) throws CommandSyntaxException {
/*  45 */     float f = stringReader.readFloat();
/*  46 */     String string = stringReader.readUnquotedString();
/*  47 */     int i = UNITS.getOrDefault(string, 0);
/*  48 */     if (i == 0) {
/*  49 */       throw INVALID_UNIT_EXCEPTION.createWithContext(stringReader);
/*     */     }
/*  51 */     int j = Math.round(f * i);
/*  52 */     if (j < this.minimum) {
/*  53 */       throw TICK_COUNT_TOO_LOW_EXCEPTION.createWithContext(stringReader, Integer.valueOf(j), Integer.valueOf(this.minimum));
/*     */     }
/*  55 */     return Integer.valueOf(j);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  62 */     StringReader stringReader = new StringReader(builder.getRemaining());
/*     */     
/*     */     try {
/*  65 */       stringReader.readFloat();
/*  66 */     } catch (CommandSyntaxException commandSyntaxException) {
/*  67 */       return builder.buildFuture();
/*     */     } 
/*     */     
/*  70 */     return CommandSource.suggestMatching((Iterable)UNITS.keySet(), builder.createOffset(builder.getStart() + stringReader.getCursor()));
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/*  75 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   static {
/*  79 */     UNITS.put("d", 24000);
/*  80 */     UNITS.put("s", 20);
/*  81 */     UNITS.put("t", 1);
/*  82 */     UNITS.put("", 1);
/*     */   }
/*     */   
/*     */   public static class Serializer implements ArgumentSerializer<TimeArgumentType, Serializer.Properties> {
/*     */     public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/*  87 */       packetByteBuf.writeInt(properties.minimum);
/*     */     }
/*     */     
/*     */     public Properties fromPacket(PacketByteBuf packetByteBuf) {
/*  91 */       int i = packetByteBuf.readInt();
/*  92 */       return new Properties(this, i);
/*     */     }
/*     */     
/*     */     public void writeJson(Properties properties, JsonObject jsonObject) {
/*  96 */       jsonObject.addProperty("min", Integer.valueOf(properties.minimum));
/*     */     }
/*     */ 
/*     */     
/*     */     public final class Properties
/*     */       implements ArgumentSerializer.ArgumentTypeProperties<TimeArgumentType>
/*     */     {
/*     */       final int minimum;
/*     */ 
/*     */       
/*     */       Properties(TimeArgumentType.Serializer serializer, int minimum) {
/* 107 */         this.minimum = minimum;
/*     */       }
/*     */       
/*     */       public TimeArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 111 */         return TimeArgumentType.time(this.minimum);
/*     */       }
/*     */       
/*     */       public ArgumentSerializer<TimeArgumentType, ?> getSerializer()
/*     */       {
/* 116 */         return this.field_41859; } } public Properties getArgumentTypeProperties(TimeArgumentType timeArgumentType) { return new Properties(this, timeArgumentType.minimum); } } public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<TimeArgumentType> { public ArgumentSerializer<TimeArgumentType, ?> getSerializer() { return this.field_41859; }
/*     */ 
/*     */     
/*     */     final int minimum;
/*     */     
/*     */     Properties(TimeArgumentType.Serializer serializer, int minimum) {
/*     */       this.minimum = minimum;
/*     */     }
/*     */     
/*     */     public TimeArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/*     */       return TimeArgumentType.time(this.minimum);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\TimeArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.command.argument;
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.nbt.StringNbtReader;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleType;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ParticleEffectArgumentType implements ArgumentType<ParticleEffect> {
/*    */   public static final DynamicCommandExceptionType UNKNOWN_PARTICLE_EXCEPTION;
/*    */   public static final DynamicCommandExceptionType INVALID_OPTIONS_EXCEPTION;
/* 31 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "particle{foo:bar}" }); private final RegistryWrapper.WrapperLookup registries; static { UNKNOWN_PARTICLE_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("particle.notFound", new Object[] { id }));
/*    */ 
/*    */     
/* 34 */     INVALID_OPTIONS_EXCEPTION = new DynamicCommandExceptionType(error -> Text.stringifiedTranslatable("particle.invalidOptions", new Object[] { error })); } private static final StringNbtReader<?> SNBT_READER = StringNbtReader.fromOps((DynamicOps)NbtOps.INSTANCE);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ParticleEffectArgumentType(CommandRegistryAccess registryAccess) {
/* 40 */     this.registries = (RegistryWrapper.WrapperLookup)registryAccess;
/*    */   }
/*    */   
/*    */   public static ParticleEffectArgumentType particleEffect(CommandRegistryAccess registryAccess) {
/* 44 */     return new ParticleEffectArgumentType(registryAccess);
/*    */   }
/*    */   
/*    */   public static ParticleEffect getParticle(CommandContext<ServerCommandSource> context, String name) {
/* 48 */     return (ParticleEffect)context.getArgument(name, ParticleEffect.class);
/*    */   }
/*    */   
/*    */   public ParticleEffect parse(StringReader stringReader) throws CommandSyntaxException {
/* 52 */     return readParameters(stringReader, this.registries);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 57 */     return EXAMPLES;
/*    */   }
/*    */   
/*    */   public static ParticleEffect readParameters(StringReader reader, RegistryWrapper.WrapperLookup registries) throws CommandSyntaxException {
/* 61 */     ParticleType<?> particleType = getType(reader, (RegistryWrapper<ParticleType<?>>)registries.getOrThrow(RegistryKeys.PARTICLE_TYPE));
/* 62 */     return (ParticleEffect)readParameters(SNBT_READER, reader, particleType, registries);
/*    */   }
/*    */   
/*    */   private static ParticleType<?> getType(StringReader reader, RegistryWrapper<ParticleType<?>> registryWrapper) throws CommandSyntaxException {
/* 66 */     Identifier identifier = Identifier.fromCommandInput(reader);
/* 67 */     RegistryKey<ParticleType<?>> registryKey = RegistryKey.of(RegistryKeys.PARTICLE_TYPE, identifier);
/*    */     
/* 69 */     return (ParticleType)((RegistryEntry.Reference)registryWrapper.getOptional(registryKey).orElseThrow(() -> UNKNOWN_PARTICLE_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, identifier))).value();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T extends ParticleEffect, O> T readParameters(StringNbtReader<O> snbtReader, StringReader reader, ParticleType<T> particleType, RegistryWrapper.WrapperLookup registries) throws CommandSyntaxException {
/*    */     O object;
/* 76 */     RegistryOps<O> registryOps = registries.getOps(snbtReader.getOps());
/*    */     
/* 78 */     if (reader.canRead() && reader.peek() == '{') {
/* 79 */       object = (O)snbtReader.readAsArgument(reader);
/*    */     } else {
/* 81 */       object = (O)registryOps.emptyMap();
/*    */     } 
/*    */     
/* 84 */     Objects.requireNonNull(INVALID_OPTIONS_EXCEPTION); return (T)particleType.getCodec().codec().parse((DynamicOps)registryOps, object).getOrThrow(INVALID_OPTIONS_EXCEPTION::create);
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 89 */     RegistryWrapper.Impl<ParticleType<?>> impl = this.registries.getOrThrow(RegistryKeys.PARTICLE_TYPE);
/* 90 */     return CommandSource.suggestIdentifiers(impl.streamKeys().map(RegistryKey::getValue), builder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ParticleEffectArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
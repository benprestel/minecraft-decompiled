/*     */ package net.minecraft.data;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.Collection;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BiFunction;
/*     */ import joptsimple.AbstractOptionSpec;
/*     */ import joptsimple.ArgumentAcceptingOptionSpec;
/*     */ import joptsimple.OptionParser;
/*     */ import joptsimple.OptionSet;
/*     */ import joptsimple.OptionSpec;
/*     */ import joptsimple.OptionSpecBuilder;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.data.advancement.vanilla.VanillaAdvancementProviders;
/*     */ import net.minecraft.data.dev.NbtProvider;
/*     */ import net.minecraft.data.loottable.rebalance.TradeRebalanceLootTableProviders;
/*     */ import net.minecraft.data.loottable.vanilla.VanillaLootTableProviders;
/*     */ import net.minecraft.data.tag.TagProvider;
/*     */ import net.minecraft.data.validate.StructureValidatorProvider;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.obfuscate.DontObfuscate;
/*     */ import net.minecraft.registry.BuiltinRegistries;
/*     */ import net.minecraft.registry.RegistryBuilder;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.TradeRebalanceBuiltinRegistries;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.UsesSystemOut;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.structure.Structure;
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
/*     */ 
/*     */ public class Main
/*     */ {
/*     */   @UsesSystemOut(reason = "System.out needed before bootstrap")
/*     */   @DontObfuscate
/*     */   public static void main(String[] args) throws IOException {
/*  66 */     SharedConstants.createGameVersion();
/*  67 */     OptionParser optionParser = new OptionParser();
/*  68 */     AbstractOptionSpec abstractOptionSpec = optionParser.accepts("help", "Show the help menu").forHelp();
/*  69 */     OptionSpecBuilder optionSpecBuilder1 = optionParser.accepts("server", "Include server generators");
/*  70 */     OptionSpecBuilder optionSpecBuilder2 = optionParser.accepts("dev", "Include development tools");
/*  71 */     OptionSpecBuilder optionSpecBuilder3 = optionParser.accepts("reports", "Include data reports");
/*  72 */     optionParser.accepts("validate", "Validate inputs");
/*  73 */     OptionSpecBuilder optionSpecBuilder4 = optionParser.accepts("all", "Include all generators");
/*  74 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec1 = optionParser.accepts("output", "Output folder").withRequiredArg().defaultsTo("generated", (Object[])new String[0]);
/*  75 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec2 = optionParser.accepts("input", "Input folder").withRequiredArg();
/*  76 */     OptionSet optionSet = optionParser.parse(args);
/*  77 */     if (optionSet.has((OptionSpec)abstractOptionSpec) || !optionSet.hasOptions()) {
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
/*  88 */       optionParser.printHelpOn(System.out); return;
/*     */     }  Path path = Paths.get((String)argumentAcceptingOptionSpec1.value(optionSet), new String[0]); boolean bl = optionSet.has((OptionSpec)optionSpecBuilder4); boolean bl2 = (bl || optionSet.has((OptionSpec)optionSpecBuilder1));
/*     */     boolean bl3 = (bl || optionSet.has((OptionSpec)optionSpecBuilder2));
/*     */     boolean bl4 = (bl || optionSet.has((OptionSpec)optionSpecBuilder3));
/*     */     Collection<Path> collection = optionSet.valuesOf((OptionSpec)argumentAcceptingOptionSpec2).stream().map(input -> Paths.get(input, new String[0])).toList();
/*     */     DataGenerator dataGenerator = new DataGenerator(path, SharedConstants.getGameVersion(), true);
/*     */     create(dataGenerator, collection, bl2, bl3, bl4);
/*  95 */     dataGenerator.run(); } private static <T extends DataProvider> DataProvider.Factory<T> toFactory(BiFunction<DataOutput, CompletableFuture<RegistryWrapper.WrapperLookup>, T> baseFactory, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { return output -> (DataProvider)biFunction.apply(output, completableFuture); }
/*     */ 
/*     */   
/*     */   public static void create(DataGenerator dataGenerator, Collection<Path> inputs, boolean includeClient, boolean includeServer, boolean includeDev) {
/*  99 */     DataGenerator.Pack pack = dataGenerator.createVanillaPack(includeClient);
/* 100 */     pack.addProvider(output -> (new SnbtProvider(output, collection)).addWriter((SnbtProvider.Tweaker)new StructureValidatorProvider()));
/*     */     
/* 102 */     CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture = CompletableFuture.supplyAsync(BuiltinRegistries::createWrapperLookup, (Executor)Util.getMainWorkerExecutor());
/*     */     
/* 104 */     DataGenerator.Pack pack1 = dataGenerator.createVanillaPack(includeClient);
/* 105 */     pack1.addProvider(toFactory(DynamicRegistriesProvider::new, completableFuture));
/* 106 */     pack1.addProvider(toFactory(VanillaAdvancementProviders::createVanillaProvider, completableFuture));
/* 107 */     pack1.addProvider(toFactory(VanillaLootTableProviders::createVanillaProvider, completableFuture));
/* 108 */     pack1.addProvider(toFactory(net.minecraft.data.recipe.VanillaRecipeGenerator.Provider::new, completableFuture));
/* 109 */     TagProvider<Block> tagProvider = pack1.<TagProvider<Block>>addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaBlockTagProvider::new, completableFuture));
/* 110 */     TagProvider<Item> tagProvider2 = pack1.<TagProvider<Item>>addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaItemTagProvider::new, completableFuture));
/* 111 */     TagProvider<Biome> tagProvider3 = pack1.<TagProvider<Biome>>addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaBiomeTagProvider::new, completableFuture));
/* 112 */     TagProvider<BannerPattern> tagProvider4 = pack1.<TagProvider<BannerPattern>>addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaBannerPatternTagProvider::new, completableFuture));
/* 113 */     TagProvider<Structure> tagProvider5 = pack1.<TagProvider<Structure>>addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaStructureTagProvider::new, completableFuture));
/* 114 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaDamageTypeTagProvider::new, completableFuture));
/* 115 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaDialogTagProvider::new, completableFuture));
/* 116 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaEntityTypeTagProvider::new, completableFuture));
/* 117 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaFlatLevelGeneratorPresetTagProvider::new, completableFuture));
/* 118 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaFluidTagProvider::new, completableFuture));
/* 119 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaGameEventTagProvider::new, completableFuture));
/* 120 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaInstrumentTagProvider::new, completableFuture));
/* 121 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaPaintingVariantTagProvider::new, completableFuture));
/* 122 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaPointOfInterestTypeTagProvider::new, completableFuture));
/* 123 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaWorldPresetTagProvider::new, completableFuture));
/* 124 */     pack1.addProvider(toFactory(net.minecraft.data.tag.vanilla.VanillaEnchantmentTagProvider::new, completableFuture));
/* 125 */     pack1 = dataGenerator.createVanillaPack(includeServer);
/* 126 */     pack1.addProvider(output -> new NbtProvider(output, collection));
/* 127 */     pack1 = dataGenerator.createVanillaPack(includeDev);
/* 128 */     pack1.addProvider(toFactory(net.minecraft.data.report.BiomeParametersProvider::new, completableFuture));
/* 129 */     pack1.addProvider(toFactory(net.minecraft.data.report.ItemListProvider::new, completableFuture));
/* 130 */     pack1.addProvider(toFactory(net.minecraft.data.report.BlockListProvider::new, completableFuture));
/* 131 */     pack1.addProvider(toFactory(net.minecraft.data.report.CommandSyntaxProvider::new, completableFuture));
/* 132 */     pack1.addProvider(net.minecraft.data.report.RegistryDumpProvider::new);
/* 133 */     pack1.addProvider(net.minecraft.data.report.PacketReportProvider::new);
/* 134 */     pack1.addProvider(net.minecraft.data.report.DataPackStructureProvider::new);
/* 135 */     CompletableFuture<RegistryBuilder.FullPatchesRegistriesPair> completableFuture2 = TradeRebalanceBuiltinRegistries.validate(completableFuture);
/* 136 */     CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture3 = completableFuture2.thenApply(RegistryBuilder.FullPatchesRegistriesPair::patches);
/* 137 */     DataGenerator.Pack pack3 = dataGenerator.createVanillaSubPack(includeClient, "trade_rebalance");
/* 138 */     pack3.addProvider(toFactory(DynamicRegistriesProvider::new, completableFuture3));
/*     */     
/* 140 */     pack3.addProvider(output -> MetadataProvider.create(output, (Text)Text.translatable("dataPack.trade_rebalance.description"), FeatureSet.of(FeatureFlags.TRADE_REBALANCE)));
/*     */     
/* 142 */     pack3.addProvider(toFactory(TradeRebalanceLootTableProviders::createTradeRebalanceProvider, completableFuture));
/* 143 */     pack3.addProvider(toFactory(net.minecraft.data.tag.rebalance.TradeRebalanceEnchantmentTagProvider::new, completableFuture));
/* 144 */     DataGenerator.Pack pack2 = dataGenerator.createVanillaSubPack(includeClient, "redstone_experiments");
/*     */     
/* 146 */     pack2.addProvider(output -> MetadataProvider.create(output, (Text)Text.translatable("dataPack.redstone_experiments.description"), FeatureSet.of(FeatureFlags.REDSTONE_EXPERIMENTS)));
/*     */     
/* 148 */     pack2 = dataGenerator.createVanillaSubPack(includeClient, "minecart_improvements");
/*     */     
/* 150 */     pack2.addProvider(output -> MetadataProvider.create(output, (Text)Text.translatable("dataPack.minecart_improvements.description"), FeatureSet.of(FeatureFlags.MINECART_IMPROVEMENTS)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\Main.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
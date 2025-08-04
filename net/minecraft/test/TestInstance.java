/*     */ package net.minecraft.test;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public abstract class TestInstance {
/*     */   public static final Codec<TestInstance> CODEC;
/*     */   
/*     */   static {
/*  17 */     CODEC = Registries.TEST_INSTANCE_TYPE.getCodec().dispatch(TestInstance::getCodec, codec -> codec);
/*     */   }
/*     */   private final TestData<RegistryEntry<TestEnvironmentDefinition>> data;
/*     */   public static MapCodec<? extends TestInstance> registerAndGetDefault(Registry<MapCodec<? extends TestInstance>> registry) {
/*  21 */     register(registry, "block_based", (MapCodec)BlockBasedTestInstance.CODEC);
/*  22 */     return register(registry, "function", (MapCodec)FunctionTestInstance.CODEC);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static MapCodec<? extends TestInstance> register(Registry<MapCodec<? extends TestInstance>> registry, String id, MapCodec<? extends TestInstance> codec) {
/*  28 */     return (MapCodec<? extends TestInstance>)Registry.register(registry, RegistryKey.of(RegistryKeys.TEST_INSTANCE_TYPE, Identifier.ofVanilla(id)), codec);
/*     */   }
/*     */   
/*     */   protected TestInstance(TestData<RegistryEntry<TestEnvironmentDefinition>> data) {
/*  32 */     this.data = data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegistryEntry<TestEnvironmentDefinition> getEnvironment() {
/*  40 */     return this.data.environment();
/*     */   }
/*     */   
/*     */   public Identifier getStructure() {
/*  44 */     return this.data.structure();
/*     */   }
/*     */   
/*     */   public int getMaxTicks() {
/*  48 */     return this.data.maxTicks();
/*     */   }
/*     */   
/*     */   public int getSetupTicks() {
/*  52 */     return this.data.setupTicks();
/*     */   }
/*     */   
/*     */   public boolean isRequired() {
/*  56 */     return this.data.required();
/*     */   }
/*     */   
/*     */   public boolean isManualOnly() {
/*  60 */     return this.data.manualOnly();
/*     */   }
/*     */   
/*     */   public int getMaxAttempts() {
/*  64 */     return this.data.maxAttempts();
/*     */   }
/*     */   
/*     */   public int getRequiredSuccesses() {
/*  68 */     return this.data.requiredSuccesses();
/*     */   }
/*     */   
/*     */   public boolean requiresSkyAccess() {
/*  72 */     return this.data.skyAccess();
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/*  76 */     return this.data.rotation();
/*     */   }
/*     */   
/*     */   protected TestData<RegistryEntry<TestEnvironmentDefinition>> getData() {
/*  80 */     return this.data;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Text getDescription() {
/*  86 */     return (Text)getFormattedTypeDescription().append(getStructureAndBatchDescription());
/*     */   }
/*     */   
/*     */   protected MutableText getFormattedTypeDescription() {
/*  90 */     return getFormattedDescription("test_instance.description.type", getTypeDescription());
/*     */   }
/*     */   
/*     */   protected Text getStructureAndBatchDescription() {
/*  94 */     return (Text)getFormattedDescription("test_instance.description.structure", this.data.structure().toString())
/*  95 */       .append((Text)getFormattedDescription("test_instance.description.batch", ((RegistryEntry)this.data.environment()).getIdAsString()));
/*     */   }
/*     */   
/*     */   protected MutableText getFormattedDescription(String key, String description) {
/*  99 */     return getFormattedDescription(key, Text.literal(description));
/*     */   }
/*     */   
/*     */   protected MutableText getFormattedDescription(String key, MutableText description) {
/* 103 */     return Text.translatable(key, new Object[] { description.formatted(Formatting.BLUE) }).append((Text)Text.literal("\n"));
/*     */   }
/*     */   
/*     */   public abstract void start(TestContext paramTestContext);
/*     */   
/*     */   public abstract MapCodec<? extends TestInstance> getCodec();
/*     */   
/*     */   protected abstract MutableText getTypeDescription();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestInstance.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
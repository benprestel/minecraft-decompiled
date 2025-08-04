/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function10;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class TestData<EnvironmentType>
/*    */   extends Record
/*    */ {
/*    */   private final EnvironmentType environment;
/*    */   private final Identifier structure;
/*    */   private final int maxTicks;
/*    */   private final int setupTicks;
/*    */   private final boolean required;
/*    */   
/*    */   static {
/* 25 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TestEnvironmentDefinition.ENTRY_CODEC.fieldOf("environment").forGetter(TestData::environment), (App)Identifier.CODEC.fieldOf("structure").forGetter(TestData::structure), (App)Codecs.POSITIVE_INT.fieldOf("max_ticks").forGetter(TestData::maxTicks), (App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("setup_ticks", Integer.valueOf(0)).forGetter(TestData::setupTicks), (App)Codec.BOOL.optionalFieldOf("required", Boolean.valueOf(true)).forGetter(TestData::required), (App)BlockRotation.CODEC.optionalFieldOf("rotation", BlockRotation.NONE).forGetter(TestData::rotation), (App)Codec.BOOL.optionalFieldOf("manual_only", Boolean.valueOf(false)).forGetter(TestData::manualOnly), (App)Codecs.POSITIVE_INT.optionalFieldOf("max_attempts", Integer.valueOf(1)).forGetter(TestData::maxAttempts), (App)Codecs.POSITIVE_INT.optionalFieldOf("required_successes", Integer.valueOf(1)).forGetter(TestData::requiredSuccesses), (App)Codec.BOOL.optionalFieldOf("sky_access", Boolean.valueOf(false)).forGetter(TestData::skyAccess)).apply((Applicative)instance, TestData::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final BlockRotation rotation;
/*    */   
/*    */   private final boolean manualOnly;
/*    */   
/*    */   private final int maxAttempts;
/*    */   
/*    */   private final int requiredSuccesses;
/*    */   
/*    */   private final boolean skyAccess;
/*    */   public static final MapCodec<TestData<RegistryEntry<TestEnvironmentDefinition>>> CODEC;
/*    */   
/*    */   public TestData(EnvironmentType environment, Identifier structure, int maxTicks, int setupTicks, boolean required, BlockRotation rotation) {
/* 41 */     this(environment, structure, maxTicks, setupTicks, required, rotation, false, 1, 1, false);
/*    */   }
/*    */   
/*    */   public TestData(EnvironmentType environment, Identifier structure, int maxTicks, int setupTicks, boolean required) {
/* 45 */     this(environment, structure, maxTicks, setupTicks, required, BlockRotation.NONE);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> TestData<T> applyToEnvironment(Function<EnvironmentType, T> environmentFunction) {
/* 50 */     return new TestData((EnvironmentType)environmentFunction.apply(this.environment), this.structure, this.maxTicks, this.setupTicks, this.required, this.rotation, this.manualOnly, this.maxAttempts, this.requiredSuccesses, this.skyAccess);
/*    */   }
/*    */   
/*    */   public TestData(EnvironmentType object, Identifier identifier, int i, int j, boolean bl, BlockRotation blockRotation, boolean bl2, int k, int l, boolean bl3) {
/*    */     this.environment = object;
/*    */     this.structure = identifier;
/*    */     this.maxTicks = i;
/*    */     this.setupTicks = j;
/*    */     this.required = bl;
/*    */     this.rotation = blockRotation;
/*    */     this.manualOnly = bl2;
/*    */     this.maxAttempts = k;
/*    */     this.requiredSuccesses = l;
/*    */     this.skyAccess = bl3;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestData;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestData<TEnvironmentType;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestData;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/test/TestData<TEnvironmentType;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/test/TestData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/test/TestData<TEnvironmentType;>;
/*    */   }
/*    */   
/*    */   public EnvironmentType environment() {
/*    */     return this.environment;
/*    */   }
/*    */   
/*    */   public Identifier structure() {
/*    */     return this.structure;
/*    */   }
/*    */   
/*    */   public int maxTicks() {
/*    */     return this.maxTicks;
/*    */   }
/*    */   
/*    */   public int setupTicks() {
/*    */     return this.setupTicks;
/*    */   }
/*    */   
/*    */   public boolean required() {
/*    */     return this.required;
/*    */   }
/*    */   
/*    */   public BlockRotation rotation() {
/*    */     return this.rotation;
/*    */   }
/*    */   
/*    */   public boolean manualOnly() {
/*    */     return this.manualOnly;
/*    */   }
/*    */   
/*    */   public int maxAttempts() {
/*    */     return this.maxAttempts;
/*    */   }
/*    */   
/*    */   public int requiredSuccesses() {
/*    */     return this.requiredSuccesses;
/*    */   }
/*    */   
/*    */   public boolean skyAccess() {
/*    */     return this.skyAccess;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
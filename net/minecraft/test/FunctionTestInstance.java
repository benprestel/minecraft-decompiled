/*    */ package net.minecraft.test;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class FunctionTestInstance extends TestInstance {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.TEST_FUNCTION).fieldOf("function").forGetter(FunctionTestInstance::getFunction), (App)TestData.CODEC.forGetter(TestInstance::getData)).apply((Applicative)instance, FunctionTestInstance::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<FunctionTestInstance> CODEC;
/*    */   
/*    */   private final RegistryKey<Consumer<TestContext>> function;
/*    */   
/*    */   public FunctionTestInstance(RegistryKey<Consumer<TestContext>> function, TestData<RegistryEntry<TestEnvironmentDefinition>> data) {
/* 23 */     super(data);
/* 24 */     this.function = function;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start(TestContext context) {
/* 29 */     ((Consumer<TestContext>)context.getWorld().getRegistryManager().getOptionalEntry(this.function)
/*    */ 
/*    */       
/* 32 */       .map(RegistryEntry.Reference::value)
/* 33 */       .orElseThrow(() -> new IllegalStateException("Trying to access missing test function: " + String.valueOf(this.function.getValue()))))
/* 34 */       .accept(context);
/*    */   }
/*    */   
/*    */   private RegistryKey<Consumer<TestContext>> getFunction() {
/* 38 */     return this.function;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<FunctionTestInstance> getCodec() {
/* 43 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   protected MutableText getTypeDescription() {
/* 48 */     return Text.translatable("test_instance.type.function");
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getDescription() {
/* 53 */     return (Text)getFormattedTypeDescription()
/* 54 */       .append((Text)getFormattedDescription("test_instance.description.function", this.function.getValue().toString()))
/* 55 */       .append(getStructureAndBatchDescription());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\FunctionTestInstance.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
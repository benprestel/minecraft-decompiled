/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RandomizedIntBlockStateProvider extends BlockStateProvider {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("source").forGetter(()), (App)Codec.STRING.fieldOf("property").forGetter(()), (App)IntProvider.VALUE_CODEC.fieldOf("values").forGetter(())).apply((Applicative)instance, RandomizedIntBlockStateProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<RandomizedIntBlockStateProvider> CODEC;
/*    */   
/*    */   private final BlockStateProvider source;
/*    */   
/*    */   private final String propertyName;
/*    */   @Nullable
/*    */   private IntProperty property;
/*    */   private final IntProvider values;
/*    */   
/*    */   public RandomizedIntBlockStateProvider(BlockStateProvider source, IntProperty property, IntProvider values) {
/* 35 */     this.source = source;
/* 36 */     this.property = property;
/* 37 */     this.propertyName = property.getName();
/* 38 */     this.values = values;
/* 39 */     Collection<Integer> collection = property.getValues();
/*    */     
/* 41 */     for (int i = values.getMin(); i <= values.getMax(); i++) {
/* 42 */       if (!collection.contains(Integer.valueOf(i))) {
/* 43 */         throw new IllegalArgumentException("Property value out of range: " + property.getName() + ": " + i);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public RandomizedIntBlockStateProvider(BlockStateProvider source, String propertyName, IntProvider values) {
/* 49 */     this.source = source;
/* 50 */     this.propertyName = propertyName;
/* 51 */     this.values = values;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 56 */     return BlockStateProviderType.RANDOMIZED_INT_STATE_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 61 */     BlockState blockState = this.source.get(random, pos);
/* 62 */     if (this.property == null || !blockState.contains((Property)this.property)) {
/* 63 */       IntProperty intProperty = getIntPropertyByName(blockState, this.propertyName);
/* 64 */       if (intProperty == null) {
/* 65 */         return blockState;
/*    */       }
/*    */       
/* 68 */       this.property = intProperty;
/*    */     } 
/*    */     
/* 71 */     return (BlockState)blockState.with((Property)this.property, Integer.valueOf(this.values.get(random)));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static IntProperty getIntPropertyByName(BlockState state, String propertyName) {
/* 76 */     Collection<Property<?>> collection = state.getProperties();
/*    */ 
/*    */ 
/*    */     
/* 80 */     Optional<IntProperty> optional = collection.stream().filter(property -> property.getName().equals(string)).filter(property -> property instanceof IntProperty).map(property -> (IntProperty)property).findAny();
/*    */     
/* 82 */     return optional.orElse(null);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\RandomizedIntBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
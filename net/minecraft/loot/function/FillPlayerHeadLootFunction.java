/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public class FillPlayerHeadLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)LootContext.EntityTarget.CODEC.fieldOf("entity").forGetter(())).apply((Applicative)instance, FillPlayerHeadLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<FillPlayerHeadLootFunction> CODEC;
/*    */   private final LootContext.EntityTarget entity;
/*    */   
/*    */   public FillPlayerHeadLootFunction(List<LootCondition> conditions, LootContext.EntityTarget entity) {
/* 25 */     super(conditions);
/* 26 */     this.entity = entity;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<FillPlayerHeadLootFunction> getType() {
/* 31 */     return LootFunctionTypes.FILL_PLAYER_HEAD;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 36 */     return Set.of(this.entity.getParameter());
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 41 */     if (stack.isOf(Items.PLAYER_HEAD)) { Object object = context.get(this.entity.getParameter()); if (object instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)object;
/* 42 */         stack.set(DataComponentTypes.PROFILE, new ProfileComponent(playerEntity.getGameProfile())); }
/*    */        }
/*    */     
/* 45 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootContext.EntityTarget target) {
/* 49 */     return builder(conditions -> new FillPlayerHeadLootFunction(conditions, entityTarget));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\FillPlayerHeadLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
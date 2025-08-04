/*     */ package net.minecraft.loot.function;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class SetNameLootFunction extends ConditionalLootFunction {
/*  30 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<SetNameLootFunction> CODEC; private final Optional<Text> name; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)TextCodecs.CODEC.optionalFieldOf("name").forGetter(()), (App)LootContext.EntityTarget.CODEC.optionalFieldOf("entity").forGetter(()), (App)Target.CODEC.optionalFieldOf("target", Target.CUSTOM_NAME).forGetter(()))).apply((Applicative)instance, SetNameLootFunction::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<LootContext.EntityTarget> entity;
/*     */ 
/*     */ 
/*     */   
/*     */   private final Target target;
/*     */ 
/*     */ 
/*     */   
/*     */   private SetNameLootFunction(List<LootCondition> conditions, Optional<Text> name, Optional<LootContext.EntityTarget> entity, Target target) {
/*  45 */     super(conditions);
/*  46 */     this.name = name;
/*  47 */     this.entity = entity;
/*  48 */     this.target = target;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<SetNameLootFunction> getType() {
/*  53 */     return LootFunctionTypes.SET_NAME;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  58 */     return this.entity.<Set<ContextParameter<?>>>map(entity -> Set.of(entity.getParameter())).orElse(Set.of());
/*     */   }
/*     */   
/*     */   public static UnaryOperator<Text> applySourceEntity(LootContext context, @Nullable LootContext.EntityTarget sourceEntity) {
/*  62 */     if (sourceEntity != null) {
/*  63 */       Entity entity = (Entity)context.get(sourceEntity.getParameter());
/*  64 */       if (entity != null) {
/*  65 */         ServerCommandSource serverCommandSource = entity.getCommandSource(context.getWorld()).withLevel(2);
/*  66 */         return textComponent -> {
/*     */             try {
/*     */               return (Text)Texts.parse(serverCommandSource, textComponent, entity, 0);
/*  69 */             } catch (CommandSyntaxException commandSyntaxException) {
/*     */               LOGGER.warn("Failed to resolve text component", (Throwable)commandSyntaxException);
/*     */               
/*     */               return textComponent;
/*     */             } 
/*     */           };
/*     */       } 
/*     */     } 
/*  77 */     return textComponent -> textComponent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  84 */     this.name.ifPresent(name -> itemStack.set(this.target.getComponentType(), applySourceEntity(lootContext, this.entity.orElse(null)).apply(name)));
/*     */     
/*  86 */     return stack;
/*     */   }
/*     */   
/*     */   public static ConditionalLootFunction.Builder<?> builder(Text name, Target target) {
/*  90 */     return builder(conditions -> new SetNameLootFunction(conditions, Optional.of(text), Optional.empty(), target));
/*     */   }
/*     */   
/*     */   public static ConditionalLootFunction.Builder<?> builder(Text name, Target target, LootContext.EntityTarget entity) {
/*  94 */     return builder(conditions -> new SetNameLootFunction(conditions, Optional.of(text), Optional.of(entityTarget), target));
/*     */   }
/*     */   
/*     */   public enum Target
/*     */     implements StringIdentifiable {
/*     */     CUSTOM_NAME("custom_name"),
/*     */     ITEM_NAME("item_name");
/*     */     public static final Codec<Target> CODEC = (Codec<Target>)StringIdentifiable.createCodec(Target::values);
/*     */     private final String id;
/*     */     
/*     */     Target(String id) {
/* 105 */       this.id = id;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 110 */       return this.id;
/*     */     }
/*     */     
/*     */     public ComponentType<Text> getComponentType() {
/* 114 */       switch (ordinal()) { default: throw new MatchException(null, null);case 1: case 0: break; }  return 
/*     */         
/* 116 */         DataComponentTypes.CUSTOM_NAME;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetNameLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
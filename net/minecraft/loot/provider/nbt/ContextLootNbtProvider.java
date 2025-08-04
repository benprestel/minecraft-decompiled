/*    */ package net.minecraft.loot.provider.nbt;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.predicate.NbtPredicate;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ContextLootNbtProvider
/*    */   implements LootNbtProvider
/*    */ {
/*    */   private static final String BLOCK_ENTITY_TARGET_NAME = "block_entity";
/*    */   
/* 45 */   private static final Target BLOCK_ENTITY_TARGET = new Target() { public NbtElement getNbt(LootContext context) { BlockEntity blockEntity = (BlockEntity)context.get(LootContextParameters.BLOCK_ENTITY); return (blockEntity != null) ? (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)blockEntity.getWorld().getRegistryManager()) : null; } public String getName() { return "block_entity"; } public Set<ContextParameter<?>> getRequiredParameters() { return Set.of(LootContextParameters.BLOCK_ENTITY); } }; public static final ContextLootNbtProvider BLOCK_ENTITY = new ContextLootNbtProvider(BLOCK_ENTITY_TARGET); private static final Codec<Target> TARGET_CODEC; public static final MapCodec<ContextLootNbtProvider> CODEC; public static final Codec<ContextLootNbtProvider> INLINE_CODEC; private final Target target; static { TARGET_CODEC = Codec.STRING.xmap(type -> { if (type.equals("block_entity")) return (Function)BLOCK_ENTITY_TARGET;  LootContext.EntityTarget entityTarget = LootContext.EntityTarget.fromString(type); return (Function)getTarget(entityTarget); }Target::getName); CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TARGET_CODEC.fieldOf("target").forGetter(())).apply((Applicative)instance, ContextLootNbtProvider::new));
/*    */     
/* 47 */     INLINE_CODEC = TARGET_CODEC.xmap(ContextLootNbtProvider::new, provider -> provider.target); }
/*    */ 
/*    */   
/*    */   private static Target getTarget(LootContext.EntityTarget entityTarget) {
/* 51 */     return new Target(entityTarget)
/*    */       {
/*    */         @Nullable
/*    */         public NbtElement getNbt(LootContext context) {
/* 55 */           Entity entity = (Entity)context.get(this.field_27917.getParameter());
/* 56 */           return (entity != null) ? (NbtElement)NbtPredicate.entityToNbt(entity) : null;
/*    */         }
/*    */ 
/*    */         
/*    */         public String getName() {
/* 61 */           return this.field_27917.name();
/*    */         }
/*    */ 
/*    */         
/*    */         public Set<ContextParameter<?>> getRequiredParameters() {
/* 66 */           return Set.of(this.field_27917.getParameter());
/*    */         }
/*    */       };
/*    */   } private static interface Target {
/*    */     @Nullable
/*    */     NbtElement getNbt(LootContext param1LootContext); String getName(); Set<ContextParameter<?>> getRequiredParameters(); } private ContextLootNbtProvider(Target target) {
/* 72 */     this.target = target;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootNbtProviderType getType() {
/* 77 */     return LootNbtProviderTypes.CONTEXT;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public NbtElement getNbt(LootContext context) {
/* 83 */     return this.target.getNbt(context);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 88 */     return this.target.getRequiredParameters();
/*    */   }
/*    */   
/*    */   public static LootNbtProvider fromTarget(LootContext.EntityTarget target) {
/* 92 */     return new ContextLootNbtProvider(getTarget(target));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\nbt\ContextLootNbtProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
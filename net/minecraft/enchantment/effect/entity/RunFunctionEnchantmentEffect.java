/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.function.CommandFunction;
/*    */ import net.minecraft.server.function.CommandFunctionManager;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class RunFunctionEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*    */   private final Identifier function;
/* 22 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("function").forGetter(RunFunctionEnchantmentEffect::function)).apply((Applicative)instance, RunFunctionEnchantmentEffect::new)); }
/*    */ 
/*    */   
/*    */   public static final MapCodec<RunFunctionEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 28 */     MinecraftServer minecraftServer = world.getServer();
/* 29 */     CommandFunctionManager commandFunctionManager = minecraftServer.getCommandFunctionManager();
/* 30 */     Optional<CommandFunction<ServerCommandSource>> optional = commandFunctionManager.getFunction(this.function);
/* 31 */     if (optional.isPresent()) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 38 */       ServerCommandSource serverCommandSource = minecraftServer.getCommandSource().withLevel(2).withSilent().withEntity(user).withWorld(world).withPosition(pos).withRotation(user.getRotationClient());
/* 39 */       commandFunctionManager.execute(optional.get(), serverCommandSource);
/*    */     } else {
/* 41 */       LOGGER.error("Enchantment run_function effect failed for non-existent function {}", this.function);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<RunFunctionEnchantmentEffect> getCodec() {
/* 47 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RunFunctionEnchantmentEffect(Identifier identifier) {
/*    */     this.function = identifier;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/RunFunctionEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier function() {
/*    */     return this.function;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\RunFunctionEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
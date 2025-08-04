/*    */ package net.minecraft.world.timer;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TimerCallbackSerializer<C>
/*    */ {
/*    */   public static final TimerCallbackSerializer<MinecraftServer> INSTANCE = (new TimerCallbackSerializer()).registerSerializer(Identifier.ofVanilla("function"), (MapCodec)FunctionTimerCallback.CODEC).registerSerializer(Identifier.ofVanilla("function_tag"), (MapCodec)FunctionTagTimerCallback.CODEC);
/*    */   private final Codecs.IdMapper<Identifier, MapCodec<? extends TimerCallback<C>>> idMapper = new Codecs.IdMapper();
/*    */   private final Codec<TimerCallback<C>> codec = this.idMapper.getCodec(Identifier.CODEC).dispatch("Type", TimerCallback::getCodec, Function.identity());
/*    */   
/*    */   public TimerCallbackSerializer<C> registerSerializer(Identifier id, MapCodec<? extends TimerCallback<C>> codec) {
/* 19 */     this.idMapper.put(id, codec);
/* 20 */     return this;
/*    */   }
/*    */   
/*    */   public Codec<TimerCallback<C>> getCodec() {
/* 24 */     return this.codec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\timer\TimerCallbackSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Arrays;
/*    */ import java.util.Locale;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public class HeightmapArgumentType extends EnumArgumentType<Heightmap.Type> {
/*    */   static {
/* 13 */     HEIGHTMAP_CODEC = (Codec<Heightmap.Type>)StringIdentifiable.createCodec(HeightmapArgumentType::getHeightmapTypes, name -> name.toLowerCase(Locale.ROOT));
/*    */   }
/*    */   private static final Codec<Heightmap.Type> HEIGHTMAP_CODEC;
/*    */   private static Heightmap.Type[] getHeightmapTypes() {
/* 17 */     return (Heightmap.Type[])Arrays.<Heightmap.Type>stream(Heightmap.Type.values()).filter(Heightmap.Type::isStoredServerSide).toArray(i -> new Heightmap.Type[i]);
/*    */   }
/*    */   
/*    */   private HeightmapArgumentType() {
/* 21 */     super(HEIGHTMAP_CODEC, HeightmapArgumentType::getHeightmapTypes);
/*    */   }
/*    */   
/*    */   public static HeightmapArgumentType heightmap() {
/* 25 */     return new HeightmapArgumentType();
/*    */   }
/*    */   
/*    */   public static Heightmap.Type getHeightmap(CommandContext<ServerCommandSource> context, String id) {
/* 29 */     return (Heightmap.Type)context.getArgument(id, Heightmap.Type.class);
/*    */   }
/*    */ 
/*    */   
/*    */   protected String transformValueName(String name) {
/* 34 */     return name.toLowerCase(Locale.ROOT);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\HeightmapArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
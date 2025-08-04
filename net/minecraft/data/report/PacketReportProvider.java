/*    */ package net.minecraft.data.report;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import java.nio.file.Path;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.state.ConfigurationStates;
/*    */ import net.minecraft.network.state.HandshakeStates;
/*    */ import net.minecraft.network.state.LoginStates;
/*    */ import net.minecraft.network.state.NetworkState;
/*    */ import net.minecraft.network.state.PlayStateFactories;
/*    */ import net.minecraft.network.state.QueryStates;
/*    */ 
/*    */ public class PacketReportProvider implements DataProvider {
/*    */   public PacketReportProvider(DataOutput output) {
/* 24 */     this.output = output;
/*    */   }
/*    */   private final DataOutput output;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 29 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("packets.json");
/* 30 */     return DataProvider.writeToPath(writer, toJson(), path);
/*    */   }
/*    */   
/*    */   private JsonElement toJson() {
/* 34 */     JsonObject jsonObject = new JsonObject();
/*    */     
/* 36 */     ((Map)Stream.<NetworkState.Factory>of(new NetworkState.Factory[] { (NetworkState.Factory)HandshakeStates.C2S_FACTORY, (NetworkState.Factory)QueryStates.S2C_FACTORY, (NetworkState.Factory)QueryStates.C2S_FACTORY, (NetworkState.Factory)LoginStates.S2C_FACTORY, (NetworkState.Factory)LoginStates.C2S_FACTORY, (NetworkState.Factory)ConfigurationStates.S2C_FACTORY, (NetworkState.Factory)ConfigurationStates.C2S_FACTORY, (NetworkState.Factory)PlayStateFactories.S2C, (NetworkState.Factory)PlayStateFactories.C2S
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 46 */         }).map(NetworkState.Factory::buildUnbound)
/* 47 */       .collect(Collectors.groupingBy(NetworkState.Unbound::phase)))
/* 48 */       .forEach((phase, states) -> {
/*    */           JsonObject jsonObject2 = new JsonObject();
/*    */ 
/*    */ 
/*    */           
/*    */           jsonObject.add(phase.getId(), (JsonElement)jsonObject2);
/*    */ 
/*    */ 
/*    */           
/*    */           states.forEach(());
/*    */         });
/*    */ 
/*    */     
/* 61 */     return (JsonElement)jsonObject;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 66 */     return "Packet Report";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\PacketReportProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
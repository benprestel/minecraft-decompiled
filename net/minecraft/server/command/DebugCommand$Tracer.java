/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import net.minecraft.server.function.Tracer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class Tracer
/*     */   implements CommandOutput, Tracer
/*     */ {
/*     */   public static final int MARGIN = 1;
/*     */   private final PrintWriter writer;
/*     */   private int lastIndentWidth;
/*     */   private boolean expectsCommandResult;
/*     */   
/*     */   Tracer(PrintWriter writer) {
/* 158 */     this.writer = writer;
/*     */   }
/*     */   
/*     */   private void writeIndent(int width) {
/* 162 */     writeIndentWithoutRememberingWidth(width);
/* 163 */     this.lastIndentWidth = width;
/*     */   }
/*     */   
/*     */   private void writeIndentWithoutRememberingWidth(int width) {
/* 167 */     for (int i = 0; i < width + 1; i++) {
/* 168 */       this.writer.write("    ");
/*     */     }
/*     */   }
/*     */   
/*     */   private void writeNewLine() {
/* 173 */     if (this.expectsCommandResult) {
/* 174 */       this.writer.println();
/* 175 */       this.expectsCommandResult = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void traceCommandStart(int depth, String command) {
/* 181 */     writeNewLine();
/* 182 */     writeIndent(depth);
/* 183 */     this.writer.print("[C] ");
/* 184 */     this.writer.print(command);
/* 185 */     this.expectsCommandResult = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void traceCommandEnd(int depth, String command, int result) {
/* 190 */     if (this.expectsCommandResult) {
/* 191 */       this.writer.print(" -> ");
/* 192 */       this.writer.println(result);
/* 193 */       this.expectsCommandResult = false;
/*     */     } else {
/* 195 */       writeIndent(depth);
/* 196 */       this.writer.print("[R = ");
/* 197 */       this.writer.print(result);
/* 198 */       this.writer.print("] ");
/* 199 */       this.writer.println(command);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void traceFunctionCall(int depth, Identifier function, int size) {
/* 205 */     writeNewLine();
/* 206 */     writeIndent(depth);
/* 207 */     this.writer.print("[F] ");
/* 208 */     this.writer.print(function);
/* 209 */     this.writer.print(" size=");
/* 210 */     this.writer.println(size);
/*     */   }
/*     */ 
/*     */   
/*     */   public void traceError(String message) {
/* 215 */     writeNewLine();
/* 216 */     writeIndent(this.lastIndentWidth + 1);
/* 217 */     this.writer.print("[E] ");
/* 218 */     this.writer.print(message);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendMessage(Text message) {
/* 223 */     writeNewLine();
/* 224 */     writeIndentWithoutRememberingWidth(this.lastIndentWidth + 1);
/* 225 */     this.writer.print("[M] ");
/* 226 */     this.writer.println(message.getString());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldReceiveFeedback() {
/* 231 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldTrackOutput() {
/* 236 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastConsoleToOps() {
/* 241 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean cannotBeSilenced() {
/* 246 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 251 */     IOUtils.closeQuietly(this.writer);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugCommand$Tracer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
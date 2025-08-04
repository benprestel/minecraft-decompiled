/*    */ package net.minecraft.server.dedicated;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.InputStream;
/*    */ import java.io.OutputStream;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Properties;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.util.Urls;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class EulaReader {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final Path eulaFile;
/*    */   private final boolean eulaAgreedTo;
/*    */   
/*    */   public EulaReader(Path eulaFile) {
/* 19 */     this.eulaFile = eulaFile;
/* 20 */     this.eulaAgreedTo = (SharedConstants.isDevelopment || checkEulaAgreement());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean checkEulaAgreement() {
/*    */     
/* 32 */     try { InputStream inputStream = Files.newInputStream(this.eulaFile, new java.nio.file.OpenOption[0]);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       try { Properties properties = new Properties();
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         properties.load(inputStream);
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 48 */         boolean bool = Boolean.parseBoolean(properties.getProperty("eula", "false"));
/* 49 */         if (inputStream != null) inputStream.close();  return bool; } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 50 */     { LOGGER.warn("Failed to load {}", this.eulaFile);
/* 51 */       createEulaFile();
/* 52 */       return false; }
/*    */   
/*    */   }
/*    */   
/*    */   public boolean isEulaAgreedTo() {
/* 57 */     return this.eulaAgreedTo;
/*    */   }
/*    */   
/*    */   private void createEulaFile() {
/* 61 */     if (SharedConstants.isDevelopment) {
/*    */       return;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 69 */     try { OutputStream outputStream = Files.newOutputStream(this.eulaFile, new java.nio.file.OpenOption[0]);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       try { Properties properties = new Properties();
/*    */ 
/*    */ 
/*    */         
/*    */         properties.setProperty("eula", "false");
/*    */ 
/*    */         
/*    */         properties.store(outputStream, "By changing the setting below to TRUE you are indicating your agreement to our EULA (" + String.valueOf(Urls.EULA) + ").");
/*    */ 
/*    */         
/* 84 */         if (outputStream != null) outputStream.close();  } catch (Throwable throwable) { if (outputStream != null) try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 85 */     { LOGGER.warn("Failed to save {}", this.eulaFile, exception); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\EulaReader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import java.text.ParseException;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ import java.util.Locale;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class BanEntry<T> extends ServerConfigEntry<T> {
/*    */   public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.ROOT);
/*    */   public static final String FOREVER = "forever";
/*    */   protected final Date creationDate;
/*    */   protected final String source;
/*    */   @Nullable
/*    */   protected final Date expiryDate;
/*    */   protected final String reason;
/*    */   
/*    */   public BanEntry(@Nullable T key, @Nullable Date creationDate, @Nullable String source, @Nullable Date expiryDate, @Nullable String reason) {
/* 21 */     super(key);
/* 22 */     this.creationDate = (creationDate == null) ? new Date() : creationDate;
/* 23 */     this.source = (source == null) ? "(Unknown)" : source;
/* 24 */     this.expiryDate = expiryDate;
/* 25 */     this.reason = (reason == null) ? "Banned by an operator." : reason;
/*    */   }
/*    */   
/*    */   protected BanEntry(@Nullable T key, JsonObject json) {
/* 29 */     super(key);
/*    */     
/*    */     Date date, date2;
/*    */     try {
/* 33 */       date = json.has("created") ? DATE_FORMAT.parse(json.get("created").getAsString()) : new Date();
/* 34 */     } catch (ParseException parseException) {
/* 35 */       date = new Date();
/*    */     } 
/*    */     
/* 38 */     this.creationDate = date;
/* 39 */     this.source = json.has("source") ? json.get("source").getAsString() : "(Unknown)";
/*    */ 
/*    */     
/*    */     try {
/* 43 */       date2 = json.has("expires") ? DATE_FORMAT.parse(json.get("expires").getAsString()) : null;
/* 44 */     } catch (ParseException parseException2) {
/* 45 */       date2 = null;
/*    */     } 
/*    */     
/* 48 */     this.expiryDate = date2;
/* 49 */     this.reason = json.has("reason") ? json.get("reason").getAsString() : "Banned by an operator.";
/*    */   }
/*    */   
/*    */   public Date getCreationDate() {
/* 53 */     return this.creationDate;
/*    */   }
/*    */   
/*    */   public String getSource() {
/* 57 */     return this.source;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Date getExpiryDate() {
/* 62 */     return this.expiryDate;
/*    */   }
/*    */   
/*    */   public String getReason() {
/* 66 */     return this.reason;
/*    */   }
/*    */ 
/*    */   
/*    */   public abstract Text toText();
/*    */   
/*    */   boolean isInvalid() {
/* 73 */     return (this.expiryDate == null) ? false : this.expiryDate.before(new Date());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void write(JsonObject json) {
/* 78 */     json.addProperty("created", DATE_FORMAT.format(this.creationDate));
/* 79 */     json.addProperty("source", this.source);
/* 80 */     json.addProperty("expires", (this.expiryDate == null) ? "forever" : DATE_FORMAT.format(this.expiryDate));
/* 81 */     json.addProperty("reason", this.reason);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\BanEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
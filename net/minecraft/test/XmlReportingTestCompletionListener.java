/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.google.common.base.Stopwatch;
/*    */ import java.io.File;
/*    */ import java.time.Instant;
/*    */ import java.time.format.DateTimeFormatter;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import javax.xml.parsers.DocumentBuilderFactory;
/*    */ import javax.xml.parsers.ParserConfigurationException;
/*    */ import javax.xml.transform.Transformer;
/*    */ import javax.xml.transform.TransformerException;
/*    */ import javax.xml.transform.TransformerFactory;
/*    */ import javax.xml.transform.dom.DOMSource;
/*    */ import javax.xml.transform.stream.StreamResult;
/*    */ import org.w3c.dom.Document;
/*    */ import org.w3c.dom.Element;
/*    */ 
/*    */ public class XmlReportingTestCompletionListener implements TestCompletionListener {
/*    */   private final Document document;
/*    */   private final Element testSuiteElement;
/*    */   private final Stopwatch stopwatch;
/*    */   private final File file;
/*    */   
/*    */   public XmlReportingTestCompletionListener(File file) throws ParserConfigurationException {
/* 25 */     this.file = file;
/* 26 */     this.document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
/* 27 */     this.testSuiteElement = this.document.createElement("testsuite");
/* 28 */     Element element = this.document.createElement("testsuite");
/* 29 */     element.appendChild(this.testSuiteElement);
/* 30 */     this.document.appendChild(element);
/* 31 */     this.testSuiteElement.setAttribute("timestamp", DateTimeFormatter.ISO_INSTANT.format(Instant.now()));
/* 32 */     this.stopwatch = Stopwatch.createStarted();
/*    */   }
/*    */   
/*    */   private Element addTestCase(GameTestState test, String name) {
/* 36 */     Element element = this.document.createElement("testcase");
/* 37 */     element.setAttribute("name", name);
/* 38 */     element.setAttribute("classname", test.getStructure().toString());
/* 39 */     element.setAttribute("time", String.valueOf(test.getElapsedMilliseconds() / 1000.0D));
/* 40 */     this.testSuiteElement.appendChild(element);
/* 41 */     return element;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTestFailed(GameTestState test) {
/* 46 */     String string = test.getId().toString();
/* 47 */     String string2 = test.getThrowable().getMessage();
/* 48 */     Element element = this.document.createElement(test.isRequired() ? "failure" : "skipped");
/* 49 */     element.setAttribute("message", "(" + test.getPos().toShortString() + ") " + string2);
/* 50 */     Element element2 = addTestCase(test, string);
/* 51 */     element2.appendChild(element);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTestPassed(GameTestState test) {
/* 56 */     String string = test.getId().toString();
/* 57 */     addTestCase(test, string);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onStopped() {
/* 62 */     this.stopwatch.stop();
/* 63 */     this.testSuiteElement.setAttribute("time", String.valueOf(this.stopwatch.elapsed(TimeUnit.MILLISECONDS) / 1000.0D));
/*    */     
/*    */     try {
/* 66 */       saveReport(this.file);
/* 67 */     } catch (TransformerException transformerException) {
/* 68 */       throw new Error("Couldn't save test report", transformerException);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void saveReport(File file) throws TransformerException {
/* 73 */     TransformerFactory transformerFactory = TransformerFactory.newInstance();
/* 74 */     Transformer transformer = transformerFactory.newTransformer();
/* 75 */     DOMSource dOMSource = new DOMSource(this.document);
/* 76 */     StreamResult streamResult = new StreamResult(file);
/* 77 */     transformer.transform(dOMSource, streamResult);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\XmlReportingTestCompletionListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
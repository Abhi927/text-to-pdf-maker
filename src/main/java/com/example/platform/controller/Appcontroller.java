package com.example.platform.controller;
//Spring Boot
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//Java
import java.io.ByteArrayOutputStream;

//iText Core
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;

//iText Canvas
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.events.PdfDocumentEvent;
//iText Font
import com.itextpdf.kernel.font.PdfFontFactory;

//iText Layout
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.font.FontProvider;
import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.resolver.font.DefaultFontProvider;
@RestController
public class Appcontroller {
	@PostMapping("/generate-pdf")
	public ResponseEntity<byte[]> generatePdf(@RequestBody String html) {
	    try {
	        ByteArrayOutputStream out = new ByteArrayOutputStream();

	        // ✅ YAHAN se start
	        ConverterProperties props = new ConverterProperties();

	        FontProvider fontProvider = new DefaultFontProvider(false, false, false);
	        fontProvider.addSystemFonts(); // emoji + unicode support

	        props.setFontProvider(fontProvider);

	        HtmlConverter.convertToPdf(html, out, props);
	        // ✅ YAHAN tak

	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=text.pdf")
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(out.toByteArray());

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().build();
	    }
	}
//	public ResponseEntity<byte[]> generatePdf(@RequestBody String text) {
//	    try {
//	        ByteArrayOutputStream out = new ByteArrayOutputStream();
//
//	        PdfWriter writer = new PdfWriter(out);
//	        PdfDocument pdfDoc = new PdfDocument(writer);
//
//	        // ✅ Page number handler
//	        pdfDoc.addEventHandler(PdfDocumentEvent.END_PAGE, event -> {
//	            PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
//	            PdfPage page = docEvent.getPage();
//	            PdfCanvas canvas = new PdfCanvas(page);
//
//	            try {
//	                canvas.beginText()
//	                      .setFontAndSize(PdfFontFactory.createFont(), 10)
//	                      .moveText(500, 20)
//	                      .showText("Page " + pdfDoc.getPageNumber(page))
//	                      .endText();
//	            } catch (Exception e) {
//	                e.printStackTrace();
//	            }
//	        });
//
//	        Document document = new Document(pdfDoc);
//	        document.setMargins(20, 20, 20, 20);
//
//	        String[] lines = text.split("\n");
//
//	        for (String line : lines) {
//	            document.add(new Paragraph(line));
//	        }
//
//	        document.close();
//
//	        return ResponseEntity.ok()
//	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=text.pdf")
//	                .contentType(MediaType.APPLICATION_PDF)
//	                .body(out.toByteArray());
//
//	    } catch (Exception e) {
//	        return ResponseEntity.internalServerError().build();
//	    }
	}


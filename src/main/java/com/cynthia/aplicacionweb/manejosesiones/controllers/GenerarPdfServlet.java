package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.models.DetalleCarro;
import com.cynthia.aplicacionweb.manejosesiones.models.ItemCarro;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginServiceSessionImplement;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.kernel.colors.DeviceRgb;

import com.itextpdf.layout.properties.UnitValue;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

@WebServlet("/generar-pdf")
public class GenerarPdfServlet extends HttpServlet {
    
    // Color constants for PDF styling
    private static final DeviceRgb HEADER_COLOR = new DeviceRgb(70, 130, 180);
    private static final DeviceRgb WHITE_COLOR = new DeviceRgb(255, 255, 255);
    private static final DeviceRgb GRAY_COLOR = new DeviceRgb(128, 128, 128);
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Verificar autenticación
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);
        
        if (!usernameOptional.isPresent()) {
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }
        
        // Obtener carrito de la sesión
        HttpSession session = req.getSession();
        DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
        
        if (detalleCarro == null || detalleCarro.getItem().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/ver-carro");
            return;
        }
        
        // Configurar respuesta para PDF
        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "attachment; filename=factura_" + 
                       new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".pdf");
        
        try {
            // Crear documento PDF
            PdfWriter writer = new PdfWriter(resp.getOutputStream());
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);
            
            // Configurar documento
            
            // Encabezado de la factura
            document.add(new Paragraph("🏪 TIENDA ONLINE")
                    .setFontSize(20)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(HEADER_COLOR));
            
            document.add(new Paragraph("FACTURA DE VENTA")
                    .setFontSize(16)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginBottom(20));
            
            // Información de la factura
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            document.add(new Paragraph("Fecha: " + dateFormat.format(new Date()))
                    .setMarginBottom(5));
            document.add(new Paragraph("Cliente: " + usernameOptional.get())
                    .setMarginBottom(5));
            document.add(new Paragraph("Factura No: FAC-" + 
                    new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()))
                    .setMarginBottom(20));
            
            // Crear tabla de productos
            Table table = new Table(UnitValue.createPercentArray(new float[]{1, 3, 2, 1, 2}));
            table.setWidth(UnitValue.createPercentValue(100));
            
            // Encabezados de la tabla
            table.addHeaderCell(new Cell().add(new Paragraph("ID"))
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            table.addHeaderCell(new Cell().add(new Paragraph("Producto"))
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            table.addHeaderCell(new Cell().add(new Paragraph("Precio Unit."))
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            table.addHeaderCell(new Cell().add(new Paragraph("Cant."))
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            table.addHeaderCell(new Cell().add(new Paragraph("Subtotal"))
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            // Agregar productos a la tabla
            for (ItemCarro item : detalleCarro.getItem()) {
                table.addCell(new Cell().add(new Paragraph(String.valueOf(item.getProducto().getIdProducto())))
                        .setTextAlignment(TextAlignment.CENTER));
                table.addCell(new Cell().add(new Paragraph(item.getProducto().getNombre())));
                table.addCell(new Cell().add(new Paragraph("$" + String.format("%.2f", item.getProducto().getPrecio())))
                        .setTextAlignment(TextAlignment.RIGHT));
                table.addCell(new Cell().add(new Paragraph(String.valueOf(item.getCantidad())))
                        .setTextAlignment(TextAlignment.CENTER));
                table.addCell(new Cell().add(new Paragraph("$" + String.format("%.2f", item.getSubtotal())))
                        .setTextAlignment(TextAlignment.RIGHT));
            }
            
            document.add(table);
            
            // Totales
            document.add(new Paragraph("\n"));
            
            Table totalsTable = new Table(UnitValue.createPercentArray(new float[]{3, 1}));
            totalsTable.setWidth(UnitValue.createPercentValue(50));
            totalsTable.setMarginLeft(50);
            
            totalsTable.addCell(new Cell().add(new Paragraph("Subtotal:"))
                    .setBold()
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null));
            totalsTable.addCell(new Cell().add(new Paragraph("$" + String.format("%.2f", detalleCarro.getSubtotal())))
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null));
            
            totalsTable.addCell(new Cell().add(new Paragraph("IVA (15%):"))
                    .setBold()
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null));
            totalsTable.addCell(new Cell().add(new Paragraph("$" + String.format("%.2f", detalleCarro.getIva())))
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null));
            
            totalsTable.addCell(new Cell().add(new Paragraph("TOTAL:"))
                    .setBold()
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null)
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR));
            totalsTable.addCell(new Cell().add(new Paragraph("$" + String.format("%.2f", detalleCarro.getTotal())))
                    .setBold()
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(null)
                    .setBackgroundColor(HEADER_COLOR)
                    .setFontColor(WHITE_COLOR));
            
            document.add(totalsTable);
            
            // Pie de página
            document.add(new Paragraph("\n\n¡Gracias por su compra!")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(12)
                    .setBold()
                    .setFontColor(HEADER_COLOR));
            
            document.add(new Paragraph("Tienda Online - Sistema de Manejo de Sesiones")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(8)
                    .setFontColor(GRAY_COLOR));
            
            document.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
                          "Error al generar el PDF: " + e.getMessage());
        }
    }
}
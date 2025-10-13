package util;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

import be.quodlibet.boxable.BaseTable;
import be.quodlibet.boxable.Row;
import be.quodlibet.boxable.Cell;

import javax.swing.table.TableModel;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Genera un reporte de ventas en PDF con formato horizontal, tabla y filtros aplicados.
 * Requiere Apache PDFBox y Boxable en el classpath.
 * 
 * @author Miguel Vargas
 */
public class GeneradorReportePDFBox {

    public static void guardar(TableModel modeloTabla, String totalVentas, String totalRecaudado,
                               String vendedor, String tipoEquipo, String fechaDia, String desde, String hasta) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String nombreArchivo = "reporte_ventas_" + timestamp + ".pdf";

            // Ruta del archivo
            String rutaBase = System.getProperty("user.dir");
            File carpeta = new File(rutaBase, "reportes");

            // Crear carpeta si no existe
            if (!carpeta.exists()) carpeta.mkdirs();

            // Crear archivo dentro de /reportes
            File archivo = new File(carpeta, nombreArchivo);

            // Crear documento PDF
            PDDocument document = new PDDocument();


            // Dimensiones horizontales
            PDRectangle landscape = new PDRectangle(PDRectangle.LETTER.getHeight(), PDRectangle.LETTER.getWidth());
            PDPage page = new PDPage(landscape);
            document.addPage(page);

            // Encabezado con filtros
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.setFont(PDType1Font.HELVETICA, 10);
            contentStream.beginText();
            contentStream.setLeading(14f);
            contentStream.newLineAtOffset(50, landscape.getHeight() - 80);

            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
            contentStream.showText("Reporte de Ventas");
            contentStream.newLine();
            contentStream.setFont(PDType1Font.HELVETICA, 10);
            contentStream.showText("Generado el: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()));
            contentStream.newLine();
            contentStream.newLine();

            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            contentStream.showText("Filtros aplicados:");
            contentStream.newLine();
            contentStream.setFont(PDType1Font.HELVETICA, 10);
            contentStream.showText("- Vendedor: " + vendedor);
            contentStream.newLine();
            contentStream.showText("- Tipo de equipo: " + tipoEquipo);
            contentStream.newLine();
            contentStream.showText("- Fecha puntual: " + (fechaDia.isEmpty() ? "-" : fechaDia));
            contentStream.newLine();
            contentStream.showText("- Rango: " + (desde.isEmpty() && hasta.isEmpty() ? "-" : desde + " a " + hasta));
            contentStream.endText();
            contentStream.close();

            // Tabla con Boxable
            float margin = 50;
            float yStart = landscape.getHeight() - 180;
            float tableWidth = landscape.getWidth() - 2 * margin;
            float bottomMargin = 50;

            BaseTable table = new BaseTable(yStart, yStart, bottomMargin, tableWidth, margin, document, page, true, true);

            Row<PDPage> headerRow = table.createRow(15f);
            for (int i = 0; i < modeloTabla.getColumnCount(); i++) {
                Cell<PDPage> cell = headerRow.createCell(100f / modeloTabla.getColumnCount(), modeloTabla.getColumnName(i));
                cell.setFont(PDType1Font.HELVETICA_BOLD);
                cell.setFontSize(10);
            }
            table.addHeaderRow(headerRow);

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                Row<PDPage> row = table.createRow(12f);
                for (int j = 0; j < modeloTabla.getColumnCount(); j++) {
                    Object valor = modeloTabla.getValueAt(i, j);
                    Cell<PDPage> cell = row.createCell(100f / modeloTabla.getColumnCount(), valor != null ? valor.toString() : "-");
                    cell.setFont(PDType1Font.HELVETICA);
                    cell.setFontSize(9);
                }
            }

            table.draw();

            // Resumen
            PDPageContentStream resumenStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true);
            resumenStream.beginText();
            resumenStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
            resumenStream.setLeading(14f);
            resumenStream.newLineAtOffset(50, 80);
            resumenStream.showText("Resumen:");
            resumenStream.newLine();
            resumenStream.setFont(PDType1Font.HELVETICA, 10);
            resumenStream.showText("- Ventas realizadas: " + totalVentas.replace("Ventas realizadas: ", ""));
            resumenStream.newLine();
            resumenStream.showText("- Monto total recaudado: $" + totalRecaudado.replace("Monto total recaudado: $", ""));
            resumenStream.endText();
            resumenStream.close();

            document.save(archivo);
            document.close();

            Mensajes.exito("Reporte PDF guardado en: " + archivo.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
            Mensajes.error("Error al generar el PDF.");
        }
    }
}
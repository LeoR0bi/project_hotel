package hu.progmasters.hotel.service;

import com.lowagie.text.Font;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import hu.progmasters.hotel.dto.GuestInfo;

import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class UserPDFExporter {
    private List<GuestInfo> listUsers;

    public UserPDFExporter(List<GuestInfo> listUsers) {
        this.listUsers = listUsers;
    }

    private void writeTableHeader(PdfPTable table) {
        PdfPCell cell = new PdfPCell();
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setBackgroundColor(Color.BLUE);
        cell.setPadding(5);

        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setColor(Color.WHITE);

        cell.setPhrase(new Phrase("Id", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("E-mail", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("firstName", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("lastName", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("phoneNumber", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("address", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("birthDate", font));
        table.addCell(cell);
    }

    private void writeTableData(PdfPTable table) {
        PdfPCell cell = new PdfPCell();
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setColor(Color.BLACK);
        for (GuestInfo guest : listUsers) {
            cell.setPhrase(new Phrase(String.valueOf(guest.getId()), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(guest.getEmail(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(guest.getFirstName(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(guest.getLastName(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(guest.getPhoneNumber(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(guest.getAddress(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(guest.getBirthDate()), font));
            table.addCell(cell);
        }
    }

    public void export(HttpServletResponse response) throws DocumentException, IOException {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        font.setSize(12);
        font.setColor(Color.BLUE);

        Paragraph p = new Paragraph("List of Guest", font);
        p.setAlignment(Element.ALIGN_CENTER);

        document.add(p);

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100f);
        table.setWidths(new float[]{1.5f, 4.0f, 2.0f, 2.0f, 3.5f, 3.5f, 3.5f});
        table.setSpacingBefore(10);

        writeTableHeader(table);
        writeTableData(table);

        document.add(table);

        document.close();

    }
}

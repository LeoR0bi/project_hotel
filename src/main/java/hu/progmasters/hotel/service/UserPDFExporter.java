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
        for (GuestInfo guest : listUsers) {
            table.addCell(String.valueOf(guest.getId()));
            table.addCell(guest.getEmail());
            table.addCell(guest.getFirstName());
            table.addCell(guest.getLastName());
            table.addCell(guest.getPhoneNumber());
            table.addCell(guest.getAddress());
            table.addCell(String.valueOf(guest.getBirthDate()));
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
        p.setAlignment(Paragraph.ALIGN_CENTER);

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

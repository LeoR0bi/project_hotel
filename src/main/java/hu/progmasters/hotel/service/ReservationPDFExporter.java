package hu.progmasters.hotel.service;

import com.lowagie.text.Font;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.ReservationDiary;

import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class ReservationPDFExporter {
    private List<ReservationDiary> listReservation;

    public ReservationPDFExporter(List<ReservationDiary> listReservation) {
        this.listReservation = listReservation;
    }

    private void writeTableHeader(PdfPTable table) {
        PdfPCell cell = new PdfPCell();
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setBackgroundColor(Color.BLUE);

        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setColor(Color.WHITE);
        cell.setPhrase(new Phrase("Id", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("E-mail", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("startDate", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("endDate", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("NumberOfPeople", font));
        table.addCell(cell);
        cell.setPhrase(new Phrase("NumberOfRequestedRooms", font));
        table.addCell(cell);
    }

    private void writeTableData(PdfPTable table) {
        PdfPCell cell = new PdfPCell();
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        Font font = FontFactory.getFont(FontFactory.HELVETICA);
        font.setColor(Color.BLACK);
        for (ReservationDiary reservationDiary : listReservation) {
            cell.setPhrase(new Phrase(String.valueOf(reservationDiary.getId()), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(reservationDiary.getEmail(), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(reservationDiary.getStartDate()), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(reservationDiary.getEndDate()), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(reservationDiary.getNumberOfPeople()), font));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(reservationDiary.getNumberOfRequestedRooms()), font));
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

        Paragraph p = new Paragraph("List of Reservation", font);
        p.setAlignment(Element.ALIGN_CENTER);

        document.add(p);

        PdfPTable table = new PdfPTable(6);
        table.setWidths(new float[]{1.5f, 4.0f, 2.0f, 2.0f, 4.0f, 5.0f});
        table.setSpacingBefore(10);
        writeTableHeader(table);
        writeTableData(table);

        document.add(table);

        document.close();

    }
}

package hu.progmasters.hotel.service;

import com.lowagie.text.Font;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.domain.Room;
import hu.progmasters.hotel.dto.GuestInfo;
import hu.progmasters.hotel.dto.ReservationDiary;

import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class ReservationPDFExporter {
    private List<ReservationDiary> listReservation;
    private GuestService guestService;

    public ReservationPDFExporter(List<ReservationDiary> listReservation) {
        this.listReservation = listReservation;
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
        cell.setPhrase(new Phrase("startDate", font));
        table.addCell(cell);

        cell.setPhrase(new Phrase("endDate", font));
        table.addCell(cell);

//        cell.setPhrase(new Phrase("room", font));
//        table.addCell(cell);
//        cell.setPhrase(new Phrase("guest", font));
//        table.addCell(cell);
    }

    private void writeTableData(PdfPTable table) {
        for (ReservationDiary reservationDiary : listReservation) {
            table.addCell(String.valueOf(reservationDiary.getId()));
            table.addCell(reservationDiary.getEmail());
            table.addCell(String.valueOf(reservationDiary.getStartDate()));
            table.addCell(String.valueOf(reservationDiary.getEndDate()));
//            table.addCell(String.valueOf(reservationDiary.getRoom()));
//            table.addCell(String.valueOf(guestService.findGuestById(reservationDiary.getGuest())));
        }
    }

    public void export(HttpServletResponse response) throws DocumentException, IOException {
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        font.setSize(12);
        font.setColor(Color.BLUE);

        Paragraph p = new Paragraph("List of Reservation", font);
        p.setAlignment(Paragraph.ALIGN_CENTER);

        document.add(p);

        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100f);
        table.setWidths(new float[]{1.5f, 4.0f, 2.0f, 2.0f});
        table.setSpacingBefore(10);

        writeTableHeader(table);
        writeTableData(table);

        document.add(table);

        document.close();

    }
}

package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import com.lowagie.text.*;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void generate(
            File file,
            String contractNum, String contractDate,
            String clientName, String phone, String email,
            String passportNum, String passportIssued,
            String country, String resort, String hotel, String stars,
            String meal, String room, String startDate, String endDate,
            String adults, String children, boolean transfer, boolean insurance,
            String tourOperator, String totalPrice, String prepayment,
            String remainingAmount, String finalPaymentDate
    ) throws Exception {

        Document document = new Document(PageSize.A4, 40, 40, 95, 40);
        PdfWriter.getInstance(document, new FileOutputStream(file));
        document.open();

        java.net.URL logoUrl = PDFGenerator.class.getResource("logo.png");
        if (logoUrl != null) {
            Image logo = Image.getInstance(logoUrl);
            logo.scaleToFit(70, 70);

            float x = PageSize.A4.getWidth() - logo.getScaledWidth() - 20;
            float y = PageSize.A4.getHeight() - logo.getScaledHeight() - 20;
            logo.setAbsolutePosition(x, y);

            document.add(logo);
        }

        BaseFont baseFont = BaseFont.createFont("C:\\Windows\\Fonts\\arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        Font titleFont = new Font(baseFont, 15, Font.BOLD);
        Font sectionFont = new Font(baseFont, 12, Font.BOLD);
        Font regularFont = new Font(baseFont, 10, Font.NORMAL);
        Font boldFont = new Font(baseFont, 10, Font.BOLD);

        Paragraph title = new Paragraph("ДОГОВОР О РЕАЛИЗАЦИИ ТУРИСТСКОГО ПРОДУКТА № " + contractNum, titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(10);
        document.add(title);

        Paragraph subHeader = new Paragraph("г. Воронеж                                                                 Дата: " + contractDate, regularFont);
        subHeader.setSpacingAfter(15);
        document.add(subHeader);

        document.add(new Paragraph("1. ДАННЫЕ ЗАКАЗЧИКА (ТУРИСТА)", sectionFont));
        document.add(new Paragraph("ФИО Заказчика: " + clientName, boldFont));
        document.add(new Paragraph("Паспорт: " + passportNum + " (выдан: " + passportIssued + ")", regularFont));
        document.add(new Paragraph("Контакты: тел. " + phone + ", email: " + email, regularFont));
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("2. ПАРАМЕТРЫ ТУРИСТСКОГО ПРОДУКТА", sectionFont));
        Paragraph space = new Paragraph(" ");
        space.setSpacingAfter(5);
        document.add(space);

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{35f, 65f});

        addRow(table, "Направление (Страна / Курорт):", country + ", " + resort, boldFont, regularFont);
        addRow(table, "Отель и категория:", hotel + " (" + stars + ")", boldFont, regularFont);
        addRow(table, "Размещение и питание:", room + " / " + meal, boldFont, regularFont);
        addRow(table, "Сроки поездки:", "с " + startDate + " по " + endDate, boldFont, regularFont);
        addRow(table, "Количество туристов:", "Взрослых: " + adults + ", Детей: " + children, boldFont, regularFont);
        addRow(table, "Дополнительные услуги:",
                "Трансфер: " + (transfer ? "Включён" : "Нет") + " | Страховка: " + (insurance ? "Включена" : "Нет"),
                boldFont, regularFont);
        addRow(table, "Туроператор:", tourOperator, boldFont, regularFont);

        document.add(table);
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("3. СТОИМОСТЬ И ПОРЯДОК ОПЛАТЫ", sectionFont));
        document.add(new Paragraph("Общая стоимость тура: " + totalPrice + " руб.", boldFont));
        document.add(new Paragraph("Внесённая предоплата (аванс): " + prepayment + " руб.", regularFont));
        document.add(new Paragraph("Остаток к оплате: " + remainingAmount + " руб.", regularFont));
        document.add(new Paragraph("Срок полной оплаты: до " + finalPaymentDate, regularFont));
        document.add(Chunk.NEWLINE);

        document.add(Chunk.NEWLINE);
        PdfPTable signTable = new PdfPTable(2);
        signTable.setWidthPercentage(100);
        signTable.addCell(new Phrase("Турагентство «Мой Тур»:\n\n___________________ / Менеджер /", regularFont));
        signTable.addCell(new Phrase("Заказчик:\n\n___________________ / " + clientName + " /", regularFont));
        document.add(signTable);

        document.close();
    }

    private static void addRow(PdfPTable table, String key, String value, Font keyFont, Font valFont) {
        table.addCell(new Phrase(key, keyFont));
        table.addCell(new Phrase(value != null ? value : "-", valFont));
    }
}

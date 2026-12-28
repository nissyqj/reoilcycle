package com.reoilcycle.model;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xddf.usermodel.chart.AxisCrossBetween;
import org.apache.poi.xddf.usermodel.chart.AxisCrosses;
import org.apache.poi.xddf.usermodel.chart.AxisPosition;
import org.apache.poi.xddf.usermodel.chart.BarDirection;
import org.apache.poi.xddf.usermodel.chart.ChartTypes;
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData;
import org.apache.poi.xddf.usermodel.chart.XDDFCategoryAxis;
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory;
import org.apache.poi.xddf.usermodel.chart.XDDFValueAxis;
import org.apache.poi.xssf.usermodel.XSSFChart;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReportGenerator implements ReportGenerator {
    private static final int HEADER_ROW = 2;
    private static final int FIRST_DATA_ROW = 3;

    @Override
    public void generate(List<MonthlySummary> summaries, File file) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = workbook.createSheet("Recycling Report");
            writeTable(workbook, sheet, summaries);

            int lastDataRow = FIRST_DATA_ROW + summaries.size() - 1;
            XSSFDrawing drawing = sheet.createDrawingPatriarch();
            addBarChart(sheet, drawing, "Used Cooking Oil Collected (kg)", 1, lastDataRow, 0);
            addBarChart(sheet, drawing, "Reward Points Distributed", 2, lastDataRow, 17);

            try (FileOutputStream out = new FileOutputStream(file)) {
                workbook.write(out);
            }
        }
    }

    private void writeTable(XSSFWorkbook workbook, XSSFSheet sheet, List<MonthlySummary> summaries) {
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle bold = workbook.createCellStyle();
        bold.setFont(boldFont);

        Row title = sheet.createRow(0);
        title.createCell(0).setCellValue("reOILcycle Recycling Report");
        title.getCell(0).setCellStyle(bold);

        String[] headers = {"Month", "Oil collected (kg)", "Points distributed"};
        Row header = sheet.createRow(HEADER_ROW);
        for (int i = 0; i < headers.length; i++) {
            header.createCell(i).setCellValue(headers[i]);
            header.getCell(i).setCellStyle(bold);
            sheet.setColumnWidth(i, 20 * 256);
        }

        BigDecimal totalKg = BigDecimal.ZERO;
        int totalPoints = 0;
        int rowIndex = FIRST_DATA_ROW;
        for (MonthlySummary summary : summaries) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(summary.getMonth());
            row.createCell(1).setCellValue(summary.getTotalKg().doubleValue());
            row.createCell(2).setCellValue(summary.getTotalPoints());
            totalKg = totalKg.add(summary.getTotalKg());
            totalPoints += summary.getTotalPoints();
        }

        Row total = sheet.createRow(rowIndex);
        total.createCell(0).setCellValue("Total");
        total.createCell(1).setCellValue(totalKg.doubleValue());
        total.createCell(2).setCellValue(totalPoints);
        for (int i = 0; i < headers.length; i++) {
            total.getCell(i).setCellStyle(bold);
        }
    }

    private void addBarChart(XSSFSheet sheet, XSSFDrawing drawing, String title,
                             int valueColumn, int lastDataRow, int topRow) {
        XSSFClientAnchor anchor = drawing.createAnchor(0, 0, 0, 0, 4, topRow, 12, topRow + 16);
        XSSFChart chart = drawing.createChart(anchor);
        chart.setTitleText(title);
        chart.setTitleOverlay(false);

        XDDFCategoryAxis monthAxis = chart.createCategoryAxis(AxisPosition.BOTTOM);
        XDDFValueAxis valueAxis = chart.createValueAxis(AxisPosition.LEFT);
        monthAxis.setVisible(true);
        valueAxis.setVisible(true);
        valueAxis.setCrosses(AxisCrosses.AUTO_ZERO);
        valueAxis.setCrossBetween(AxisCrossBetween.BETWEEN);
        valueAxis.setMinimum(0);

        XDDFBarChartData data =
                (XDDFBarChartData) chart.createData(ChartTypes.BAR, monthAxis, valueAxis);
        data.setBarDirection(BarDirection.COL);
        data.setVaryColors(false);
        data.addSeries(
                XDDFDataSourcesFactory.fromStringCellRange(sheet,
                        new CellRangeAddress(FIRST_DATA_ROW, lastDataRow, 0, 0)),
                XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                        new CellRangeAddress(FIRST_DATA_ROW, lastDataRow, valueColumn, valueColumn)))
                .setTitle(title, null);
        chart.plot(data);
    }
}
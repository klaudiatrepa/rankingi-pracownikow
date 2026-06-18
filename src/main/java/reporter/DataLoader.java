package reporter;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    public List<File> findXlsFiles(File directory) {
        List<File> result = new ArrayList<>();
        File[] contents = directory.listFiles();
        if (contents == null) return result;

        for (File file : contents) {
            if (file.isDirectory()) {
                result.addAll(findXlsFiles(file));
            } else if (file.getName().toLowerCase().endsWith(".xls")) {
                result.add(file);
            }
        }
        return result;
    }

    public RankingData loadData(List<File> files) {
        RankingData data = new RankingData();
        for (File file : files) {
            loadFile(file, data);
        }
        return data;
    }

    private void loadFile(File file, RankingData data) {
        String employee = file.getName().replace(".xls", "").replace("_", " ");

        try {
            FileInputStream fis = new FileInputStream(file);
            Workbook workbook = new HSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell dateCell = row.getCell(0);
                Cell hoursCell = row.getCell(2);

                if (dateCell == null || hoursCell == null) continue;

                if (dateCell.getCellType() != CellType.NUMERIC) continue;
                LocalDate date = dateCell.getLocalDateTimeCellValue().toLocalDate();

                if (hoursCell.getCellType() != CellType.NUMERIC) continue;
                double hours = hoursCell.getNumericCellValue();

                String monthKey = String.format("%04d-%02d", date.getYear(), date.getMonthValue());
                String dayKey = date.format(DateTimeFormatter.ISO_LOCAL_DATE);

                data.addHours(employee, monthKey, dayKey, hours);
            }
        } catch (Exception e) {
            System.out.println("Błąd przy czytaniu pliku " + file.getName() + ": " + e.getMessage());
        }
    }
}

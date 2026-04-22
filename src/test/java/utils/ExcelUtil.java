package utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.testng.annotations.DataProvider;

public class ExcelUtil {

    static String path = System.getProperty("user.dir")
            + "/src/test/resources/testdata/data.xlsx";

    // =========================
    // METHOD 1: Cucumber usage
    // =========================
    public static String getData(int row, int col) {
        try {
            FileInputStream fis = new FileInputStream(path);
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(0);

            XSSFRow r = sheet.getRow(row);
            if (r == null) return "";

            XSSFCell c = r.getCell(col);
            if (c == null) return "";

            String value = c.toString().trim();

            wb.close();
            fis.close();

            return value;

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    // =========================
    // METHOD 2: TestNG DataProvider (FIXED)
    // =========================
    @DataProvider(name = "excelData")
    public static Object[][] getExcelData() {

        List<Object[]> dataList = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(path);
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(0);

            int rows = sheet.getPhysicalNumberOfRows();

            for (int i = 1; i < rows; i++) { // skip header

                XSSFRow row = sheet.getRow(i);
                if (row == null) continue;

                String url = (row.getCell(0) == null) ? "" : row.getCell(0).toString().trim();
                String expected = (row.getCell(1) == null) ? "" : row.getCell(1).toString().trim();

                // 🔥 REMOVE EMPTY ROWS (MAIN FIX)
                if (url.isEmpty() || expected.isEmpty()) {
                    continue;
                }

                dataList.add(new Object[]{url, expected});
            }

            wb.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔥 SAFE ARRAY CREATION
        Object[][] data = new Object[dataList.size()][2];

        for (int i = 0; i < dataList.size(); i++) {
            data[i] = dataList.get(i);
        }

        return data;
    }
}
//package zifautomation.Opps;
//
//import org.apache.poi.hssf.model.Workbook;
//import org.apache.poi.sl.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.testng.annotations.BeforeMethod;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.io.IOException;
//
//public class writeexcel {
//   public static void main(String args[])throws IOException {
//
//
//        String path = "resources/Datatables/Prediction_Data.xlsx";
//
//        FileInputStream fis = new FileInputStream(path);
//
//        XSSFWorkbook workbook = new XSSFWorkbook(fis);
//
//        XSSFSheet sheet = workbook.getSheetAt(0);
//
//        Row row = sheet.createRow(20);
//
//        Cell cell = row.createCell(2);
//
//        cell.setCellValue("Written Status");
//
//        FileOutputStream fos = new FileOutputStream(path);
//
//        workbook.write(fos);
//
//        fos.close();
//
//    }}
//

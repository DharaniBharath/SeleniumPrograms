import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadingData {


    public static void main(String[] args) throws IOException {
         String excelpath= System.getProperty("user.dir")+"\\Files\\employees.xlsx";
         File excelfile=new File(excelpath);
        FileInputStream fis=new FileInputStream(excelfile);

        XSSFWorkbook workbook=new XSSFWorkbook(fis);
        XSSFSheet sheet=workbook.getSheet("one");

        int rows=sheet.getLastRowNum();
        int cols=sheet.getRow(1).getLastCellNum();
        System.out.println("last row number is"+ rows);
        for (int r=0;r<=rows;r++)
    {
        XSSFRow row=sheet.getRow(r);

        for (int c=0;c<cols;c++)
        {
           XSSFCell cell= row.getCell(c);
           CellType celltype=cell.getCellType();

           switch (celltype){
               case STRING -> System.out.print(cell.getStringCellValue());
               case NUMERIC -> System.out.print(cell.getNumericCellValue());
               case BOOLEAN -> System.out.print(cell.getBooleanCellValue());
               case FORMULA -> System.out.print(cell.getCellFormula());
               case BLANK -> System.out.print("Blank cell");
               case ERROR -> System.out.print("Error cell: " + cell.getErrorCellValue());
               default -> System.out.print("Unknown cell type");
           }
            System.out.print(" ");
        }

        System.out.println();


    }
workbook.close();
    }

}

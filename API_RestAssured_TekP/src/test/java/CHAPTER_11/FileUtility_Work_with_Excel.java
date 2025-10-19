package CHAPTER_11;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility_Work_with_Excel 
{
	public String getDataFromExcel(String SheetName,int row,int cell) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./testData/testDataAPI_DDT.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		String data = book.getSheet(SheetName).getRow(row).getCell(cell).getStringCellValue();
		book.close();
		return data;
	}
	public int getRowCountFromExcel(String SheetName) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./testData/testDataAPI_DDT.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		int roeCount = book.getSheet(SheetName).getLastRowNum();
		book.close();
		return roeCount;
	}
	

	

}

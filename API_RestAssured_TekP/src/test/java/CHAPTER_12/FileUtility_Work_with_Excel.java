package CHAPTER_12;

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
		FileInputStream fis=new FileInputStream(Driver.path);
		Workbook book = WorkbookFactory.create(fis);
		String data = book.getSheet(SheetName).getRow(row).getCell(cell).getStringCellValue();
		book.close();
		return data;
	}
	public void setDatainExcel(String SheetName,int row,int cell,String data) throws Throwable
	{
		FileInputStream fis=new FileInputStream(Driver.path);
		Workbook book = WorkbookFactory.create(fis);
		Cell cell1 = book.getSheet(SheetName).getRow(row).createCell(cell);
		cell1.setCellType(CellType.STRING);
		cell1.setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./TestData/testdata2.xlsx");
		book.write(fos);
		book.close();
	}
	public int getRowCountFromExcel(String SheetName) throws Throwable
	{
		FileInputStream fis=new FileInputStream(Driver.path);
		Workbook book = WorkbookFactory.create(fis);
		int roeCount = book.getSheet(SheetName).getLastRowNum();
		book.close();
		return roeCount;
	}
	
	public int getcellCountFromExcel(String SheetName,int row) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./TestData/testdata2.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		int cellCount = book.getSheet(SheetName).getRow(row).getLastCellNum();
		book.close();
		return cellCount;
	}
	

}

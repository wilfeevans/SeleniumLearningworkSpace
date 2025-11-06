package Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReading {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis= new FileInputStream("C://Users/wilfr/OneDrive/Documents/Login.xlsx");
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		XSSFSheet sheet= workbook.getSheet("login");
		
		int rowcount= sheet.getLastRowNum();
		int columncount= sheet.getRow(0).getLastCellNum();
		
		System.out.println("Row Count:"+rowcount);
		System.out.println("Column Count:" +columncount);
		
		for(int i=1; i<=rowcount; i++)
		{
			    XSSFRow row=sheet.getRow(i);
			
			for(int j=0; j<columncount; j++)
			{
				XSSFCell column=  row.getCell(j);
				
				switch(column.getCellType())
				{
				case STRING:
				{
					System.out.println(column.getStringCellValue());
					break;
				}
				case NUMERIC:
				{
					System.out.println(column.getNumericCellValue());
					break;
				}
				case BOOLEAN:
				{
					System.out.println(column.getBooleanCellValue());
					break;
				}
				
				default:
					System.out.println("This Cell Type is not mentioned");
					break;
				}
								
			}
		}
		
		
		
		
		
		
	}
	
}

package Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = new FileInputStream("C://Users/wilfr/OneDrive/Documents/Login.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("login");
		
		int rowcount = sheet.getLastRowNum();
		int columncount = sheet.getRow(0).getLastCellNum();
		
		System.out.println("RowCount:" +rowcount);
		System.out.println("columnCount:" +columncount );
		
		for(int i=1 ; i<=rowcount; i++)
		{
			    XSSFRow row = sheet.getRow(i);
			for(int j=0; j<columncount; j++)
			{
				     XSSFCell column= row.getCell(j);
				      
				     CellType value= column.getCellType();
				      
				      switch(value)
				      {
				      case STRING:
				    	       System.out.println(column.getStringCellValue());
				    	       break;
				    	       
				      case NUMERIC:
			    	           System.out.println(column.getNumericCellValue());
			    	           break;
			    	      
				      case BOOLEAN:
		    	           		System.out.println(column.getBooleanCellValue());
		    	           		break;
		    	           
				       default:
				    	        System.out.println("No Cell Type Value");
				    	        break;
				    	   }
				      
				      
			}
			
			
			System.out.println();
			
			
		}
		
		
		
		
		
		
	}

}

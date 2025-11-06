package Excel;

import java.io.FileOutputStream;
import java.io.IOException;

import javax.print.DocFlavor.STRING;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriting
{
	
	public static void main(String[] args) throws IOException
	{
		XSSFWorkbook workbook= new XSSFWorkbook();
		XSSFSheet sheet =  workbook.createSheet("login");
		
		Object[][] emp= {
				
				{"EmpName","EmpAge","EmpSalary"},
				{"Wilfred","34", "2333000000"},
				{"Lee","23","34444444444"},
				{"Ken","24","23455667777"}
				
		};
		
		for(int i=0; i<emp.length; i++)
		{
			   XSSFRow row = sheet.createRow(i);
			      
			for(int j=0; j<emp[i].length; j++)
			{
				XSSFCell column= row.createCell(j);
		
				Object value= emp[i][j];
				
				if(value instanceof String)
				{
				    column.setCellValue((String) value);	
				}
				
				else if(value instanceof Integer)
				{
				    column.setCellValue((Integer) value);	
				}
				
				else if(value instanceof Boolean)
				{
				    column.setCellValue((Boolean) value);	
				}
					
			}
		}
		
		FileOutputStream fos= new FileOutputStream("./src/test/resources/TestData123.xlsx");
		workbook.write(fos);
		System.out.println("Excel File Created Successfully");
		
	}

}

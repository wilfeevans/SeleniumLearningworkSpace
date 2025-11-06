package Excel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {

	public static void main(String[] args) throws IOException 
	{
	
		XSSFWorkbook workbook= new XSSFWorkbook();
		XSSFSheet sheet =  workbook.createSheet("login");
		
		Object[][] emp = {
				{"Emp_Name","Emp_Age","Emp_Salary"},	
				{"Wilfred", 34, 2999999},
				{"Joe", 45, 63737377}		
		};
		
		for(int i= 0; i<emp.length; i++)
		{
			    XSSFRow row = sheet.createRow(i);
			      
			for(int j=0; j<emp[0].length; j++)
			{
		     	XSSFCell cell = row.createCell(j);
				
		     	Object value = emp[i][j];
			    
		     	if( value instanceof String)
		     	{
		     		cell.setCellValue((String)value);
		     	}
		     	
		     	else if( value instanceof Integer)
		     	{
		     		cell.setCellValue((Integer)value);
		     	}
		     	
		     	else if( value instanceof Boolean)
		     	{
		     		cell.setCellValue((Boolean)value);
		     	}
		     	
		     	
				
				
			}
		}
		
		FileOutputStream fos = new FileOutputStream("./src/test/resources/TestData77.xlsx");
		workbook.write(fos);
		workbook.close();
		System.out.println("Workbook Created Successfully");
		
		
		

	}

}

package Excel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWrite {

	public static void main(String[] args) throws IOException 
	{
	
		XSSFWorkbook workbook =  new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Login");
		
		Object[][] emp= {
				{"EmployeeName","Emp_Age","Emp_Salary"},
				{"Wilfred",34,345555},
				{"Aayush",23, 545454545},
				{"Maria",25,54545445}
		};
		
		
		for(int i=0; i<emp.length; i++)
		{
			XSSFRow row= sheet.createRow(i);
			
			for(int j=0; j<emp[i].length; j++)
			{
			   XSSFCell cell = row.createCell(j);
			        
			       Object value = emp[i][j];
			   
			    if(value instanceof String)
			    {
			    	     cell.setCellValue((String) value);
			    }
			   
			    else if(value instanceof Integer)
			    {
		    	     cell.setCellValue((Integer) value);
			    }
		    	     
		    	     else if(value instanceof Boolean)
			    {
			    	     cell.setCellValue((Boolean) value);
			    }
			   
		    }
		   
			}
		
		
		FileOutputStream fos= new FileOutputStream("./src/test/resources/TestData.xlsx");
		workbook.write(fos);
		workbook.close();
		
		System.out.println("Excel Created Successfully");
		
		
		
		
		

	}

}

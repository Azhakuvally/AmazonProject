package UtilityPackage;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.testng.annotations.DataProvider;

public class DDT 
{
	
	@DataProvider
	public Object[][] Data() throws EncryptedDocumentException, IOException

	{
		Object[][] data = new Object[1][2];

		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Amazon_Credentials.xlsx");

		Workbook WB = WorkbookFactory.create(F1);
		
		

		String username = NumberToTextConverter
				.toText((WB.getSheet("Sheet1").getRow(0).getCell(0).getNumericCellValue()));

		String password = WB.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();

		data[0][0] = username;

		data[0][1] = password;
		
		
		return data;

	}

}

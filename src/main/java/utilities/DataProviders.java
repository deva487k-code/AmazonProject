package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException {

	    String path = ".\\test-Data\\Book5.xlsx";
	    ExcelUtility excel = new ExcelUtility(path);

	    int rows = excel.getRowCount("Sheet1");
	    int cols = excel.getCellCount("Sheet1", 1);

	    String data[][] = new String[rows][cols];

	    for (int i = 1; i <= rows; i++) {
	        for (int j = 0; j < cols; j++) {
	            data[i - 1][j] = excel.getCellData("Sheet1", i, j);
	        }
	    }
	    return data;
	}
}

package com.browserStack.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConfigReader {
	
private static String configFilePath=".\\src\\test\\resources\\config.properties";
private static String excelPath=".\\src\\test\\resources\\BrowserStackTestdata.xlsx";
	static Properties prop=null;
	static FileInputStream fis=null;
	static HashMap map;
	static XSSFWorkbook workbook=null;
	static XSSFSheet sheet=null;
	static XSSFRow row=null;
	static XSSFCell cell=null;
	
	public static HashMap<String,String> ConfigFileReader() {
		map=new HashMap<String,String>();
		prop=new Properties();
		try {
			fis=new FileInputStream(configFilePath);
			prop.load(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	  map.put("browserType",prop.getProperty("browserType"));
		map.put("applicationUrl", prop.getProperty("applicationUrl"));
		map.put("singlevendor", prop.getProperty("singleVendor"));
		map.put("multivendor", prop.getProperty("multiVendor"));
		map.put("checkoutpageTitle", prop.getProperty("checkoutpageTitle"));
		return map;	
	}
	
	public static String getConfigValue(String key) {
		return ConfigFileReader().get(key);
	}
	
	
	public static XSSFSheet getExcelSheet(String sheetName) {
		try {
			fis=new FileInputStream(excelPath);
			workbook=new XSSFWorkbook(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(workbook!=null) {
		sheet=workbook.getSheet(sheetName);
		
		if(sheet!=null) {
			return sheet;
		}
		else {
			throw new NullPointerException(sheetName+" SheetName not Exist....");
		}
		}
		else {
			throw new NullPointerException("Workbook Not Exist...");
		}
		
	}
	
	public static void closeWorkBook() {
		try {
			workbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	//excel method returns the entire data in multi dimensional array..
	public static Object[][] getExcelTestData(String sheetName) {
		//System.out.println("Started Reading Excel Data...");
		int rowno=getExcelSheet(sheetName).getPhysicalNumberOfRows();
		int columnno=getExcelSheet(sheetName).getRow(0).getLastCellNum();
		System.out.println(rowno + " "+columnno);
		
		String[][] excelData=new String[rowno-1][columnno];
		
		DataFormatter data=new DataFormatter();
		if(rowno!=0 && columnno!=0) {
			for(int rows=1;rows<rowno;rows++) {
				row=getExcelSheet(sheetName).getRow(rows);
				if(row!=null){
				for(int col=0;col<columnno;col++) {
					cell=row.getCell(col);
					//System.out.println(row + "- "+cell);
					if(cell!=null && cell.getCellType()!=CellType.BLANK) {
//					if(DateUtil.isCellDateFormatted(cell)) {
//						Date date=cell.getDateCellValue();
//						SimpleDateFormat dtformat=new SimpleDateFormat("dd/mm/yyyy");
//						excelData[rows-1][col]=dtformat.format(date);
//						//System.out.println(excelData[rows][col]);
//					}
//					else {//}
					//System.out.println("Reading data using dataformatr....");
					excelData[rows-1][col]=data.formatCellValue(cell);
					//System.out.println(excelData[rows-1][col]);
					
					}
					else {
						excelData[rows-1][col]=null;
						//System.out.println("Readed Null Values as well");
					}
				}
				}
			}
			closeWorkBook();
			return excelData;
		}
		else {
			System.out.println("Excel Sheet has no data....");
			closeWorkBook();
			return null;
		}
		
	}
	
	public static int getRowNumber(String sheet) {
		return getExcelSheet(sheet).getPhysicalNumberOfRows();
	}
	
	public static int getColumnNumber(String sheet) {
		return getExcelSheet(sheet).getRow(0).getLastCellNum();
	}
	
	//method find the excel row index
	public static int findCellByValue(String sheet,String value) {
		int rowno=getRowNumber(sheet);
		int columnno=getColumnNumber(sheet);
		DataFormatter dataFormat=new DataFormatter();
		boolean flag=false;
		int rowindex=0;
		
		if(rowno!=0 && columnno!=0) {
			for(Row rows:getExcelSheet(sheet)) {
				for(Cell cell:rows) {
					if(dataFormat.formatCellValue(cell).equals(value)) {
						rowindex=rows.getRowNum();
						flag=true;
						break;
					}
				}
				if(flag) {
					break;
				}
			}
		}
		closeWorkBook();
		return rowindex;
	}
	
	//method returns the particula row data
	public static Object[][] getCellValueBasedonRowIndex(String sheet,int index) {
		int colno=getColumnNumber(sheet);
		DataFormatter dataFormat=new DataFormatter();
		boolean flag=false;
		Object[][] data=new Object[1][colno];
		Object[][] noData= {};
		for(int col=0;col<colno;col++) {
			if(getExcelSheet(sheet).getRow(index).getCell(col)!=null && getExcelSheet(sheet).getRow(index).getCell(col).getCellType()!=CellType.BLANK) {
				data[0][col]=dataFormat.formatCellValue(getExcelSheet(sheet).getRow(index).getCell(col));
				flag=true;
			}
			
		}
		
		if(flag) {
			closeWorkBook();
			return data;
		}
		else {
			closeWorkBook();
			return noData;
		}
	}
	
}

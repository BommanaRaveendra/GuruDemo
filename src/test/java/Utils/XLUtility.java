package Utils;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;

public class XLUtility {
	String path;
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;

	public XLUtility(String path) {
		this.path = path;
	}

	// to get total row count
	public  int getRowCount(String path, String sheetname) throws IOException {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		int rowcount = ws.getLastRowNum();
		wb.close();
		fi.close();
		return rowcount;
	}


	// to get total cell count
	public  int getCellCount(String path, String sheetname, int rownum) throws IOException {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row = ws.getRow(rownum);
		int cellcount = row.getLastCellNum();
		wb.close();
		fi.close();
		return cellcount;
	}


	// to get specific cell value
	public  String getCellData(String path, String sheetname, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		
		DataFormatter formatter = new DataFormatter();
		String data;
		try {
			//data-cell.toString();			
			data = formatter.formatCellValue(cell);  //Returns the formatted value of a cell as a String
		} catch (Exception e) {
			data = "";

		}
		wb.close();
		fi.close();
		return data;

	}


	// to set specific cell value
	public  void setCellData(String path, String sheetname, int rownum, int colnum, String data) throws Exception {

		File xlfile = new File(path);
		if(!xlfile.exists()) {           //  if file not exists then new file will be created
			wb = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			wb.write(fo);
		}	
		fi = new FileInputStream(path);		
		wb = new XSSFWorkbook(fi);
		
		if(wb.getSheetIndex(sheetname)==-1)// if sheet not exists then new sheet will be created
			wb.createSheet(sheetname);
		ws = wb.getSheet(sheetname);
		
		if(ws.getRow(rownum)==null)   // if row not exists then new row is created
		ws.createRow(rownum);
		row = ws.getRow(rownum);
		
		cell = row.createCell(colnum);
		cell.setCellValue(data);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}

	// to fill green colour in specific cell
	public static void fillGreenColor(String path, String sheetname, int rownum, int colnum) throws Exception {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(path);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();

	}


	// to fill red colour in specific cell
	public static void fillRedColor(String path, String sheetname, int rownum, int colnum) throws Exception {
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(sheetname);
		row = ws.getRow(rownum);
		cell = row.getCell(colnum);
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();

	}


}






















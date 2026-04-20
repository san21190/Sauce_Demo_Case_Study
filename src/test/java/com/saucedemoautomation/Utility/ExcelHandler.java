package com.saucedemoautomation.Utility;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

public class ExcelHandler 
{
	public static Map<String,String> getTestDataInMap(String testDataFile,String sheetName,String testCaseId) throws Exception
	{
		Map<String,String> TestDataInMap=new TreeMap<String,String>();		
		String query=null;
		query=String.format("SELECT * FROM %s WHERE Run='Yes' and TestCaseId='%s'",
		sheetName,testCaseId);
		Fillo fillo=new Fillo();
		Connection conn=null;
		Recordset recordset=null;
		try
		{
			conn=fillo.getConnection(testDataFile);
			recordset=conn.executeQuery(query);
			//recordset=((com.codoid.products.fillo.Connection) conn).executeQuery(query);
			while(recordset.next())
			{
				for(String field:recordset.getFieldNames())
				{
					TestDataInMap.put(field, recordset.getField(field));
				}
			}
		}
		catch(FilloException e)
		{
			e.printStackTrace();
			throw new Exception("Test data cannot find . . .");			
		}
		conn.close();
		return TestDataInMap;		
	}
	
	public static void UpdateTestResultsToExcel(String testDataFilePath,String sheetName,String tcStatus,String testCaseId) {
		Connection conn = null;
		Fillo fillo = new Fillo();
		try {
			conn = fillo.getConnection(testDataFilePath);
			String query = String.format("UPDATE %s SET TestCaseStatus='%s' where TestCaseID='%s'", sheetName, tcStatus, testCaseId);
			conn.executeUpdate(query);
		} catch (FilloException e) {
			e.printStackTrace();
		}
	}

		//csv convertor
		public void convert() throws Exception {

		ArrayList arList = null;
		ArrayList al = null;
		String fName = System.getProperty("user.dir")+"\\resources\\Datatables\\Downloads\\Cases-Suppression.csv";
		//String fName = fName1.replaceAll("-","").trim();
		String thisLine;
		int count = 0;
		FileInputStream fis = new FileInputStream(fName);
		DataInputStream myInput = new DataInputStream(fis);
		int i = 0;
		arList = new ArrayList();
		while ((thisLine = myInput.readLine()) != null) {
			al = new ArrayList();
			String strar[] = thisLine.split(",");
			for (int j = 0; j < strar.length; j++) {
				al.add(strar[j]);
			}
			arList.add(al);
			System.out.println();
			i++;
		}

		try {
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFSheet sheet = hwb.createSheet("new sheet");
			for (int k = 0; k < arList.size(); k++) {
				ArrayList ardata = (ArrayList) arList.get(k);
				HSSFRow row = sheet.createRow((short) 0 + k);
				for (int p = 0; p < ardata.size(); p++) {
				HSSFCell cell = row.createCell((short) p);
				String data = ardata.get(p).toString();
				if (data.startsWith("=")) {
					cell.setCellType(CellType.STRING);
					data = data.replaceAll("\"", "");
					data = data.replaceAll("=", "");
					cell.setCellValue(data);
				} else if (data.startsWith("\"")) {
					data = data.replaceAll("\"", "");
					cell.setCellType(CellType.STRING);
					cell.setCellValue(data);
				} else {
					data = data.replaceAll("\"", "");
					cell.setCellType(CellType.NUMERIC);
					cell.setCellValue(data);
				}
					//*/
					//   cell.setCellValue(ardata.get(p).toString());
				}
				System.out.println();
			}

			FileOutputStream fileOut = new FileOutputStream(System.getProperty("user.dir")+"\\resources\\Datatables\\Downloads\\Cases.xls");
			hwb.write(fileOut);
			fileOut.close();
			System.out.println("Your excel file has been generated");
		} catch (Exception ex) {
			ex.printStackTrace();
		} //main method ends
	}

	}

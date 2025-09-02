package com.displaybookselves.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	private static final Logger logger = LogManager.getLogger(ExcelUtil.class);

	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;

	public static void createSheet(String sheetName) {

		File file = new File(ConfigReader.getExcelWritePath());

		try {
			if (file.exists()) {
				FileInputStream fis = new FileInputStream(file);
				workbook = new XSSFWorkbook(fis);
				fis.close();
			} else {
				workbook = new XSSFWorkbook();
			}

			// Check if sheet already exists
			XSSFSheet existingSheet = workbook.getSheet(sheetName);
			if (existingSheet != null) {
				int index = workbook.getSheetIndex(existingSheet);
				workbook.removeSheetAt(index);
			}

			// Create new sheet
			sheet = workbook.createSheet(sheetName);

		} catch (IOException e) {
			logger.error("Error loading or creating workbook: {}", e.getMessage(), e);
		}
	}

	public static void saveToFile(String filePath) {
		try (FileOutputStream fos = new FileOutputStream(filePath)) {
			workbook.write(fos);
			workbook.close();
			logger.info("Excel file successfully written to: {}", filePath);
		} catch (IOException e) {
			logger.error("Error writing Excel file: {}", e.getMessage(), e);
		}
	}

	public static void readSheet(String sheetName) {
		String filePath = ConfigReader.getExcelReaderPath();
		File file = new File(filePath);

		if (!file.exists()) {
			logger.warn("Excel file not found at path: {}", filePath);
			return;
		}

		try (FileInputStream fis = new FileInputStream(file)) {
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				logger.warn("Sheet '{}' not found in workbook.", sheetName);
				return;
			}

			int rowCount = sheet.getPhysicalNumberOfRows();
			for (int i = 0; i < rowCount; i++) {
				StringBuilder rowData = new StringBuilder();
				int cellCount = sheet.getRow(i).getPhysicalNumberOfCells();

				for (int j = 0; j < cellCount; j++) {
					switch (sheet.getRow(i).getCell(j).getCellType()) {
					case STRING:
						rowData.append(sheet.getRow(i).getCell(j).getStringCellValue());
						break;
					case NUMERIC:
						rowData.append(sheet.getRow(i).getCell(j).getNumericCellValue());
						break;
					case BOOLEAN:
						rowData.append(sheet.getRow(i).getCell(j).getBooleanCellValue());
						break;
					case FORMULA:
						rowData.append(sheet.getRow(i).getCell(j).getCellFormula());
						break;
					default:
						rowData.append(" ");
					}
					rowData.append(" | ");
				}

				logger.info("Row {}: {}", i, rowData.toString());
			}

			workbook.close();
		} catch (IOException e) {
			logger.error("Error reading Excel file: {}", e.getMessage(), e);
		}
	}
	
}
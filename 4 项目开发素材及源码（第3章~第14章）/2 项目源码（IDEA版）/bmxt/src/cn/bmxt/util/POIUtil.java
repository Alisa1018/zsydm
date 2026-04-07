package cn.bmxt.util;

import cn.bmxt.entity.common.Entity;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.util.HashMap;
import java.util.Map;


public class POIUtil {

    public static <T extends Entity> String importDataFromXLSX(String importXLSXFile, Class<T> entityClass) {
        String result = "";
        File xlsxFile = null;
        try {
            xlsxFile = new File(importXLSXFile);
            XSSFWorkbook workbook = new XSSFWorkbook(xlsxFile);
            XSSFSheet sheet = workbook.getSheetAt(0);
            XSSFRow rowTwo = sheet.getRow(1);
            if (rowTwo == null) {
                result = "* 提示：数据表头格式不正确！";
            } else {
                int cols = rowTwo.getPhysicalNumberOfCells();
                boolean hasNextRow = true;
                Map<String, Object> paras = new HashMap<>();
                for (int i = 2; hasNextRow; i++) {
                    XSSFRow dataRow = sheet.getRow(i);
                    if (dataRow == null) {
                        hasNextRow = false;
                    } else {
                        paras.clear();
                        for (int j = 0; j<cols; j++){
                            XSSFCell cell = dataRow.getCell(j);
                            paras.put(rowTwo.getCell(j).getStringCellValue().trim(), cell.getStringCellValue().trim());
                        }
                        DbUtil.insertEntity(entityClass, paras);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            result = "* 提示：数据导入失败！";
        }
        return result;
    }
}

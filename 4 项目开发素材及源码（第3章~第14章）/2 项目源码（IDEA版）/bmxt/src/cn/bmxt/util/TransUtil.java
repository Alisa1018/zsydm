package cn.bmxt.util;

import cn.bmxt.entity.common.Entity;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class TransUtil {

    public static String getString(String param, HttpServletRequest req) {
        String result = req.getParameter(param);
        return result == null ? "" : result.trim();
    }

    public static long getLong(String param, long defaultValue, HttpServletRequest req) {
        long result = defaultValue;
        try {
            result = Long.parseLong(getString(param, req));
        } catch (NumberFormatException e) {
        }
        return result;
    }

    public static long getLong(String param, HttpServletRequest req) {
        return getLong(param, 0, req);
    }

    public static int getInt(String param, int defaultValue, HttpServletRequest req) {
        int result = defaultValue;
        try {
            result = Integer.parseInt(getString(param, req));
        } catch (NumberFormatException e) {
        }
        return result;
    }

    public static int getInt(String param, HttpServletRequest req) {
        return getInt(param, 0, req);
    }


    public static Map<String, String> getParameterMap(HttpServletRequest req) {
        Map<String, String[]> requestParameterMap = req.getParameterMap();
        Map<String, String> parameterMap = new HashMap<>();
        for (Map.Entry<String, String[]> entry : requestParameterMap.entrySet()) {
            if (entry.getValue().length == 1) {
                parameterMap.put(entry.getKey(), entry.getValue()[0].trim());
            } else {
                parameterMap.put(entry.getKey(), StringUtils.join(entry.getValue(), ";"));
            }
        }
        return parameterMap;
    }

    public static <T extends Entity> Map<String, Object> getEntityFieldMap(Class<T> type, Map<String, String> parameterMap) {
        Map<String, Object> entityFieldMap = new HashMap<String, Object>();
        Field[] fields = type.getDeclaredFields();
        String[] fieldNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            fieldNames[i] = fields[i].getName();
        }
        for (Map.Entry<String, String> entry : parameterMap.entrySet()) {
            if (ArrayUtils.contains(fieldNames, entry.getKey())) {
                entityFieldMap.put(entry.getKey(), entry.getValue());
            }
        }
        return entityFieldMap;
    }

    public static <T extends Entity> Map<String, Object> getEntityFieldMap(Class<T> type, HttpServletRequest req) {
        return getEntityFieldMap(type, getParameterMap(req));
    }

    public static void forward(String uri, HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher(uri).forward(req, resp);
    }

    public static void redirect(String uri, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + uri);
    }

    public static String getFileName(String param, HttpServletRequest req) throws IOException, ServletException {
        // 获取请求的请求体，消息头部分，对应content-disposition参数，其中包含对上传的文件的描述信息
        String fileInfo = req.getPart(param).getHeader("content-disposition");
        return StringUtils.substringBetween(fileInfo, "filename=\"", "\"");
    }

    public static String getFileExt(String fileName) {
        return StringUtils.substringAfterLast(fileName, ".");
    }

    public static String getFileExt(String param, HttpServletRequest req) throws IOException, ServletException {
        return getFileExt(getFileName(param, req));
    }

    public static String getRealPath(String relativePath, HttpServletRequest req) {
        return req.getServletContext().getRealPath(relativePath);
    }

    public static void saveFile(String param, String relativePath, String savedFileName, HttpServletRequest req) throws IOException, ServletException {
        File folder = new File(getRealPath(relativePath, req));
        File file = new File(folder + "/" + savedFileName);
        if (!folder.exists()) {
            folder.mkdirs();
        } else if (file.exists()) {
            file.delete();
        }
        req.getPart(param).write(folder +"/" + savedFileName);
    }

    public static void saveFile(String param, String relativePath, HttpServletRequest req) throws IOException, ServletException {
        saveFile(param, relativePath, getFileName(param, req), req);
    }
}

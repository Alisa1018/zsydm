package cn.bmxt.util;

import java.security.MessageDigest;

public class EncryptUtil {

    public final static String SHA(String s) {
        MessageDigest sha = null;  // MessageDigest 类为应用程序提供信息摘要算法的功能,如 MD5 或 SHA 算法
        StringBuffer hexValue = null; // 字符串缓冲区
        try {
            sha = MessageDigest.getInstance("SHA"); // 指定要使用的算法名称，SHA算法
            byte[] md5Bytes = sha.digest(s.getBytes("UTF-8")); // 加密方法，接收任意大小的数据,输出固定长度的哈希值
            hexValue = new StringBuffer();
            for (int i = 0; i < md5Bytes.length; i++) {
                int val = ((int) md5Bytes[i]) & 0xff; // byte类型的数字要& 0xff再赋值给int类型，其本质原因就是想保持二进制补码的一致性
                if (val < 16) {
                    hexValue.append("0"); //将不足十六进制的地方补上0
                }
                hexValue.append(Integer.toHexString(val)); // 将转换后的十六进制添加到字符缓冲区
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
        return hexValue.toString(); // 将字符缓冲区转换为字符串类型
    }
}
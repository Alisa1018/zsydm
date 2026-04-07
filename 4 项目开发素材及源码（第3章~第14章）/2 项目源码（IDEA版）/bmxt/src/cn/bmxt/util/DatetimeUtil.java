package cn.bmxt.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DatetimeUtil {

    public static long nowStamp() {
        return System.currentTimeMillis() / 1000;
    }

    public static String stamp2ds(long stamp, String pattern) {
        return stamp <= 0 ? "" : (new SimpleDateFormat(pattern)).format(new Date(stamp * 1000));
    }

    public static String stamp2ds(long stamp) {
        return stamp2ds(stamp, "yyyy/MM/dd HH:mm:ss");
    }

    public static long ds2stamp(String ds, String pattern) {
        long result = 0;
        if (!"".equals(ds)) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                result = sdf.parse(ds).getTime() / 1000;
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return result;
    }
    public static long ds2stamp(String ds) {
        return ds2stamp(ds, "yyyy/MM/dd HH:mm:ss");
    }
}
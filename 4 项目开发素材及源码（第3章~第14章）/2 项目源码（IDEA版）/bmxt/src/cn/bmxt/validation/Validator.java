package cn.bmxt.validation;

import java.lang.reflect.Method;
import java.util.*;


public class Validator {
    public static List<String> parasValidate(Map<String, String> parameterMap) {
        List<String> messList = new ArrayList<>();
        for (Map.Entry<String, String> entry : parameterMap.entrySet()) {
            String key = entry.getKey();
            try {
                Method validatorMethod = FieldValidator.class.getDeclaredMethod(key, Class.forName("java.lang.String"));
                String mess = (String) validatorMethod.invoke(null, entry.getValue());
                if (!"".equals(mess)) {
                    messList.add(mess);
                }
            } catch (Exception e) {
                continue;
            }
        }
        return messList;
    }
}

package cn.bmxt.validation;

import javafx.application.Preloader;


public class FieldValidator {
    public static String admin_username(String admin_username) {
        return admin_username.matches("\\w{6,20}") ? "" : "* 提示：用户名输入错误，应为6~20位数字、字母或下划线的组合！";
    }

    public static String admin_password(String admin_password) {
        return admin_password.matches("\\w{6,20}") ? "" : "* 提示：密码输入错误，应为6~20位数字、字母或下划线的组合！";
    }

    public static String code(String code) {
        return code.matches("\\d{4}") ? "" : "* 提示：验证码输入错误，应为4位数字！";
    }

    public static String admin_name(String admin_name) {
        return (admin_name.length() < 1 || admin_name.length() > 20) ? "* 提示：姓名不正确，应为1~20位！" : "";
    }

    public static String new_password(String new_password) {
        return new_password.matches("\\w{6,20}") ? "" : "* 提示：新密码输入错误，应为6~20位数字、字母或下划线的组合！";
    }

    public static String phase_number(String phase_number) {
        return phase_number.matches("[1-6]") ? "" : "* 提示：阶段编号错误！";
    }

    public static String site_school(String site_school) {
        return (site_school.length() < 1 || site_school.length() > 100) ? "* 提示：学校名称应为1-100位！" : "";
    }

    public static String site_name(String site_name) {
        return (site_name.length() < 1 || site_name.length() > 100) ? "* 提示：站点名称应为1-100位！" : "";
    }

    public static String site_test_name(String site_test_name) {
        return (site_test_name.length() < 1 || site_test_name.length() > 100) ? "* 提示：考试名称应为1-100位！" : "";
    }

    public static String site_location(String site_location) {
        return (site_location.length() < 1 || site_location.length() > 100) ? "* 提示：地址应为1-100位！" : "";
    }

    public static String site_zip_code(String site_zip_code) {
        return site_zip_code.matches("\\d{6}") ? "" : "* 提示：邮编错误，应为6位数字！";
    }

    public static String site_contact(String site_contact) {
        return (site_contact.length() < 1 || site_contact.length() > 40) ? "* 提示：联系方式应为1-40位！" : "";
    }

    public static String site_copy(String site_copy) {
        return (site_copy.length() < 1 || site_copy.length() > 100) ? "* 提示：版权信息应为1-100位！" : "";
    }

    public static String major_name(String major_name) {
        return (major_name.length() < 1 || major_name.length() > 50) ? "* 提示：专业名称应为1-50位！" : "";
    }

    public static String major_plan_number(String major_plan_number) {
        return major_plan_number.matches("[1-9]\\d{0,3}") ? "" : "* 提示：计划招生数在1~9999之间！";
    }

    public static String course_name(String course_name) {
        return (course_name.length() < 1 || course_name.length() > 50) ? "* 提示：课程名称应为1-50位！" : "";
    }


    public static String student_username(String student_username) {
        return student_username.matches("\\w{6,20}") ? "" : "* 提示：用户名输入错误，应为6~20位数字、字母或下划线的组合！";
    }

    public static String student_password(String student_password) {
        return student_password.matches("\\w{6,20}") ? "" : "* 提示：密码输入错误，应为6~20位数字、字母或下划线的组合！";
    }

    public static String student_name(String student_name) {
        return (student_name.length() < 1 || student_name.length() > 20) ? "* 提示：姓名不正确，应为1~20位！" : "";
    }

    public static String student_sex(String student_sex) {
        return ("男".equals(student_sex) || "女".equals(student_sex)) ? "" : "* 提示：性别不正确，应为‘男’或‘女’！";
    }

    public static String student_id_code(String student_id_code) {
        return student_id_code.matches("\\d{17}[0-9xX]") ? "" : "* 提示：身份证号格式错误！";
    }


    public static String enroll_school(String enroll_school) {
        return (enroll_school.length() < 1 || enroll_school.length() > 50) ? "* 提示：毕业院校名称应为1~50位！" : "";
    }

    public static String enroll_graduate_year(String enroll_graduate_year) {
        return enroll_graduate_year.matches("\\d{4}") ? "" : "* 提示：毕业年份应为4位数字！";
    }

    public static String enroll_contact(String enroll_contact) {
        return enroll_contact.matches("\\d{11}") ? "" : "* 提示：联系电话应为11位数字！";
    }

    public static String enroll_zip_code(String enroll_zip_code) {
        return enroll_zip_code.matches("\\d{6}") ? "" : "* 提示：邮政编码应为6位数字！";
    }

    public static String enroll_address(String enroll_address) {
        return (enroll_address.length() < 1 || enroll_address.length() > 100) ? "* 提示：联系地址应为1~100位！" : "";
    }

    public static String enroll_receiver(String enroll_receiver) {
        return (enroll_receiver.length() < 1 || enroll_receiver.length() > 20) ? "* 提示：联系人应为1~20位！" : "";
    }




    public static String school_code(String school_code) {
        return school_code.matches("\\d{5}") ? "" : "* 提示：学校代码为5位数字！";
    }

    public static String year_code(String year_code) {
        return year_code.matches("\\d{2}") ? "" : "* 提示：年份代码为2位数字！";
    }

    public static String major_code(String major_code) {
        return major_code.matches("\\d{2}") ? "" : "* 提示：专业代码为2位数字！";
    }

    public static String room_start(String room_start) {
        return room_start.matches("\\d{3}") ? "" : "* 提示：起始考场编号为3位数字！";
    }

    public static String room_count(String room_count) {
        return room_count.matches("[1-9]\\d?") ? "" : "* 提示：每考场人数为1-99之间的数字！";
    }
}

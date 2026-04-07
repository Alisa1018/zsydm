-- 创建数据库表`site` --
drop table if exists `site`;
create table `site`(
    `id` int auto_increment primary key comment 'ID',
    `site_school` varchar(100) not null comment '学校名称',
    `site_name` varchar(100) not null comment '系统名称',
    `site_test_name` varchar(100) not null comment '考试名称',
    `site_location` varchar(100) not null comment '地址',
    `site_zip_code` char(6) not null comment '邮编',
    `site_contact` varchar(100) not null comment '联系方式',
    `site_copy` varchar(100) not null comment '版权备案信息'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 初始化一条站点信息数据 --
insert into `site` values (1, 'XXX大学', '2023年高职升本报名系统', '2023年高职升本专业考试','XXX市XXX路XXX号', '300000', '022-88888888', '版权所有 © 2023-2024 津ICP备XXXX号');
desc site;
select * from `site`;

-- 创建管理员用户表`admin` --
drop table if exists `admin`;
create table `admin`
(
    `id` int auto_increment primary key comment 'ID',
    `admin_username` varchar(20) not null unique comment '管理员用户名',
    `admin_name` varchar(20) not null comment '管理员姓名',
    `admin_password` varchar(50) not null comment '管理员密码',
    `admin_group` varchar(20) not null comment '用户组'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 初始化一条管理员信息 --
insert into `admin` values (1, 'sys_admin', '超管员', '000000', '系统管理员');

-- 创建阶段信息表`phase` --
drop table if exists `phase`;
create table `phase`
(
  `id` int auto_increment primary key comment 'ID',
  `phase_number` tinyint not null comment '阶段编号',
  `phase_name` varchar(20) not null comment '阶段名称',
  `phase_description` varchar(255) not null comment '阶段描述',
  `phase_is_current` tinyint comment '是否当前阶段：0-否，1-是'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 初始化系统阶段数据 --
insert into phase values(1, 1, '基础信息维护阶段', '（1）系统管理员：站点信息管理；（2）招生管理员：招考文件管理。', 1);
insert into phase values(2, 2, '开放报名阶段', '（1）考生：用户注册、在线报名、修改报名信息。', 0);
insert into phase values(3, 3, '现场确认阶段', '（1）招生管理员：现场确认；（2）尚未确认考生：用户注册、注册报名、修改报名信息。', 0);
insert into phase values(4, 4, '排考阶段', '（1）教务管理员：准考证号分配、考场安排。', 0);
insert into phase values(5, 5, '准考证打印与考试阶段', '（1）考生：准考证打印、考试签到。', 0);
insert into phase values(6, 6, '成绩及录取查询阶段', '（1）招生管理员：成绩及录取信息维护；（2）考生：成绩及录取信息查询。', 0);

-- 创建招考专业信息表`major` --
drop table if exists `major`;
create table `major`
(
    `id` int auto_increment primary key comment 'ID',
    `major_name` varchar(50) not null unique comment '专业名称',
    `major_plan_number` int not null comment '计划招生人数'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 创建考试科目表`course` --
drop table if exists `course`;
create table `course`
(
    `id` int auto_increment primary key comment 'ID',
    `course_name` varchar(50) not null comment '课程名称',
    `major_name` varchar(50) not null  comment '隶属专业',
    `course_start_timestamp` int not null comment '科目考试开始时间',
    `course_end_timestamp` int not null comment '科目考试结束时间'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 创建考生表`student` --
drop table if exists `student`;
create table `student`
(
    `id` int auto_increment primary key comment 'ID',
    `student_username` varchar(20) not null unique comment '用户名',
    `student_password` varchar(50) not null comment '密码',
    `student_name` varchar(20) not null comment '姓名',
    `student_sex` enum('男','女') not null comment '性别',
    `student_id_code` char(18) not null unique comment '身份证号',
    `student_nation` varchar(40) not null comment '民族'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;
desc student;

-- 创建报名信息表`enroll` --
drop table if exists `enroll`;
create table `enroll`
(
    `id` int auto_increment primary key comment 'ID',
    `student_username` varchar(20) not null unique comment '报考人用户名',
    `major_name` varchar(50) not null comment '报考专业',
    `enroll_school` varchar(50) not null comment '毕业院校',
    `enroll_graduate_year` char(4) not null comment '毕业年份',
    `enroll_contact` varchar(20) not null comment '联系电话',
    `enroll_zip_code` char(6) not null comment '邮政编码',
    `enroll_address` varchar(100) not null comment '邮寄地址',
    `enroll_receiver` varchar(20) not null comment '收件人',
    `enroll_photo` varchar(128) null comment '照片位置',
    `enroll_confirm` int not null default 0 comment '确认状态',
    `admin_username` varchar(20) null comment '确认管理员用户名',
    `enroll_exam_number` varchar(20) null comment '准考证号',
    `enroll_room_number` varchar(5) null comment '考场编号',
    `enroll_room_location` varchar(100) null comment '考场地点',
    `enroll_seat_number` char(2) null comment '座位号',
    `enroll_sign_timestamp` int default 0 comment '考试签到时间'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;
desc enroll;

-- 创建成绩及录取信息表`grade` --
drop table if exists `grade`;
create table `grade`
(
    `id` int auto_increment primary key comment 'ID',
    `enroll_exam_number` varchar(20) not null unique comment '准考证号',
    `student_name` varchar(20) not null comment '考生姓名',
    `major_name` varchar(50) not null comment '报考专业',
    `grade_total` int not null comment '总成绩',
    `grade_note` varchar(255) null comment '备注',
    `enroll_note` varchar(255) not null comment '录取信息'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;
desc grade;

-- 创建登录日志表 --
drop table if exists `log`;
create table `log`
(
    `id` int auto_increment primary key comment 'ID',
    `log_username` varchar(20) not null comment '用户名',
    `log_group` varchar(20) not null comment '用户组',
    `log_timestamp` int not null comment '登录时间',
    `log_ip` varchar(100) not null comment '登录IP地址'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;

-- 创建文档表 --
drop table if exists `doc`;
create table `doc`
(
    `id` int auto_increment primary key comment 'ID',
    `doc_name` varchar(255) not null unique comment '文档名称',
    `doc_uri` varchar(255) not null comment '文档路径',
    `doc_upload_timestamp` int not null comment '上传时间'
) ENGINE = InnoDB AUTO_INCREMENT = 1 DEFAULT CHARSET = utf8;


update `admin` set admin_password='c984aed014aec7623a54f0591da07a85fd4b762d' where admin_username='sys_admin';


desc grade;
select  * from enroll where enroll_confirm=1;
alter table enroll modify enroll_sign_timestamp int default 0 comment '考试签到时间';

select * from enroll;
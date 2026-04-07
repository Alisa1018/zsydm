package cn.bmxt.util;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.apache.commons.lang3.ArrayUtils;

import javax.sql.DataSource;


public class DbUtil {

	// 私有化构造方法
	// private DbUtil(){}

	private static DataSource ds; // 数据源
	static { // 加载druid数据源，项目src根目录，druid.properties配置
		try {
			Properties props = new Properties();
			InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("druid.properties");
			props.load(is);
			ds = DruidDataSourceFactory.createDataSource(props);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		Connection conn;
		try {
			conn = ds.getConnection(); // ThreadLocal中不存在连接，则从连接池中获取
		} catch (SQLException e) {
			System.out.println("数据库连接获取错误！");
			throw new RuntimeException(e);
		}
		return conn;
	}



	// 泛型方法，封装对所有表的通用的查询操作，查询一条记录，返回对应的实体类对象
	public static <T> T queryEntity(Class<T> clazz, String sql, Object... sqlParas) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]); // 注意Jdbc中的索引都是从1开始，数组的索引是从0开始
			}
			rs = ps.executeQuery();
			if (rs.next()) {
				T entity = clazz.newInstance();
				ResultSetMetaData rsMetaData = rs.getMetaData();
				int columnCount = rsMetaData.getColumnCount();
				for (int i = 0; i < columnCount; i++) {
					String columnLabel = rsMetaData.getColumnLabel(i + 1);
					Object columnValue = rs.getObject(i + 1);
					Field field = !"id".equals(columnLabel) ? clazz.getDeclaredField(columnLabel) : clazz.getSuperclass().getDeclaredField(columnLabel);
					// Field field = clazz.getDeclaredField(columnLabel);
					field.setAccessible(true);
					field.set(entity, columnValue);
				}
				return entity;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			release(conn, ps, rs);
		}
		return null;
	}

	// 封装通用的查询操作，查询一条记录，返回结果记录对应的Map
	public static Map<String, Object> queryMap(String sql, Object... sqlParas) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]); // 注意Jdbc中的索引都是从1开始，数组的索引是从0开始
			}
			rs = ps.executeQuery();
			if (rs.next()) {
				Map<String, Object> mapResult = new HashMap<>();
				ResultSetMetaData rsMetaData = rs.getMetaData();
				int columnCount = rsMetaData.getColumnCount();
				for (int i = 0; i < columnCount; i++) {
					String columnLabel = rsMetaData.getColumnLabel(i + 1);
					Object columnValue = rs.getObject(i + 1);
					mapResult.put(columnLabel, columnValue);

				}
				return mapResult;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			release(conn, ps, rs);
		}
		return null;
	}

	// 泛型方法，封装对所有表的通用的查询操作，查询多条记录，返回对应的实体类对象列表集合
	public static <T> ArrayList<T> queryEntityList(Class<T> clazz, String sql, Object... sqlParas) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]);
			}
			rs = ps.executeQuery();
			ArrayList<T> entityList = new ArrayList<T>();
			ResultSetMetaData rsMetaData = rs.getMetaData();
			int columnCount = rsMetaData.getColumnCount();
			while (rs.next()) {
				T entity = clazz.newInstance();
				for (int i = 0; i < columnCount; i++) {
					String columnLabel = rsMetaData.getColumnLabel(i + 1);
					Object columnValue = rs.getObject(i + 1);
					Field field = !"id".equals(columnLabel) ? clazz.getDeclaredField(columnLabel) : clazz.getSuperclass().getDeclaredField(columnLabel);
					// Field field = clazz.getDeclaredField(columnLabel);
					field.setAccessible(true);
					field.set(entity, columnValue);
				}
				entityList.add(entity);
			}
			return entityList;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			release(conn, ps, rs);
		}
		return null;
	}

	// 封装通用的查询操作，将查询得到的每条记录封装为一个Map，然后返回由这些Map构成的ArrayList
	public static ArrayList<Map<String, Object>> queryMapList(String sql, Object... sqlParas) {
		ArrayList<Map<String, Object>> mapResultList = new ArrayList<Map<String, Object>>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]); // 注意Jdbc中的索引都是从1开始，数组的索引是从0开始
			}
			rs = ps.executeQuery();

			while (rs.next()) {
				Map<String, Object> mapResult = new HashMap<>();
				ResultSetMetaData rsMetaData = rs.getMetaData();
				int columnCount = rsMetaData.getColumnCount();
				for (int i = 0; i < columnCount; i++) {
					String columnLabel = rsMetaData.getColumnLabel(i + 1);
					Object columnValue = rs.getObject(i + 1);
					mapResult.put(columnLabel, columnValue);
				}
				mapResultList.add(mapResult);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			release(conn, ps, rs);
		}
		return mapResultList;
	}

	// 根据sql语句执行，执行完后不关闭数据库连接
	public static int updateBySql(Connection conn, String sql, Object... sqlParas) {
		int row = 0;
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]);
			}
			row = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			release(ps);
		}
		return row;
	}

	// 根据sql语句执行，执行完后关闭数据库连接
	public static int updateBySql(String sql, Object... sqlParas) {
		int row = 0;
		Connection conn = null;
		try {
			conn = getConnection();
			row = updateBySql(conn, sql, sqlParas);
		} finally {
			release(conn);
		}
		return row;
	}

	// 根据实体类型获取对应的数据库表名
	public static String getTableName(Class<?> entityClass) {
		return entityClass.getSimpleName().toLowerCase();
	}

	// 更新实体，泛型方法更新实体，给定实体类型、要更新的记录id以及更新的字段fieldMap
	public static <T> int updateEntity(Class<T> entityClass, long id, Map<String, Object> fieldMap) {
		if (fieldMap == null || fieldMap.isEmpty()) {
			return 0;
		}
		if (fieldMap.containsKey("id")) {
			fieldMap.remove("id");
		}
		String sql = "UPDATE " + getTableName(entityClass) + " SET ";
		StringBuilder columns = new StringBuilder();
		for (String fieldName : fieldMap.keySet()) {
			columns.append(fieldName).append("=?, ");
		}
		sql += columns.substring(0, columns.lastIndexOf(", ")) + " WHERE id=?";
		ArrayList<Object> paramList = new ArrayList<Object>();
		paramList.addAll(fieldMap.values());
		paramList.add(id);
		Object[] sqlParas = paramList.toArray();
		return updateBySql(sql, sqlParas);
	}

	// 插入实体，根据提供的实体类型以及要插入的对象的域字段Map进行插入操作
	public static <T> int insertEntity(Class<T> entityClass, Map<String, Object> fieldMap) {
		if (fieldMap == null || fieldMap.isEmpty()) {
			return 0;
		}
		String sql = "INSERT INTO " + getTableName(entityClass);
		StringBuilder columns = new StringBuilder(" (");
		StringBuilder values = new StringBuilder(" (");
		for (String fieldName : fieldMap.keySet()) {
			columns.append(fieldName).append(", ");
			values.append("?, ");
		}
		columns.replace(columns.lastIndexOf(", "), columns.length(), ") ");
		values.replace(values.lastIndexOf(","), values.length(), ") ");
		sql += columns + " VALUES " + values;
		Object[] sqlParams = fieldMap.values().toArray();
		return updateBySql(sql, sqlParams);
	}

	// 泛型方法，获取给定实体类对象的fieldValueMap
	public static <T> Map<String, Object> getFieldValueMap(T entity) {
		Map<String, Object> fieldValueMap = new HashMap<String, Object>();
		// 获取当前加载的实体类中所有属性(字段)，以及父类中的属性（字段），然后合并
		Field[] fields = ArrayUtils.addAll(entity.getClass().getDeclaredFields(),entity.getClass().getSuperclass().getDeclaredFields());
		for (int i = 0; i < fields.length; i++) {
			Field f = fields[i];
			String name = f.getName(); // 属性名
			if (!"serialVersionUID".equalsIgnoreCase(name)) { // 忽略序列化版本ID号
				f.setAccessible(true);// 取消 Java语言访问检查
				try {
					Object value = f.get(entity); // 反射获取该属性的值
					fieldValueMap.put(name, value);
				} catch (IllegalArgumentException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				}
			}
		}
		return fieldValueMap;
	}

	// 插入实体，提供实体对象
	public static <T> int insertEntity(T entity) {
		return insertEntity(entity.getClass(), getFieldValueMap(entity));
	}

	// 泛型方法，执行SQL语句获取一个标量值
	//@SuppressWarnings("unchecked")
	public static <E> E queryScalar(String sql, Object... sqlParas) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			ps = conn.prepareStatement(sql);
			for (int i = 0; i < sqlParas.length; i++) {
				ps.setObject(i + 1, sqlParas[i]);
			}
			rs = ps.executeQuery();
			if (rs.next()) {
				return (E) rs.getObject(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			release(conn, ps, rs);
		}
		return null;
	}

	// 给定sql，查询结果条数
	public static long count(String sql, Object... sqlParas) {
		String countSql = "select count(*) " + sql.toLowerCase().substring(sql.indexOf(" from "));
		Long result = queryScalar(countSql, sqlParas);
		return result == null ? 0 : result;
	}

	// 查询对应实体类的总记录条数
	public static <T> long count(Class<T> entityClass) {
		Long result = queryScalar("select count(*) from " + getTableName(entityClass));
		return result == null ? 0 : result;
	}

	/**
	 * 根据id删除实体
	 *
	 * @param entityClass
	 * @param id
	 * @param <T>
	 * @return
	 */
	public static <T> int deleteEntity(Class<T> entityClass, long id) {
		String sql = "DELETE FROM " + getTableName(entityClass) + " WHERE id=?";
		return updateBySql(sql, id);
	}


	// 封装释放资源的代码，关闭连接
	public static void release(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	// 封装释放资源的代码，关闭Statement
	public static void release(Statement stmt) {
		if (stmt != null) {
			try {
				stmt.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	// 封装释放资源的代码，关闭ResultSet
	public static void release(ResultSet rs) {
		if (rs != null) {
			try {
				rs.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	// 封装释放资源的代码，关闭连接、statement和resultset
	public static void release(Connection conn, Statement stmt, ResultSet rs) {
		release(rs);
		release(stmt);
		release(conn);
	}

	// 封装释放资源的代码，关闭连接和statement
	public static void release(Connection conn, Statement stmt) {
		release(stmt);
		release(conn);
	}

}

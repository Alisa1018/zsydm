package cn.bmxt.dao.common.impl;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.common.Entity;
import cn.bmxt.util.DbUtil;
import cn.bmxt.entity.common.Page;
import org.apache.commons.lang3.ArrayUtils;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;


public class BaseDaoImpl<T extends Entity> implements BaseDao<T> {
    protected Class<T> clazz; // 声明泛型的参数类型，即BaseDao<T>中的实际的T类型

    {
        ParameterizedType parameterizedType = (ParameterizedType) this.getClass().getGenericSuperclass();
        clazz = (Class<T>) parameterizedType.getActualTypeArguments()[0];
    }

    public T findOneById(long id) {
        return DbUtil.queryEntity(clazz, "select * from " + DbUtil.getTableName(clazz) + " where id=?", id);
    }

    public T findOneByField(String fieldName, Object fieldValue) {
        return DbUtil.queryEntity(clazz, "select * from " + DbUtil.getTableName(clazz) + " where " + fieldName + "=?", fieldValue);
    }

    public T findOneBySql(String sql, Object... sqlParas) {
        return DbUtil.queryEntity(clazz, sql, sqlParas);
    }

    public List<T> findAll() {
        return DbUtil.queryEntityList(clazz, "select * from " + DbUtil.getTableName(clazz));
    }

    public List<T> findAllByField(String fieldName, Object fieldValue) {
        return DbUtil.queryEntityList(clazz, "select * from " + DbUtil.getTableName(clazz) + " where " + fieldName + "=?", fieldValue);
    }

    public List<T> findAllBySql(String sql, Object... sqlParas) {
        return DbUtil.queryEntityList(clazz, sql, sqlParas);
    }

    public Map<String, Object> findMapBySql(String sql, Object... sqlParas) {
        return DbUtil.queryMap(sql, sqlParas);
    }

    public List<Map<String, Object>> findMapListBySql(String sql, Object... sqlParams) {
        return DbUtil.queryMapList(sql, sqlParams);
    }


    public int save(T entity) {
        return DbUtil.insertEntity(entity);
    }

    public int save(Map<String, Object> entityFieldMap) {
        return DbUtil.insertEntity(clazz, entityFieldMap);
    }

    public int deleteById(long id) {
        return DbUtil.deleteEntity(clazz, id);
    }

    public int deleteByField(String fieldName, Object fieldValue) {
        return DbUtil.updateBySql("delete from " + DbUtil.getTableName(clazz) + " where " + fieldName + "=?", fieldValue);
    }

    public int deleteBySql(String sql, Object... sqlParas) {
        return DbUtil.updateBySql(sql, sqlParas);
    }

    public int updateById(long id, Map<String, Object> entityFieldMap) {
        return DbUtil.updateEntity(clazz, id, entityFieldMap);
    }

    public int updateByField(String fieldName, Object fieldValue) {
        return DbUtil.updateBySql("update " + DbUtil.getTableName(clazz) + " set " + fieldName + "=?", fieldValue);
    }

    public int updateBySql(String sql, Object... sqlParas) {
        return DbUtil.updateBySql(sql, sqlParas);
    }

    public long count() {
        return DbUtil.count(clazz);
    }

    public long count(String sql, Object... sqlParas) {
        return DbUtil.count(sql, sqlParas);
    }

    public Page<T> findOnePageBySql(int number, int size, String sql, Object... sqlParas) {
        long total = count(sql, sqlParas);
        Page<T> page = new Page<>(number, size, total);
        if(total > 0){
            String pageSql = sql + " limit ?,? ";
            Object[] sqlParasLimit = { (number - 1) * size, size };
            Object[] sqlParasAll = ArrayUtils.addAll(sqlParas, sqlParasLimit);
            page.setItems(findAllBySql(pageSql, sqlParasAll));
        }
        return page;
    }

    public Page<T> findOnePage(int number, int size) {
        return findOnePageBySql(number, size, "select * from " + DbUtil.getTableName(clazz));
    }

    public Page<Map<String, Object>> findOnePageMapListBySql(int number, int size, String sql, Object... sqlParas) {
        long total = count(sql, sqlParas);
        Page<Map<String, Object>> page = new Page<>(number, size, total);
        if(total > 0){
            String pageSql = sql + " limit ?,? ";
            Object[] sqlParasLimit = { (number - 1) * size, size };
            Object[] sqlParasAll = ArrayUtils.addAll(sqlParas, sqlParasLimit);
            page.setItems(findMapListBySql(pageSql, sqlParasAll));
        }
        return page;
    }
}

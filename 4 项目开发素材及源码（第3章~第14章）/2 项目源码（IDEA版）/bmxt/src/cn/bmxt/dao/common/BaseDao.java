package cn.bmxt.dao.common;
import cn.bmxt.entity.common.Entity;
import cn.bmxt.entity.common.Page;
import java.util.List;
import java.util.Map;

public interface BaseDao<T extends Entity> {
    public T findOneById(long id);
    public T findOneByField(String fieldName, Object fieldValue);
    public T findOneBySql(String sql, Object... sqlParas);
    public List<T> findAll();
    public List<T> findAllByField(String fieldName, Object fieldValue);
    public List<T> findAllBySql(String sql, Object... sqlParas);
    public Map<String, Object> findMapBySql(String sql, Object... sqlParas);
    public List<Map<String, Object>> findMapListBySql(String sql, Object... sqlParams);
    public int save(T entity);
    public int save(Map<String, Object> entityFieldMap);
    public int deleteById(long id);
    public int deleteByField(String fieldName, Object fieldValue);
    public int deleteBySql(String sql, Object... sqlParas);
    public int updateById(long id, Map<String, Object> entityFieldMap);
    public int updateByField(String fieldName, Object fieldValue);
    public int updateBySql(String sql, Object... sqlParas);
    public long count();
    public long count(String sql, Object... sqlParas);
    public Page<T> findOnePageBySql(int number, int size, String sql, Object... sqlParas);
    public Page<T> findOnePage(int number, int size);
    public Page<Map<String, Object>> findOnePageMapListBySql(int number, int size, String sql, Object... sqlParas);
}

package cn.bmxt.dao.impl;

import cn.bmxt.dao.PhaseDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.DbUtil;

import java.sql.Connection;
import java.sql.SQLException;


public class PhaseDaoImpl extends BaseDaoImpl<Phase> implements PhaseDao {
    public boolean phaseSet(int phase_number) {
        boolean result = false;
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            conn.setAutoCommit(false);
            DbUtil.updateBySql(conn, "update phase set phase_is_current=0 where phase_is_current=1");
            DbUtil.updateBySql(conn, "update phase set phase_is_current=1 where phase_number=?", phase_number);
            conn.commit();
            result = true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            DbUtil.release(conn);
        }
        return result;
    }
}
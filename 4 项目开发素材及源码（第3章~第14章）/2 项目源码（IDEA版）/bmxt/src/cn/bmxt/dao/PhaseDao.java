package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Phase;


public interface PhaseDao extends BaseDao<Phase> {
    public boolean phaseSet(int phase_number);
}

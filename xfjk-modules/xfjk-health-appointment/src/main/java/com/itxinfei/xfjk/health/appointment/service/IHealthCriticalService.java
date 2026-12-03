package com.itxinfei.xfjk.health.appointment.service;

import com.itxinfei.xfjk.common.mybatis.core.page.PageQuery;
import com.itxinfei.xfjk.common.mybatis.core.page.TableDataInfo;
import com.itxinfei.xfjk.health.appointment.domain.bo.CriticalHandleBo;
import com.itxinfei.xfjk.health.appointment.domain.bo.CriticalQueryBo;
import com.itxinfei.xfjk.health.appointment.domain.bo.CriticalRegisterBo;
import com.itxinfei.xfjk.health.appointment.domain.vo.CriticalLogVo;

/**
 * 危急值服务（07 §3.2 / §3.2.1 / §5.5）
 *
 * @author xinfei
 */
public interface IHealthCriticalService {

    TableDataInfo<CriticalLogVo> queryPageList(CriticalQueryBo bo, PageQuery pageQuery);

    void register(Long reportId, CriticalRegisterBo bo);

    void handle(Long id, CriticalHandleBo bo);

}

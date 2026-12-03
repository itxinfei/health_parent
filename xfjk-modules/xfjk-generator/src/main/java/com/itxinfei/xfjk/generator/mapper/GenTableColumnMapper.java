package com.itxinfei.xfjk.generator.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.itxinfei.xfjk.common.mybatis.core.mapper.BaseMapperPlus;
import com.itxinfei.xfjk.generator.domain.GenTableColumn;

/**
 * 业务字段 数据层
 *
 * @author Lion Li
 */
@InterceptorIgnore(dataPermission = "true", tenantLine = "true")
public interface GenTableColumnMapper extends BaseMapperPlus<GenTableColumn, GenTableColumn> {

}

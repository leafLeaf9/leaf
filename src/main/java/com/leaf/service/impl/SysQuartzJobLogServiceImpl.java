package com.leaf.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.leaf.entity.SysQuartzJobLog;
import com.leaf.mapper.SysQuartzJobLogMapper;
import com.leaf.service.ISysQuartzJobLogService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 定时任务调度日志表 服务实现类
 * </p>
 *
 * @author leaf
 * @since 2022-07-22
 */
@Service
public class SysQuartzJobLogServiceImpl extends ServiceImpl<SysQuartzJobLogMapper, SysQuartzJobLog> implements ISysQuartzJobLogService {

}

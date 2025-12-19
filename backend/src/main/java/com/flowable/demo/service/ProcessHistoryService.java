package com.flowable.demo.service;

import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.task.api.history.HistoricTaskInstance;

import java.util.List;
import java.util.Map;

/**
 * 流程历史服务
 */
public interface ProcessHistoryService {

    /**
     * 查询历史流程实例
     */
    List<HistoricProcessInstance> listHistoricProcessInstances(Integer pageNum, Integer pageSize, String processDefinitionKey, String userId, String startTime, String endTime);

    /**
     * 查询历史任务
     */
    List<HistoricTaskInstance> listHistoricTaskInstances(Integer pageNum, Integer pageSize, String processInstanceId, String userId);

    /**
     * 查询流程流转记录
     */
    List<Map<String, Object>> getProcessInstanceHistory(String processInstanceId);
}
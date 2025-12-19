package com.flowable.demo.service;

import com.flowable.demo.dto.ProcessInstanceDTO;
import org.flowable.engine.runtime.ProcessInstance;

import java.util.List;
import java.util.Map;

/**
 * 流程实例服务
 */
public interface ProcessInstanceService {

    /**
     * 启动流程实例
     */
    ProcessInstance startProcessInstance(String processDefinitionKey, String businessKey, String userId, Map<String, Object> variables);

    /**
     * 查询流程实例列表
     */
    List<ProcessInstanceDTO> listProcessInstances(Integer pageNum, Integer pageSize, String processDefinitionKey, String userId, Integer status);

    /**
     * 暂停流程实例
     */
    void suspendProcessInstance(String processInstanceId);

    /**
     * 激活流程实例
     */
    void activateProcessInstance(String processInstanceId);

    /**
     * 终止流程实例
     */
    void terminateProcessInstance(String processInstanceId, String reason);

    /**
     * 获取流程实例变量
     */
    Map<String, Object> getProcessInstanceVariables(String processInstanceId);
}
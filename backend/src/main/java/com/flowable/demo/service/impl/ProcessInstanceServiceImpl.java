// com/flowable/demo/service/impl/ProcessInstanceServiceImpl.java
package com.flowable.demo.service.impl;

import com.flowable.demo.dto.ProcessInstanceDTO;
import com.flowable.demo.service.ProcessInstanceService;
import lombok.RequiredArgsConstructor;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.engine.runtime.ProcessInstanceQuery;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProcessInstanceServiceImpl implements ProcessInstanceService {

    private final RuntimeService runtimeService;

    @Override
    public ProcessInstance startProcessInstance(String processDefinitionKey, String businessKey, String userId, Map<String, Object> variables) {
        // 设置流程发起人
        return runtimeService.createProcessInstanceBuilder()
                .processDefinitionKey(processDefinitionKey)
                .businessKey(businessKey)
                .owner(userId)
                .variables(variables)
                .start();
    }

    @Override
    public List<ProcessInstanceDTO> listProcessInstances(Integer pageNum, Integer pageSize, String processDefinitionKey, String userId, Integer status) {
        ProcessInstanceQuery query = runtimeService.createProcessInstanceQuery();

        if (processDefinitionKey != null && !processDefinitionKey.isEmpty()) {
            query.processInstanceBusinessKeyLike("%" + processDefinitionKey + "%");
        }
        if (userId != null && !userId.isEmpty()) {
            query.startedBy(userId);
        }
        if (status != null) {
            switch (status) {
                case 1: // 运行中
                    query.active();
                    break;
                case 3: // 已暂停
                    query.suspended();
                    break;
            }
        }

        List<ProcessInstance> instances = query.orderByProcessInstanceId().desc()
                .listPage((pageNum - 1) * pageSize, pageSize);

        List<ProcessInstanceDTO> dtos = new ArrayList<>();
        for (ProcessInstance instance : instances) {
            ProcessInstanceDTO dto = new ProcessInstanceDTO();
            dto.setProcessInstanceId(instance.getId());
            dto.setProcessDefinitionId(instance.getProcessDefinitionId());
            dto.setProcessDefinitionKey(instance.getProcessDefinitionKey());
            dto.setProcessDefinitionName(instance.getProcessDefinitionName());
            dto.setStartUserId(instance.getStartUserId());
            dto.setStartTime(instance.getStartTime());
            dto.setStatus(instance.isSuspended() ? 3 : 1);
            dto.setVariables(runtimeService.getVariables(instance.getId()));
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public void suspendProcessInstance(String processInstanceId) {
        runtimeService.suspendProcessInstanceById(processInstanceId);
    }

    @Override
    public void activateProcessInstance(String processInstanceId) {
        runtimeService.activateProcessInstanceById(processInstanceId);
    }

    @Override
    public void terminateProcessInstance(String processInstanceId, String reason) {
        runtimeService.deleteProcessInstance(processInstanceId, reason);
    }

    @Override
    public Map<String, Object> getProcessInstanceVariables(String processInstanceId) {
        return runtimeService.getVariables(processInstanceId);
    }
}
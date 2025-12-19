// com/flowable/demo/service/impl/ProcessHistoryServiceImpl.java
package com.flowable.demo.service.impl;

import com.flowable.demo.service.ProcessHistoryService;
import lombok.RequiredArgsConstructor;
import org.flowable.engine.HistoryService;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.history.HistoricProcessInstanceQuery;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.api.history.HistoricTaskInstanceQuery;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProcessHistoryServiceImpl implements ProcessHistoryService {

    private final HistoryService historyService;

    @Override
    public List<HistoricProcessInstance> listHistoricProcessInstances(Integer pageNum, Integer pageSize,
                                                                      String processDefinitionKey, String userId,
                                                                      String startTime, String endTime) {
        HistoricProcessInstanceQuery query = historyService.createHistoricProcessInstanceQuery();

        if (processDefinitionKey != null && !processDefinitionKey.isEmpty()) {
            query.processDefinitionKey(processDefinitionKey);
        }
        if (userId != null && !userId.isEmpty()) {
            query.startedBy(userId);
        }
        if (startTime != null && !startTime.isEmpty()) {
            try {
                query.startedAfter(new SimpleDateFormat("yyyy-MM-dd").parse(startTime));
            } catch (ParseException e) {
                throw new RuntimeException("日期格式错误");
            }
        }
        if (endTime != null && !endTime.isEmpty()) {
            try {
                query.startedBefore(new SimpleDateFormat("yyyy-MM-dd").parse(endTime));
            } catch (ParseException e) {
                throw new RuntimeException("日期格式错误");
            }
        }

        return query.orderByProcessInstanceStartTime().desc()
                .listPage((pageNum - 1) * pageSize, pageSize);
    }

    @Override
    public List<HistoricTaskInstance> listHistoricTaskInstances(Integer pageNum, Integer pageSize,
                                                                String processInstanceId, String userId) {
        HistoricTaskInstanceQuery query = historyService.createHistoricTaskInstanceQuery();

        if (processInstanceId != null && !processInstanceId.isEmpty()) {
            query.processInstanceId(processInstanceId);
        }
        if (userId != null && !userId.isEmpty()) {
            query.taskAssignee(userId);
        }

        return query.orderByTaskCreateTime().desc()
                .listPage((pageNum - 1) * pageSize, pageSize);
    }

    @Override
    public List<Map<String, Object>> getProcessInstanceHistory(String processInstanceId) {
        // 实现流程轨迹查询逻辑
        return List.of();
    }
}
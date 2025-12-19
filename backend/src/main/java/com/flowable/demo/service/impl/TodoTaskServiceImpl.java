package com.flowable.demo.service.impl;

import com.flowable.demo.dto.TodoTaskDTO;
import com.flowable.demo.service.TodoTaskService;
import lombok.RequiredArgsConstructor;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskQuery;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 待办任务服务实现
 */
@Service
@RequiredArgsConstructor
public class TodoTaskServiceImpl implements TodoTaskService {

    private final TaskService taskService;
    private final RuntimeService runtimeService;

    @Override
    public List<TodoTaskDTO> listTodoTasks(Integer pageNum, Integer pageSize, String userId, String processDefinitionKey) {
        TaskQuery query = taskService.createTaskQuery()
                .taskAssignee(userId)
                .orderByTaskCreateTime().desc();
        
        if (processDefinitionKey != null && !processDefinitionKey.isEmpty()) {
            query.processDefinitionKeyLike("%" + processDefinitionKey + "%");
        }
        
        List<Task> taskList = query.listPage((pageNum - 1) * pageSize, pageSize);
        List<TodoTaskDTO> dtoList = new ArrayList<>();
        
        for (Task task : taskList) {
            TodoTaskDTO dto = new TodoTaskDTO();
            dto.setTaskId(task.getId());
            dto.setTaskName(task.getName());
            dto.setProcessInstanceId(task.getProcessInstanceId());
            dto.setCreateTime(task.getCreateTime());
            dto.setAssignee(task.getAssignee());

            
            // 获取流程定义名称
            ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
                    .processInstanceId(task.getProcessInstanceId())
                    .singleResult();
            if (processInstance != null) {
                dto.setProcessDefinitionName(processInstance.getProcessDefinitionName());
                dto.setStartUserId(processInstance.getStartUserId());
            }
            
            // 获取任务变量
            Map<String, Object> variables = taskService.getVariables(task.getId());
            dto.setVariables(variables);
            
            dtoList.add(dto);
        }
        
        return dtoList;
    }

    @Override
    public void claimTask(String taskId, String userId) {
        taskService.claim(taskId, userId);
    }

    @Override
    public void completeTask(String taskId, String userId, Map<String, Object> variables) {
        // 验证任务归属
        Task task = taskService.createTaskQuery().taskId(taskId).taskAssignee(userId).singleResult();
        if (task == null) {
            throw new RuntimeException("任务不存在或无权限操作");
        }
        taskService.complete(taskId, variables);
    }

    @Override
    public void rejectTask(String taskId, String userId, String reason) {
        // 退回任务（简化实现，实际需结合流程设计）
        Task task = taskService.createTaskQuery().taskId(taskId).taskAssignee(userId).singleResult();
        if (task == null) {
            throw new RuntimeException("任务不存在或无权限操作");
        }
        // 设置退回原因
        taskService.setVariable(taskId, "rejectReason", reason);
        // 退回至上个节点（需流程定义支持）
        taskService.complete(taskId, Map.of("reject", true));
    }

    @Override
    public void delegateTask(String taskId, String userId, String assignee) {
        Task task = taskService.createTaskQuery().taskId(taskId).taskAssignee(userId).singleResult();
        if (task == null) {
            throw new RuntimeException("任务不存在或无权限操作");
        }
        taskService.delegateTask(taskId, assignee);
    }

    @Override
    public void transferTask(String taskId, String fromUserId, String toUserId) {
        Task task = taskService.createTaskQuery().taskId(taskId).taskAssignee(fromUserId).singleResult();
        if (task == null) {
            throw new RuntimeException("任务不存在或无权限操作");
        }
        // 先释放任务，再重新认领
        taskService.unclaim(taskId);
        taskService.claim(taskId, toUserId);
    }
}
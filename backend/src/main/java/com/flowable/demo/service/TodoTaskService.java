package com.flowable.demo.service;

import com.flowable.demo.dto.TodoTaskDTO;
import org.flowable.task.api.Task;

import java.util.List;
import java.util.Map;

/**
 * 待办任务服务
 */
public interface TodoTaskService {

    /**
     * 查询个人待办任务
     */
    List<TodoTaskDTO> listTodoTasks(Integer pageNum, Integer pageSize, String userId, String processDefinitionKey);

    /**
     * 认领任务
     */
    void claimTask(String taskId, String userId);

    /**
     * 完成任务
     */
    void completeTask(String taskId, String userId, Map<String, Object> variables);

    /**
     * 退回任务
     */
    void rejectTask(String taskId, String userId, String reason);

    /**
     * 委派任务
     */
    void delegateTask(String taskId, String userId, String assignee);

    /**
     * 转办任务
     */
    void transferTask(String taskId, String fromUserId, String toUserId);
}
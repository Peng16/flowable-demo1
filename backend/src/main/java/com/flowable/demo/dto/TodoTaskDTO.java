package com.flowable.demo.dto;

import lombok.Data;
import java.util.Date;
import java.util.Map;

/**
 * 待办任务DTO
 */
@Data
public class TodoTaskDTO {
    /** 任务ID */
    private String taskId;
    /** 任务名称 */
    private String taskName;
    /** 流程实例ID */
    private String processInstanceId;
    /** 流程定义名称 */
    private String processDefinitionName;
    /** 任务创建时间 */
    private Date createTime;
    /** 任务负责人 */
    private String assignee;
    /** 候选用户 */
    private String candidateUsers;
    /** 候选组 */
    private String candidateGroups;
    /** 任务变量 */
    private Map<String, Object> variables;
    /** 流程发起人 */
    private String startUserId;
}
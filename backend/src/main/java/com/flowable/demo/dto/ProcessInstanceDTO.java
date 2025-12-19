package com.flowable.demo.dto;

import lombok.Data;
import java.util.Date;
import java.util.Map;

/**
 * 流程实例DTO
 */
@Data
public class ProcessInstanceDTO {
    /** 流程实例ID */
    private String processInstanceId;
    /** 流程定义ID */
    private String processDefinitionId;
    /** 流程定义名称 */
    private String processDefinitionName;
    /** 流程定义Key */
    private String processDefinitionKey;
    /** 发起人 */
    private String startUserId;
    /** 开始时间 */
    private Date startTime;
    /** 结束时间 */
    private Date endTime;
    /** 流程状态（1-运行中 2-已结束 3-已暂停） */
    private Integer status;
    /** 流程变量 */
    private Map<String, Object> variables;
}
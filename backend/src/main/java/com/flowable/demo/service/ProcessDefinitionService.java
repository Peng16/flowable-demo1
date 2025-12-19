package com.flowable.demo.service;

import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

/**
 * 流程定义服务
 */
public interface ProcessDefinitionService {

    /**
     * 部署流程（通过文件）
     */
    Deployment deployProcess(MultipartFile file, String category);

    /**
     * 查询所有流程定义
     */
    List<ProcessDefinition> listProcessDefinitions(Integer pageNum, Integer pageSize, String key);

    /**
     * 挂起流程定义
     */
    void suspendProcessDefinition(String processDefinitionId);

    /**
     * 激活流程定义
     */
    void activateProcessDefinition(String processDefinitionId);

    /**
     * 删除流程部署
     */
    void deleteDeployment(String deploymentId, boolean cascade);

    /**
     * 获取流程定义的BPMN文件
     */
    InputStream getProcessDefinitionBpmn(String processDefinitionId);

    /**
     * 获取流程定义的图片
     */
    InputStream getProcessDefinitionImage(String processDefinitionId);
}
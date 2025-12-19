package com.flowable.demo.service.impl;

import cn.hutool.core.io.IoUtil;
import com.flowable.demo.service.ProcessDefinitionService;
import lombok.RequiredArgsConstructor;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.repository.ProcessDefinitionQuery;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

/**
 * 流程定义服务实现
 */
@Service
@RequiredArgsConstructor
public class ProcessDefinitionServiceImpl implements ProcessDefinitionService {

    private final RepositoryService repositoryService;

    @Override
    public Deployment deployProcess(MultipartFile file, String category) {
        try {
            return repositoryService.createDeployment()
                    .addInputStream(file.getOriginalFilename(), file.getInputStream())
                    .category(category)
                    .deploy();
        } catch (Exception e) {
            throw new RuntimeException("流程部署失败", e);
        }
    }

    @Override
    public List<ProcessDefinition> listProcessDefinitions(Integer pageNum, Integer pageSize, String key) {
        ProcessDefinitionQuery query = repositoryService.createProcessDefinitionQuery();
        if (key != null && !key.isEmpty()) {
            query.processDefinitionKeyLike("%" + key + "%");
        }
        return query.orderByProcessDefinitionVersion().desc()
                .listPage((pageNum - 1) * pageSize, pageSize);
    }

    @Override
    public void suspendProcessDefinition(String processDefinitionId) {
        repositoryService.suspendProcessDefinitionById(processDefinitionId);
    }

    @Override
    public void activateProcessDefinition(String processDefinitionId) {
        repositoryService.activateProcessDefinitionById(processDefinitionId);
    }

    @Override
    public void deleteDeployment(String deploymentId, boolean cascade) {
        repositoryService.deleteDeployment(deploymentId, cascade);
    }

    @Override
    public InputStream getProcessDefinitionBpmn(String processDefinitionId) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
                .processDefinitionId(processDefinitionId)
                .singleResult();
        return repositoryService.getResourceAsStream(processDefinition.getDeploymentId(), processDefinition.getResourceName());
    }

    @Override
    public InputStream getProcessDefinitionImage(String processDefinitionId) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
                .processDefinitionId(processDefinitionId)
                .singleResult();
        return repositoryService.getResourceAsStream(processDefinition.getDeploymentId(), processDefinition.getDiagramResourceName());
    }
}
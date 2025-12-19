package com.flowable.demo.controller;

import com.flowable.demo.dto.ProcessInstanceDTO;
import com.flowable.demo.dto.TodoTaskDTO;
import com.flowable.demo.service.ProcessDefinitionService;
import com.flowable.demo.service.ProcessHistoryService;
import com.flowable.demo.service.ProcessInstanceService;
import com.flowable.demo.service.TodoTaskService;
import lombok.RequiredArgsConstructor;
import org.flowable.engine.history.HistoricProcessInstance;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/**
 * 工作流核心控制器
 */
@RestController
@RequestMapping("/api/flowable")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8081")
public class FlowableController {

    private final ProcessDefinitionService processDefinitionService;
    private final ProcessInstanceService processInstanceService;
    private final TodoTaskService todoTaskService;
    private final ProcessHistoryService processHistoryService;

    // ====================== 流程定义相关接口 ======================
    @PostMapping("/process/deploy")
    public ResponseEntity<Deployment> deployProcess(@RequestParam("file") MultipartFile file,
                                                    @RequestParam(value = "category", defaultValue = "default") String category) {
        Deployment deployment = processDefinitionService.deployProcess(file, category);
        return ResponseEntity.ok(deployment);
    }

    @GetMapping("/process/definition/list")
    public ResponseEntity<List<ProcessDefinition>> listProcessDefinitions(@RequestParam(defaultValue = "1") Integer pageNum,
                                                                          @RequestParam(defaultValue = "10") Integer pageSize,
                                                                          @RequestParam(required = false) String key) {
        List<ProcessDefinition> list = processDefinitionService.listProcessDefinitions(pageNum, pageSize, key);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/process/definition/suspend/{processDefinitionId}")
    public ResponseEntity<Void> suspendProcessDefinition(@PathVariable String processDefinitionId) {
        processDefinitionService.suspendProcessDefinition(processDefinitionId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/process/definition/activate/{processDefinitionId}")
    public ResponseEntity<Void> activateProcessDefinition(@PathVariable String processDefinitionId) {
        processDefinitionService.activateProcessDefinition(processDefinitionId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/process/deployment/{deploymentId}")
    public ResponseEntity<Void> deleteDeployment(@PathVariable String deploymentId,
                                                 @RequestParam(defaultValue = "true") boolean cascade) {
        processDefinitionService.deleteDeployment(deploymentId, cascade);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/process/definition/bpmn/{processDefinitionId}")
    public ResponseEntity<byte[]> getProcessDefinitionBpmn(@PathVariable String processDefinitionId) throws IOException {
        InputStream inputStream = processDefinitionService.getProcessDefinitionBpmn(processDefinitionId);
        byte[] bytes = org.apache.commons.io.IOUtils.toByteArray(inputStream);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "process.bpmn20.xml");
        return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
    }

    // ====================== 流程实例相关接口 ======================
    @PostMapping("/process/instance/start")
    public ResponseEntity<?> startProcessInstance(@RequestParam String processDefinitionKey,
                                                  @RequestParam(required = false) String businessKey,
                                                  @RequestParam String userId,
                                                  @RequestBody Map<String, Object> variables) {
        var processInstance = processInstanceService.startProcessInstance(processDefinitionKey, businessKey, userId, variables);
        return ResponseEntity.ok(processInstance);
    }

    @GetMapping("/process/instance/list")
    public ResponseEntity<List<ProcessInstanceDTO>> listProcessInstances(@RequestParam(defaultValue = "1") Integer pageNum,
                                                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                                                         @RequestParam(required = false) String processDefinitionKey,
                                                                         @RequestParam(required = false) String userId,
                                                                         @RequestParam(required = false) Integer status) {
        List<ProcessInstanceDTO> list = processInstanceService.listProcessInstances(pageNum, pageSize, processDefinitionKey, userId, status);
        return ResponseEntity.ok(list);
    }

    // ====================== 待办任务相关接口 ======================
    @GetMapping("/task/todo/list")
    public ResponseEntity<List<TodoTaskDTO>> listTodoTasks(@RequestParam(defaultValue = "1") Integer pageNum,
                                                           @RequestParam(defaultValue = "10") Integer pageSize,
                                                           @RequestParam String userId,
                                                           @RequestParam(required = false) String processDefinitionKey) {
        List<TodoTaskDTO> list = todoTaskService.listTodoTasks(pageNum, pageSize, userId, processDefinitionKey);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/task/claim/{taskId}")
    public ResponseEntity<Void> claimTask(@PathVariable String taskId, @RequestParam String userId) {
        todoTaskService.claimTask(taskId, userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/task/complete/{taskId}")
    public ResponseEntity<Void> completeTask(@PathVariable String taskId,
                                             @RequestParam String userId,
                                             @RequestBody Map<String, Object> variables) {
        todoTaskService.completeTask(taskId, userId, variables);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/task/reject/{taskId}")
    public ResponseEntity<Void> rejectTask(@PathVariable String taskId,
                                           @RequestParam String userId,
                                           @RequestParam String reason) {
        todoTaskService.rejectTask(taskId, userId, reason);
        return ResponseEntity.noContent().build();
    }

    // ====================== 流程历史相关接口 ======================
    @GetMapping("/history/process/list")
    public ResponseEntity<List<HistoricProcessInstance>> listHistoricProcessInstances(@RequestParam(defaultValue = "1") Integer pageNum,
                                                                                     @RequestParam(defaultValue = "10") Integer pageSize,
                                                                                     @RequestParam(required = false) String processDefinitionKey,
                                                                                     @RequestParam(required = false) String userId,
                                                                                     @RequestParam(required = false) String startTime,
                                                                                     @RequestParam(required = false) String endTime) {
        List<HistoricProcessInstance> list = processHistoryService.listHistoricProcessInstances(pageNum, pageSize, processDefinitionKey, userId, startTime, endTime);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/history/task/list")
    public ResponseEntity<List<HistoricTaskInstance>> listHistoricTaskInstances(@RequestParam(defaultValue = "1") Integer pageNum,
                                                                                @RequestParam(defaultValue = "10") Integer pageSize,
                                                                                @RequestParam(required = false) String processInstanceId,
                                                                                @RequestParam(required = false) String userId) {
        List<HistoricTaskInstance> list = processHistoryService.listHistoricTaskInstances(pageNum, pageSize, processInstanceId, userId);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/history/process/trace/{processInstanceId}")
    public ResponseEntity<List<Map<String, Object>>> getProcessInstanceHistory(@PathVariable String processInstanceId) {
        List<Map<String, Object>> trace = processHistoryService.getProcessInstanceHistory(processInstanceId);
        return ResponseEntity.ok(trace);
    }
}
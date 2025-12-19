// com/flowable/demo/service/impl/LeaveServiceImpl.java
package com.flowable.demo.service.impl;

import com.flowable.demo.entity.LeaveBill;
import com.flowable.demo.repository.LeaveBillRepository;
import com.flowable.demo.service.LeaveService;
import com.flowable.demo.service.ProcessInstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveBillRepository leaveBillRepository;
    private final ProcessInstanceService processInstanceService;

    @Override
    @Transactional
    public void submitLeave(LeaveBill leaveBill) {
        // 保存请假单
        leaveBill.setStatus(1); // 审批中
        leaveBillRepository.save(leaveBill);

        // 启动流程实例
        Map<String, Object> variables = new HashMap<>();
        variables.put("days", leaveBill.getDays());
        variables.put("leaveId", leaveBill.getId());

        var processInstance = processInstanceService.startProcessInstance(
                "leave-process", // 流程定义Key
                leaveBill.getId().toString(), // 业务Key
                leaveBill.getUserId(), // 申请人
                variables
        );

        // 更新流程实例ID
        leaveBill.setProcessInstanceId(processInstance.getId());
        leaveBillRepository.save(leaveBill);
    }

    @Override
    public LeaveBill getById(Long id) {
        return leaveBillRepository.findById(id).orElse(null);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        LeaveBill leaveBill = leaveBillRepository.findById(id).orElseThrow();
        leaveBill.setStatus(status);
        leaveBillRepository.save(leaveBill);
    }
}
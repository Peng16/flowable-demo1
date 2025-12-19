// com/flowable/demo/service/LeaveService.java
package com.flowable.demo.service;

import com.flowable.demo.entity.LeaveBill;

public interface LeaveService {
    // 提交请假申请
    void submitLeave(LeaveBill leaveBill);

    // 获取请假单
    LeaveBill getById(Long id);

    // 更新请假单状态
    void updateStatus(Long id, Integer status);
}
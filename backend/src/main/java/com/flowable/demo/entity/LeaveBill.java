// com/flowable/demo/entity/LeaveBill.java
package com.flowable.demo.entity;

import lombok.Data;
import jakarta.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "leave_bill")
public class LeaveBill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String processInstanceId; // 关联流程实例ID
    private String userId; // 申请人
    private Date startDate; // 开始时间
    private Date endDate; // 结束时间
    private Integer days; // 天数
    private String reason; // 原因
    private Integer status; // 状态：0-草稿 1-审批中 2-已通过 3-已拒绝
}
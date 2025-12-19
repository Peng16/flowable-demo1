// com/flowable/demo/repository/LeaveBillRepository.java
package com.flowable.demo.repository;

import com.flowable.demo.entity.LeaveBill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 请假单数据访问接口
 */
@Repository
public interface LeaveBillRepository extends JpaRepository<LeaveBill, Long> {
    // 可以根据需要添加自定义查询方法
}
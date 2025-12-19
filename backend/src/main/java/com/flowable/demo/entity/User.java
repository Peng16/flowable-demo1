// com/flowable/demo/entity/User.java
package com.flowable.demo.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
@Table(name = "sys_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String name;
    private String email;
    private String deptId;
    private Integer status;
}
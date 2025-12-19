// com/flowable/demo/service/UserService.java
package com.flowable.demo.service;

import com.flowable.demo.entity.User;
import java.util.List;

public interface UserService {
    User getById(Long id);
    User getByUsername(String username);
    List<User> list();
    void save(User user);
    void update(User user);
}
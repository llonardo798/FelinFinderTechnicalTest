package com.xpertgroup.cat.domain.port.in;

import com.xpertgroup.cat.domain.model.User;

public interface AuthUseCase {
    User register(User user);
    String login(String username, String password);
}

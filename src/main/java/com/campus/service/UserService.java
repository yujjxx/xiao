package com.campus.service;

import com.campus.bean.User;
import com.campus.dao.UserDao;

public class UserService {

    private final UserDao userDao = new UserDao();

    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public boolean register(User user) {
        return userDao.register(user) > 0;
    }

    public User findById(Integer id) {
        return userDao.findById(id);
    }
}


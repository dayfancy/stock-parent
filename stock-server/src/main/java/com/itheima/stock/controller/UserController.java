package com.itheima.stock.controller;

import com.itheima.stock.api.UserControllerAPI;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements UserControllerAPI {

    @Override
    public String getName() {

        return "itheima";
    }
}
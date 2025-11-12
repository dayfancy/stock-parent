package com.itheima.stock;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = {"com.itheima.stock.mapper"})
public class StockBootStrap {

    public static void main(String[] args) {
        SpringApplication.run(StockBootStrap.class, args);
    }

}
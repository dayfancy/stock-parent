package com.itheima.stock.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * @author zby
 * @description 针对表【stock_business(主营业务表)】的实体类
 * @created 2024-06-17 20:58:15
 */
@Data
public class StockBusiness implements Serializable {
    /**
     * 股票编码
     */
    private String secCode;

    /**
     * 股票名称
     */
    private String secName;

    /**
     * 行业板块代码
     */
    private String sectorCode;

    /**
     * 行业板块名称
     */
    private String sectorName;

    /**
     * 主营业务
     */
    private String business;

    /**
     * 更新时间
     */
    private Date updateTime;

    @Serial
    private static final long serialVersionUID = 1L;
}
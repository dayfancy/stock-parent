package com.itheima.stock.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author zby
 * @description 针对表【stock_market_log_price(股票大盘 开盘价与前收盘价流水表)】的实体类
 * @created 2024-06-17 20:58:15
 */
@Data
public class StockMarketLogPrice implements Serializable {
    /**
     * 主键ID
     */
    private String id;

    /**
     * 大盘编码
     */
    private String marketCode;

    /**
     * 当前日期
     */
    private Date curDate;

    /**
     * 前收盘价格
     */
    private BigDecimal preClosePrice;

    /**
     * 开盘价格
     */
    private BigDecimal openPrice;

    @Serial
    private static final long serialVersionUID = 1L;
}
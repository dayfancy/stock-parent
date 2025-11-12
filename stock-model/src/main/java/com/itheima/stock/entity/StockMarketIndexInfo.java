package com.itheima.stock.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author zby
 * @description 针对表【stock_market_index_info(股票大盘数据详情表)】的实体类
 * @created 2024-06-17 20:58:15
 */
@Data
public class StockMarketIndexInfo implements Serializable {
    /**
     * 主键字段（无业务意义）
     */
    private String id;

    /**
     * 大盘ID
     */
    private String markId;

    /**
     * 当前时间
     */
    private Date curTime;

    /**
     * 指数名称
     */
    private String markName;

    /**
     * 当前点数
     */
    private BigDecimal curPoint;

    /**
     * 当前价格
     */
    private BigDecimal currentPrice;

    /**
     * 涨跌率
     */
    private BigDecimal updownRate;

    /**
     * 成交量（多少手）
     */
    private Long tradeAccount;

    /**
     * 成交额(万元)
     */
    private Long tradeVolume;

    @Serial
    private static final long serialVersionUID = 1L;
}
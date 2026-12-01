package org.dao;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class TestBeanDto {
    private int id;
    private long gridStrategyId;
    private String gridName;
    private BigDecimal gridPrice;

}

package org.dao;

import lombok.Data;
import org.tree.binarytree.BalanceBinaryTree;
import org.tree.binarytree.Tree;

import java.math.BigDecimal;
@Data
public class TestBean {
    private int id;
    private long strategyId;
    private String name;
    private BigDecimal price;
}

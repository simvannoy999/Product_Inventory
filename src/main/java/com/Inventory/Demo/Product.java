package com.Inventory.Demo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "tb_product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @Column(length = 50)
    private String productName;
    private Integer quantity;
    private Double unitPrice;
    @ManyToOne
    private Category categoryId;
    @ManyToOne
    private Supplier supplierId;
}

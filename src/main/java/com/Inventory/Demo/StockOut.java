package com.Inventory.Demo;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "tb_stockOut")
public class StockOut {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockOutId;
    private Integer quantity;
    @ManyToOne
    private Product productId;
    @ManyToOne
    private Customer customerId;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDateTime dateOut;
}

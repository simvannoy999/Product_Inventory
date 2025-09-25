package com.Inventory.Demo;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "tb_stockIn")
public class StockIn {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long stockInId;
    private Integer quantity;
    @JoinColumn
    @ManyToOne
    private Product productId;
   // @Temporal(TemporalType.DATE)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDateTime dateIn;
}

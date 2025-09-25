package com.Inventory.Demo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Table(name = "tb_supplier")
public class Supplier {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long supplierId;
    @Column(length = 50)
    private String supplierName;
    @Column(length = 50)
    private String contactInfo;
}

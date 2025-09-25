package com.Inventory.Repository;

import com.Inventory.Demo.StockOut;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOutRepository extends JpaRepository<StockOut,Long> {
}

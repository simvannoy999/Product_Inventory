package com.Inventory.Repository;

import com.Inventory.Demo.StockIn;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockInRepository extends JpaRepository<StockIn,Long> {
}

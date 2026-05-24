package org.example.it211_session08_bai1.repository;

import org.example.it211_session08_bai1.model.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository extends JpaRepository<InventoryLog, Long> {
}

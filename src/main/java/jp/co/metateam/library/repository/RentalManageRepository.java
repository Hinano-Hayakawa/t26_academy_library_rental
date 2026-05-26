package jp.co.metateam.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;

import jp.co.metateam.library.model.RentalManage;

@Repository
public interface RentalManageRepository extends JpaRepository<RentalManage, Long> {
boolean existsByStockIdAndExpectedRentalOnLessThanEqualAndExpectedReturnOnGreaterThanEqual(
            String stockId,
            LocalDate expectedReturnOn,
            LocalDate expectedRentalOn);
}
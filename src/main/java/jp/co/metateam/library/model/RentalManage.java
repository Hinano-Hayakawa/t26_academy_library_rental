package jp.co.metateam.library.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "rental_manage")
public class RentalManage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stock_id", nullable = false)
    private String stockId;

    @Column(name = "employee_id", nullable = false)
    private String employeeId;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "expected_rental_on", nullable = false)
    private LocalDate expectedRentalOn;

    @Column(name = "expected_return_on", nullable = false)
    private LocalDate expectedReturnOn;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
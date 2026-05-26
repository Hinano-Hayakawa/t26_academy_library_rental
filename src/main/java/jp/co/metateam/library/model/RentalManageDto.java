package jp.co.metateam.library.model;

import java.time.LocalDate;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

/**
* 貸出管理DTO
*/
@Data
public class RentalManageDto {

    @NotBlank(message = "社員番号は必須です。")
    private String employeeId;

    @NotBlank(message = "在庫管理番号は必須です。")
    private String stockId;

    @NotNull(message = "貸出ステータスは必須です。")
    private Integer status;

    @NotNull(message = "貸出予定日は必須です。")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedRentalOn;

    @NotNull(message = "返却予定日は必須です。")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedReturnOn;
}
package jp.co.metateam.library.service;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.repository.RentalManageRepository;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class RentalManageService {
        private final RentalManageRepository rentalManageRepository;
public RentalManageService(
            RentalManageRepository rentalManageRepository) {
        this.rentalManageRepository = rentalManageRepository;
        }
public void validate(
            RentalManageDto dto,
            BindingResult result) {
        log.info("status = {}", dto.getStatus());
        // 貸出予定日 > 返却予定日
        if (dto.getExpectedRentalOn() != null
                && dto.getExpectedReturnOn() != null
                && dto.getExpectedRentalOn()
                        .isAfter(dto.getExpectedReturnOn())) {
            result.rejectValue(
                    "expectedRentalOn",
                    null,
                    "貸出予定日は返却予定日より前に設定してください。");
        }
         // ステータスチェック
        if (dto.getStatus() != null) {
             Integer status = dto.getStatus();
         if (status.equals(2) || status.equals(3)) {
            result.rejectValue(
                   "status",
                   null,
                   "貸出ステータスは「貸出待ち」か「貸出中」を選択してください。");
        }
        }
         // 貸出予定日とステータス妥当性チェック
        if (dto.getExpectedRentalOn() != null
                && dto.getStatus() != null) {
             LocalDate today = LocalDate.now();
        // 未来日 → 貸出待ちのみ
         if (dto.getExpectedRentalOn().isAfter(today)
                && !dto.getStatus().equals(0)) {
            result.rejectValue(
                    "status",
                    null,
                    "未来日では「貸出待ち」を選択してください。");
        }
         // 過去日 → 貸出中のみ
            if (dto.getExpectedRentalOn().isBefore(today)
                  && !dto.getStatus().equals(1)) {
                result.rejectValue(
                       "status",
                       null,
                       "過去日では「貸出中」を選択してください。");
        }
        }
        // 貸出期間重複チェック
        if (dto.getStockId() != null
                && dto.getExpectedRentalOn() != null
                && dto.getExpectedReturnOn() != null) {
            boolean exists =
                        rentalManageRepository
                        .existsByStockIdAndExpectedRentalOnLessThanEqualAndExpectedReturnOnGreaterThanEqual(
                         dto.getStockId(),
                         dto.getExpectedReturnOn(),
                         dto.getExpectedRentalOn());
         if (exists) {
                result.rejectValue(
                        "expectedRentalOn",
                        null,
                        "貸出期間が重複しています。日付を変更してください。");
            }
        }
}
}        
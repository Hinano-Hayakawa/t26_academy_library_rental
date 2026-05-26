package jp.co.metateam.library.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import jp.co.metateam.library.model.RentalManageDto;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class RentalManageService {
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
}        
}
package jp.co.metateam.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.metateam.library.model.RentalManageDto;
import lombok.extern.log4j.Log4j2;
import jp.co.metateam.library.repository.StockRepository;
import jp.co.metateam.library.values.RentalStatus;
import jp.co.metateam.library.repository.AccountRepository;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.time.LocalDateTime;
import jp.co.metateam.library.model.RentalManage;
import jp.co.metateam.library.repository.RentalManageRepository;
import jp.co.metateam.library.service.RentalManageService;

/**
 * 貸出管理関連クラスß
 */
@Log4j2
@Controller
public class RentalManageController {
      private final StockRepository stockRepository;
      private final AccountRepository accountRepository;
      private final RentalManageRepository rentalManageRepository;
      private final RentalManageService rentalManageService;
      public RentalManageController(
        StockRepository stockRepository,
        AccountRepository accountRepository,
        RentalManageRepository rentalManageRepository,
        RentalManageService rentalManageService) {
    this.stockRepository = stockRepository;
    this.accountRepository = accountRepository;
    this.rentalManageRepository = rentalManageRepository;
    this.rentalManageService = rentalManageService;
}
    /**
     * 貸出一覧画面初期表示
     * @param model
     * @return
     */
    @GetMapping("/rental/index")
    public String index(Model model) {
        // 貸出管理テーブルから全件取得

        // 貸出一覧画面に渡すデータをmodelに追加

        // 貸出一覧画面に遷移
        return "/rental/index";
    }
    @GetMapping("/rental/add")
     public String add(Model model) {
    model.addAttribute("rentalManageDto", new RentalManageDto());
    model.addAttribute("stockList",
          stockRepository.findByDeletedAtIsNull());
    model.addAttribute("accounts",
         accountRepository.findAll());
    model.addAttribute("rentalStatus", RentalStatus.values());
    return "rental/add";
}
 @PostMapping("/rental/add")
public String add(
    @Valid @ModelAttribute RentalManageDto dto,
    BindingResult result,
    Model model) {

    log.info("★★★★ POST開始 ★★★★");
    log.info("dto = {}", dto);
    log.info("errors = {}", result.hasErrors());
    log.info("bindingResult = {}", result);
    rentalManageService.validate(dto, result);

    if (result.hasErrors()) {
        log.info("errors = {}", result.getAllErrors());
    model.addAttribute(
        "stockList",
        stockRepository.findByDeletedAtIsNull());
    model.addAttribute(
        "accounts",
        accountRepository.findAll());
    model.addAttribute(
        "rentalStatus",
        RentalStatus.values());
    return "rental/add";
}
    RentalManage rentalManage = new RentalManage();

    rentalManage.setEmployeeId(dto.getEmployeeId());
    rentalManage.setStockId(dto.getStockId());
    rentalManage.setStatus(dto.getStatus());
    rentalManage.setExpectedRentalOn(dto.getExpectedRentalOn());
    rentalManage.setExpectedReturnOn(dto.getExpectedReturnOn());
    rentalManage.setCreatedAt(LocalDateTime.now());
    rentalManage.setUpdatedAt(LocalDateTime.now());

    log.info("save前");
    rentalManageRepository.save(rentalManage);
    log.info("save後");
    return "redirect:/rental/index";
}
}

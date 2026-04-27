package com.session09_bai4.controller;

import com.session09_bai4.model.RegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("registrationForm")
public class ShopRegistrationController {

    @ModelAttribute("registrationForm")
    public RegistrationForm setUpRegistrationForm() {
        return new RegistrationForm();
    }

    // Bước 1: Nhập thông tin cá nhân
    @GetMapping("/step1")
    public String showStep1(Model model) {
        return "step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("registrationForm") RegistrationForm form) {
        // Dữ liệu Bước 1 đã được cập nhật vào session
        return "redirect:/register/step2";
    }

    // Bước 2: Nhập thông tin gian hàng
    @GetMapping("/step2")
    public String showStep2(Model model) {
        return "step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("registrationForm") RegistrationForm form) {
        // Dữ liệu Bước 2 đã được cập nhật vào session
        return "redirect:/register/step3";
    }

    // Bước 3: Xác nhận thông tin
    @GetMapping("/step3")
    public String showStep3(Model model) {
        return "step3";
    }

    @PostMapping("/finish")
    public String processFinish(@ModelAttribute("registrationForm") RegistrationForm form, SessionStatus sessionStatus) {
        // Mô phỏng lưu vào Database (form đã chứa đầy đủ dữ liệu từ Bước 1 và 2)
        System.out.println("--- Lưu vào DB ---");
        System.out.println("Tên chủ shop: " + form.getFullName());
        System.out.println("Tên gian hàng: " + form.getShopName());
        
        // BẮT BUỘC: Dọn dẹp bộ nhớ Session sau khi lưu DB thành công (giải quyết bẫy tràn RAM)
        sessionStatus.setComplete();

        return "success";
    }
}

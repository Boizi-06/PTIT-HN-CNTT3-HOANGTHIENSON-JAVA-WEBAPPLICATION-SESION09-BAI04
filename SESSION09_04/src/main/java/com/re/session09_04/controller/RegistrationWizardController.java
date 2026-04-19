package com.re.session09_04.controller;

import com.re.session09_04.dto.VendorRegistration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/vendor/register")
@SessionAttributes("registrationForm")
public class RegistrationWizardController {
    @ModelAttribute("registrationForm")
    public VendorRegistration setUpForm() {
        return new VendorRegistration();
    }

    @GetMapping("/step1")
    public String showStep1() {
        return "wizard/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("registrationForm") VendorRegistration form) {
        return "redirect:/vendor/register/step2";
    }

    @GetMapping("/step2")
    public String showStep2() {
        return "wizard/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("registrationForm") VendorRegistration form) {
        return "redirect:/vendor/register/step3";
    }

    @GetMapping("/step3")
    public String showStep3(Model model) {
        return "wizard/step3";
    }

    @PostMapping("/finish")
    public String processFinish(
            @ModelAttribute("registrationForm") VendorRegistration form,
            SessionStatus sessionStatus) {
        System.out.println("Đã lưu Shop: " + form.getShopName() + " vào DB!");
        sessionStatus.setComplete();

        return "redirect:/vendor/register/success";
    }

    @GetMapping("/success")
    public String successPage() {
        return "wizard/success";
    }
}
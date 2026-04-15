package com.ex.controller;

import com.ex.dto.WithdrawRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/withdraw")
public class WithdrawController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("withdrawRequest", new WithdrawRequest());
        return "withdraw-form";
    }

    @PostMapping("/submit")
    public String submit(
            @Valid @ModelAttribute("withdrawRequest") WithdrawRequest request,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "withdraw-form";
        }

        model.addAttribute("success", "Rút tiền thành công!");
        return "withdraw-form";
    }
}

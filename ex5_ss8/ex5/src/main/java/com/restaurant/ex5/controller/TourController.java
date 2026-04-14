package com.restaurant.ex5.controller;

import com.restaurant.ex5.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TourController {

    @GetMapping("/tour/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    @PostMapping("/tour/create")
    public String createTour(
            @Valid @ModelAttribute("tour") TourDto tour,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "create-tour"; // Trả lại form kèm lỗi
        }

        // Lưu tour vào DB...
        return "redirect:/tour/success";
    }
}

package com.st.bai1.session07.bai4.controller;

import com.st.bai1.session07.bai4.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/restaurant")
public class RestaurantController {

    @GetMapping("/profile")
    public String showProfileForm(Model model) {
        model.addAttribute("restaurantProfile", new RestaurantProfile());
        return "profile-form";
    }

    @PostMapping("/save")
    public String saveProfile(@ModelAttribute("restaurantProfile") RestaurantProfile profile, Model model) {
        // Giả sử gọi service để lưu DB
        // restaurantService.save(profile);

        model.addAttribute("message", "Cập nhật thành công!");
        return "profile-success";
    }
}
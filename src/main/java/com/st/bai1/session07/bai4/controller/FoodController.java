package com.st.bai1.session07.bai4.controller;

import com.st.bai1.session07.bai4.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @PostMapping("/addFood")
    public String addFood(@RequestParam("name") String name,
                          @RequestParam("category") String category,
                          @RequestParam("price") double price,
                          @RequestParam("image") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new RuntimeException("Bạn phải đính kèm ảnh!");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null ||
                !(originalFilename.endsWith(".jpg") || originalFilename.endsWith(".png") || originalFilename.endsWith(".jpeg"))) {
            throw new RuntimeException("Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)!");
        }

        if (price < 0) {
            throw new RuntimeException("Giá tiền phải >= 0!");
        }

        File dest = new File(UPLOAD_DIR + originalFilename);
        file.transferTo(dest);

        Food food = new Food(name, category, price, dest.getAbsolutePath());
        foodList.add(food);

        System.out.println("Món vừa thêm: " + food);
        System.out.println("Tổng số món hiện có: " + foodList.size());

        return "success";
    }
    @GetMapping("/food-detail")
    public String foodDetail(@RequestParam("name") String name, Model model) {
        Food found = null;
        for (Food f : FoodController.foodList) {
            if (f.getName().equals(name)) {
                found = f;
                break;
            }
        }
        if (found == null) {
            throw new RuntimeException("Không tìm thấy món ăn!");
        }
        model.addAttribute("food", found);
        return "food-detail";
    }
}

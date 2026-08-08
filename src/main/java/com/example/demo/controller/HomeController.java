package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hello Sunarat Budsabong ");
        model.addAttribute("studentId", "633020425-5");
        return "home"; // ไม่ใช่ path ไฟล์ แค่ "ชื่อ view" เชิงตรรกะเท่านั้น
        
    }
    
    // เพิ่มส่วนนี้สำหรับข้อ 14
    @GetMapping("/about")
    public String about(Model model) {
    model.addAttribute("info", "ชื่อ นางสาวสุนารัตน์ บุษบงค์ รหัส 633020425-5");
    return "about";
}
    
}

package com.example.hn_ks24_cntt3.controller;

import com.example.hn_ks24_cntt3.model.AnimalModel;
import com.example.hn_ks24_cntt3.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Controller
public class AnimalController {
    private final MemberService service;
    public AnimalController(MemberService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("animals", service.getAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("animals", new AnimalModel());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("animals") AnimalModel m, BindingResult result, @RequestParam("file") MultipartFile file) {
        if (result.hasErrors()) return "form";
        if (!file.isEmpty()) {
            try {
                String path = "uploads/" + file.getOriginalFilename();
                file.transferTo(new File(path));
                m.setAnimalImage(file.getOriginalFilename());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        service.save(m);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("animals", service.getById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
    @GetMapping("/find/{id}")
    public String find(@PathVariable Long id){
        service.getById(id);
        return "redirect:/";
    }
}
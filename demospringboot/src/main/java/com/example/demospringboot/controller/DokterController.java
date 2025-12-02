package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Dokter;
import com.example.demospringboot.service.DokterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dokter")
public class DokterController {

    @Autowired
    private DokterService dokterService;

    @GetMapping
    public String listDokters(Model model) {
        List<Dokter> dokters = dokterService.getAllDokters();
        model.addAttribute("dokters", dokters);
        return "dokter/list";
    }

    @GetMapping("/{id}")
    public String getDokterById(@PathVariable int id, Model model) {
        Dokter dokter = dokterService.getDokterById(id);
        model.addAttribute("dokter", dokter);
        return "dokter/detail";
    }

    @PostMapping
    public String addDokter(@ModelAttribute Dokter dokter) {
        dokterService.addDokter(dokter);
        return "redirect:/dokter";
    }

    @PostMapping("/{id}")
    public String updateDokter(@PathVariable int id, @ModelAttribute Dokter dokter) {
        dokterService.updateDokter(id, dokter);
        return "redirect:/dokter";
    }

    @PostMapping("/delete/{id}")
    public String deleteDokter(@PathVariable int id) {
        dokterService.deleteDokter(id);
        return "redirect:/dokter";
    }
}

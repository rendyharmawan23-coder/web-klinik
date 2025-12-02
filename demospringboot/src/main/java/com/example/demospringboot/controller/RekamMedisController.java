package com.example.demospringboot.controller;

import com.example.demospringboot.entity.RekamMedis;
import com.example.demospringboot.service.RekamMedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/rekammedis")
public class RekamMedisController {

    @Autowired
    private RekamMedisService rekamMedisService;

    @GetMapping
    public String listRekamMedis(Model model) {
        List<RekamMedis> rekamMedis = rekamMedisService.getAllRekamMedis();
        model.addAttribute("rekamMedis", rekamMedis);
        return "rekammedis/list";
    }

    @GetMapping("/{id}")
    public String getRekamMedisById(@PathVariable int id, Model model) {
        RekamMedis rekamMedis = rekamMedisService.getRekamMedisById(id);
        model.addAttribute("rekamMedis", rekamMedis);
        return "rekammedis/detail";
    }

    @PostMapping
    public String addRekamMedis(@ModelAttribute RekamMedis rekamMedis) {
        rekamMedisService.addRekamMedis(rekamMedis);
        return "redirect:/rekammedis";
    }

    @PostMapping("/{id}")
    public String updateRekamMedis(@PathVariable int id, @ModelAttribute RekamMedis rekamMedis) {
        rekamMedisService.updateRekamMedis(id, rekamMedis);
        return "redirect:/rekammedis";
    }

    @PostMapping("/delete/{id}")
    public String deleteRekamMedis(@PathVariable int id) {
        rekamMedisService.deleteRekamMedis(id);
        return "redirect:/rekammedis";
    }
}

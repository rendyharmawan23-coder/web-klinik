package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Obat;
import com.example.demospringboot.service.ObatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/obat")
public class ObatController {

    @Autowired
    private ObatService obatService;

    @GetMapping
    public String listObats(Model model) {
        List<Obat> obats = obatService.getAllObats();
        model.addAttribute("obats", obats);
        return "obat/list";
    }

    @GetMapping("/{id}")
    public String getObatById(@PathVariable int id, Model model) {
        Obat obat = obatService.getObatById(id);
        model.addAttribute("obat", obat);
        return "obat/detail";
    }

    @PostMapping
    public String addObat(@ModelAttribute Obat obat) {
        obatService.addObat(obat);
        return "redirect:/obat";
    }

    @PostMapping("/{id}")
    public String updateObat(@PathVariable int id, @ModelAttribute Obat obat) {
        obatService.updateObat(id, obat);
        return "redirect:/obat";
    }

    @PostMapping("/delete/{id}")
    public String deleteObat(@PathVariable int id) {
        obatService.deleteObat(id);
        return "redirect:/obat";
    }
}

package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Dokter;
import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.entity.Pendaftaran;
import com.example.demospringboot.service.DokterService;
import com.example.demospringboot.service.PasienService;
import com.example.demospringboot.service.PendaftaranService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/pendaftaran")
public class PendaftaranController {

    @Autowired
    private PendaftaranService pendaftaranService;

    @Autowired
    private PasienService pasienService;

    @Autowired
    private DokterService dokterService;

    // @GetMapping
    // public String listPendaftaran(Model model) {
    //     List<Pendaftaran> pendaftarans = pendaftaranService.getAllPendaftaran();
    //     model.addAttribute("pendaftarans", pendaftarans);
    //     return "pendaftaran/list";
    // }

    // @GetMapping("/add")
    // public String addPendaftaranForm(Model model) {
    //     model.addAttribute("pendaftaran", new Pendaftaran());
    //     model.addAttribute("pasiens", pasienService.getAllPasiens());
    //     model.addAttribute("dokters", dokterService.getAllDokters());
    //     return "pendaftaran/add";
    // }

    // @PostMapping("/add")
    // public String addPendaftaran(@ModelAttribute Pendaftaran pendaftaran) {
    //     pendaftaran.setTanggalDaftar(LocalDate.now());
    //     pendaftaranService.savePendaftaran(pendaftaran);
    //     return "redirect:/pendaftaran";
    // }

    // @GetMapping("/edit/{id}")
    // public String editPendaftaranForm(@PathVariable int id, Model model) {
    //     Pendaftaran pendaftaran = pendaftaranService.getPendaftaranById(id);
    //     model.addAttribute("pendaftaran", pendaftaran);
    //     model.addAttribute("pasiens", pasienService.getAllPasiens());
    //     model.addAttribute("dokters", dokterService.getAllDokters());
    //     return "pendaftaran/edit";
    // }

    // @PostMapping("/edit/{id}")
    // public String editPendaftaran(@PathVariable int id, @ModelAttribute Pendaftaran pendaftaran) {
    //     pendaftaran.setId(id);
    //     pendaftaranService.savePendaftaran(pendaftaran);
    //     return "redirect:/pendaftaran";
    // }

    // @GetMapping("/delete/{id}")
    // public String deletePendaftaran(@PathVariable int id) {
    //     pendaftaranService.deletePendaftaran(id);
    //     return "redirect:/pendaftaran";
    // }
}

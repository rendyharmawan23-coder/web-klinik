package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Pembayaran;
import com.example.demospringboot.entity.Pendaftaran;
import com.example.demospringboot.service.PembayaranService;
import com.example.demospringboot.service.PendaftaranService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/pembayaran")
public class PembayaranController {

    @Autowired
    private PembayaranService pembayaranService;

    @Autowired
    private PendaftaranService pendaftaranService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pembayarans", pembayaranService.findAll());
        return "pembayaran/list";
    }

    @GetMapping("/tambah")
    public String tambah(Model model) {
        model.addAttribute("pembayaran", new Pembayaran());
        // ✅ SESUAI SERVICE
        model.addAttribute("pendaftaranList", pendaftaranService.getAllPendaftaran());
        return "pembayaran/tambah";
    }

    @PostMapping("/simpan")
    public String simpan(
            @RequestParam("pendaftaranId") int pendaftaranId,
            @ModelAttribute Pembayaran pembayaran
    ) {

        // ✅ SESUAI SERVICE
        Pendaftaran pendaftaran =
                pendaftaranService.getPendaftaranById(pendaftaranId);

        pembayaran.setPendaftaran(pendaftaran);
        pembayaran.setTanggal(LocalDate.now());

        pembayaranService.save(pembayaran);

        return "redirect:/pembayaran";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable("id") int id) {
        pembayaranService.deleteById(id);
        return "redirect:/pembayaran";
    }
}

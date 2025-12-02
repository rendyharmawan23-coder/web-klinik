package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Admin;
import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.entity.Pendaftaran;
import com.example.demospringboot.repository.DokterRepository;
import com.example.demospringboot.entity.Dokter;
import com.example.demospringboot.entity.Obat;
import com.example.demospringboot.service.AdminService;
import com.example.demospringboot.service.DokterService;
import com.example.demospringboot.service.PasienService;
import com.example.demospringboot.service.PendaftaranService;
import com.example.demospringboot.repository.ObatRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private PasienService pasienService;

    @Autowired
    private PendaftaranService pendaftaranService;

    @Autowired
    private DokterService dokterService;

    @Autowired
    private DokterRepository dokterRepository;

    @Autowired
    private ObatRepository obatRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/pasien")
    public String listPasien(Model model) {
        // Ambil daftar pasien dari service atau repository
        List<Pasien> pasiens = pasienService.getAllPasiens(); // Misalnya, service untuk mengambil semua data pasien

        // Masukkan daftar pasien ke dalam model
        model.addAttribute("pasiens", pasiens);

        return "admin/pasien"; // Mengembalikan nama template yang sesuai
    }


    @GetMapping
    public String listAdmins(Model model) {
        List<Admin> admins = adminService.getAllAdmins();
        model.addAttribute("admins", admins);
        return "admin/list";
    }

    @GetMapping("/{id}")
    public String getAdminById(@PathVariable int id, Model model) {
        Admin admin = adminService.getAdminById(id);
        model.addAttribute("admin", admin);
        return "admin/detail";
    }

    @PostMapping
    public String addAdmin(@ModelAttribute Admin admin) {
        adminService.addAdmin(admin);
        return "redirect:/admin";
    }

    @PostMapping("/{id}")
    public String updateAdmin(@PathVariable int id, @ModelAttribute Admin admin) {
        adminService.updateAdmin(id, admin);
        return "redirect:/admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable int id) {
        adminService.deleteAdmin(id);
        return "redirect:/admin";
    }

    // Controller method to delete a patient by id
    @GetMapping("/pasien/delete/{id}")
    public String deletePasien(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            // Hapus pasien berdasarkan ID
            pasienService.deletePasien(id);

            // Menambahkan pesan sukses untuk ditampilkan di halaman
            redirectAttributes.addFlashAttribute("message", "Pasien berhasil dihapus.");
        } catch (Exception e) {
            // Menambahkan pesan error jika terjadi masalah
            redirectAttributes.addFlashAttribute("error", "Gagal menghapus pasien.");
        }

        return "redirect:/admin/pasien"; // Redirect kembali ke halaman daftar pasien
    }

    // Show form for adding new pasien
    @GetMapping("/pasien/add")
    public String showAddPasienForm(Model model) {
        model.addAttribute("pasien", new Pasien());
        return "admin/tambah-pasien";
    }

    @PostMapping("/pasien/save")
    public String savePasien(@ModelAttribute Pasien pasien, RedirectAttributes redirectAttributes) {
        try {
            // Enkripsi password sebelum menyimpan
            String encryptedPassword = passwordEncoder.encode(pasien.getPassword());
            pasien.setPassword(encryptedPassword);

            pasienService.addPasien(pasien);
            redirectAttributes.addFlashAttribute("message", "Pasien berhasil ditambahkan.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Gagal menambahkan pasien.");
        }
        return "redirect:/admin/pasien";
    }

    // Show form for editing pasien
    @GetMapping("/pasien/edit/{id}")
    public String showEditPasienForm(@PathVariable int id, Model model) {
        Pasien pasien = pasienService.getPasienById(id);
        if (pasien != null) {
            model.addAttribute("pasien", pasien);
            return "admin/edit-pasien";
        }
        return "redirect:/admin/pasien"; // Redirect if pasien not found
    }

    @PostMapping("/pasien/update")
    public String updatePasien(@RequestParam int id, @ModelAttribute Pasien pasien, RedirectAttributes redirectAttributes) {
        try {
            // Enkripsi password jika di-update
            String encryptedPassword = passwordEncoder.encode(pasien.getPassword());
            pasien.setPassword(encryptedPassword);

            pasienService.updatePasien(id, pasien);
            redirectAttributes.addFlashAttribute("message", "Pasien berhasil diperbarui.");
        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Gagal memperbarui pasien.");
        }
        return "redirect:/admin/pasien";
    }

    
    @GetMapping("/pendaftaran")
    public String listPendaftaran(Model model) {
        List<Pendaftaran> pendaftarans = pendaftaranService.getAllPendaftaran();
        model.addAttribute("pendaftarans", pendaftarans);
        return "admin/pendaftaran";
    }

    @GetMapping("/pendaftaran/add")
    public String addPendaftaranForm(Model model) {
        model.addAttribute("pendaftaran", new Pendaftaran());
        model.addAttribute("pasiens", pasienService.getAllPasiens());
        model.addAttribute("dokters", dokterService.getAllDokters());
        return "admin/tambah-pendaftaran";
    }

    @PostMapping("/pendaftaran/save")
    public String addPendaftaran(@RequestParam("dokterId") int dokterId,
                                @RequestParam("pasienId") int pasienId,
                                @ModelAttribute Pendaftaran pendaftaran, 
                                @RequestParam String tanggalDaftar,
                                @RequestParam String diagnosa) {
        // Set Dokter dan Pasien berdasarkan ID dari form
        Dokter dokter = dokterService.getDokterById(dokterId);
        Pasien pasien = pasienService.getPasienById(pasienId);

        // Konversi tanggalDaftar ke LocalDate jika perlu
        LocalDate tanggal = LocalDate.parse(tanggalDaftar);

        pendaftaran.setDokter(dokter);
        pendaftaran.setPasien(pasien);
        pendaftaran.setDiagnosa(diagnosa);
        pendaftaran.setTanggalDaftar(tanggal);

        // Simpan data pendaftaran
        pendaftaranService.savePendaftaran(pendaftaran);

        return "redirect:/admin/pendaftaran";
    }


    @GetMapping("/pendaftaran/edit/{id}")
    public String editPendaftaranForm(@PathVariable int id, Model model) {
        Pendaftaran pendaftaran = pendaftaranService.getPendaftaranById(id);
        model.addAttribute("pendaftaran", pendaftaran);
        model.addAttribute("pasiens", pasienService.getAllPasiens());
        model.addAttribute("dokters", dokterService.getAllDokters());
        return "/admin/edit-pendaftaran";
    }

    @PostMapping("/pendaftaran/update")
    public String editPendaftaran(@RequestParam("id") int id,
                                @RequestParam("dokterId") int dokterId,
                                @RequestParam("pasienId") int pasienId,
                                @ModelAttribute Pendaftaran pendaftaran, 
                                @RequestParam String tanggalDaftar,
                                @RequestParam String diagnosa) {
        // Cari Dokter dan Pasien berdasarkan ID
        Dokter dokter = dokterService.getDokterById(dokterId);
        Pasien pasien = pasienService.getPasienById(pasienId);

        // Konversi tanggalDaftar ke LocalDate jika perlu
        LocalDate tanggal = LocalDate.parse(tanggalDaftar);

        // Atur properti Pendaftaran
        pendaftaran.setId(id);
        pendaftaran.setDokter(dokter);
        pendaftaran.setPasien(pasien);
        pendaftaran.setDiagnosa(diagnosa);
        pendaftaran.setTanggalDaftar(tanggal);

        // Simpan data yang telah diperbarui
        pendaftaranService.savePendaftaran(pendaftaran);

        return "redirect:/admin/pendaftaran";
    }

    @GetMapping("/pendaftaran/delete/{id}")
    public String deletePendaftaran(@PathVariable int id) {
        pendaftaranService.deletePendaftaran(id);
        return "redirect:/admin/pendaftaran";
    }

    @GetMapping("/dokter")
    public String kelolaDokter(Model model) {
        // Mendapatkan daftar dokter dari database
        List<Dokter> dokterList = dokterRepository.findAll();
        model.addAttribute("dokters", dokterList);
        return "admin/dokter"; // Nama halaman untuk mengelola dokter
    }

    // Show the form to add a new doctor
    @GetMapping("/dokter/add")
    public String showFormDokter(Model model) {
        model.addAttribute("dokter", new Dokter());
        return "admin/tambah-dokter"; // Return the "Tambah Dokter" form view
    }

    // Save the new doctor
    @PostMapping("/dokter/save")
    public String saveDokter(@ModelAttribute("dokter") Dokter dokter, Model model) {
        try {
            dokterRepository.save(dokter);
            model.addAttribute("message", "Dokter berhasil ditambahkan.");
        } catch (Exception e) {
            model.addAttribute("error", "Terjadi kesalahan saat menambahkan dokter.");
        }
        return "redirect:/admin/dokter"; // Redirect to the add form with a success or error message
    }

    // Show the form to edit an existing doctor
    @GetMapping("/dokter/edit/{id}")
    public String showEditFormDokter(@PathVariable("id") int id, Model model) {
        Optional<Dokter> dokter = dokterRepository.findById(id);
        
        if (dokter.isPresent()) {
            model.addAttribute("dokter", dokter.get());
        } else {
            model.addAttribute("error", "Dokter tidak ditemukan.");
        }
        return "admin/edit-dokter";
    }


    @PostMapping("/dokter/update")
    public String updateDokter(@RequestParam int id, @ModelAttribute Dokter dokter, RedirectAttributes redirectAttributes) {
        try {
            dokterService.updateDokter(id, dokter); // Assuming you have dokterService with updateDokter method
            redirectAttributes.addFlashAttribute("message", "Dokter berhasil diperbarui.");
        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Gagal memperbarui dokter.");
        }
        return "redirect:/admin/dokter"; // Redirect to the list of doctors page
    }

    // Delete a doctor
    @GetMapping("/dokter/delete/{id}")
    public String deleteDokter(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            dokterRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Dokter berhasil dihapus.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Gagal menghapus dokter.");
        }
        return "redirect:/admin/dokter";
    }

    @GetMapping("/obat")
    public String showObatList(Model model) {
        List<Obat> dokters = obatRepository.findAll();
        model.addAttribute("obats", dokters);
        return "admin/obat";
    }

    // Show the form to add a new obat
    @GetMapping("/obat/add")
    public String showAddForm(Model model) {
        model.addAttribute("obat", new Obat());
        return "admin/tambah-obat";
    }

    // Save a new obat
    @PostMapping("/obat/save")
    public String saveObat(@ModelAttribute Obat obat) {
        obatRepository.save(obat);
        return "redirect:/admin/obat";
    }

    // Show the form to edit an existing obat
    @GetMapping("/obat/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Optional<Obat> obat = obatRepository.findById(id);
        if (obat.isPresent()) {
            model.addAttribute("obat", obat.get());
            return "admin/edit-obat";
        } else {
            model.addAttribute("error", "Obat tidak ditemukan.");
            return "admin/obat";
        }
    }

    // Update an existing obat
    @PostMapping("/obat/update")
    public String updateObat(@ModelAttribute Obat obat) {
        obatRepository.save(obat);
        return "redirect:/admin/obat";
    }

    // Delete an obat
    @GetMapping("/obat/delete/{id}")
    public String deleteObat(@PathVariable("id") int id) {
        obatRepository.deleteById(id);
        return "redirect:/admin/obat";
    }
}

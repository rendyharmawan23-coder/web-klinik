package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Dokter;
import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.entity.PasienDetails;
import com.example.demospringboot.entity.Pendaftaran;
import com.example.demospringboot.service.DokterService;
import com.example.demospringboot.service.PasienService;
import com.example.demospringboot.service.PendaftaranService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demospringboot.repository.PasienRepository;
import com.example.demospringboot.repository.PendaftaranRepository;

import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
@RequestMapping("/pasien")
public class PasienController {

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);

    @Autowired
    private PasienService pasienService;

    @Autowired
    private PendaftaranService pendaftaranService;

    @Autowired
    private DokterService dokterService;

    @Autowired
    private PasienRepository pasienRepository;

    @Autowired
    private PendaftaranRepository pendaftaranRepository;

    @GetMapping("/dashboard")
    public String dashboardPasien() {
        return "pasien/dashboard";
    }

    @GetMapping
    public String listPasien(Model model) {
        List<Pasien> pasiens = pasienService.getAllPasiens();
        model.addAttribute("pasiens", pasiens);
        return "pasien/list";
    }

    @GetMapping("/{id}")
    public String detailPasien(@PathVariable("id") int id, Model model) {
        Pasien pasien = pasienService.getPasienById(id);
        model.addAttribute("pasien", pasien);
        return "pasien/detail";
    }

    @PostMapping("/add")
    public String addPasien(@ModelAttribute("pasien") Pasien pasien) {
        pasienService.addPasien(pasien);
        return "redirect:/pasien";
    }

    @PostMapping("/edit/{id}")
    public String editPasien(@PathVariable("id") int id, @ModelAttribute("pasien") Pasien pasien) {
        pasienService.updatePasien(id, pasien);
        return "redirect:/pasien";
    }

    @PostMapping("/delete/{id}")
    public String deletePasien(@PathVariable("id") int id) {
        pasienService.deletePasien(id);
        return "redirect:/pasien";
    }

    @GetMapping("/pendaftaran")
    public String pasienDashboard(Model model) {
        // Mendapatkan Pasien yang sedang login
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        logger.debug("Authentication: {}", authentication);

        // Get the principal object from the authentication context
        Object principal = authentication.getPrincipal();

        logger.debug("Principal: {}", principal);
        
        if (principal instanceof PasienDetails) {  // Check if principal is of type PasienDetails
            PasienDetails pasienDetails = (PasienDetails) principal; // Cast to PasienDetails object
            Pasien currentPasien = pasienDetails.getPasien(); // Get Pasien object from PasienDetails
            String email = currentPasien.getEmail(); // Extract email from Pasien object
            logger.debug("Pasien email: {}", email); // Log the email
            model.addAttribute("email", email); // Add email to the model to be used in the view
            
            // Mendapatkan pasien berdasarkan email
            Pasien pasien = pasienRepository.findByEmail(email)
                    .orElseThrow(() -> new IllegalArgumentException("Pasien not found"));

            logger.debug("Pasien: {}", pasien);

            logger.debug("Pasien ID: {}", pasien.getId());

            // Mendapatkan daftar pendaftaran berdasarkan id pasien
            List<Pendaftaran> pendaftaranList = pendaftaranRepository.findByPasienId(pasien.getId());
            model.addAttribute("pendaftaranList", pendaftaranList);
            
        }

        return "pasien/pendaftaran"; // Halaman dengan data pendaftaran
    }
    
    @GetMapping("/pendaftaran/add")
    public String addPendaftaranForm(Model model) {
        model.addAttribute("pendaftaran", new Pendaftaran());
        model.addAttribute("pasiens", pasienService.getAllPasiens());
        model.addAttribute("dokters", dokterService.getAllDokters());
        return "pasien/tambah-pendaftaran";
    }

    @PostMapping("/pendaftaran/save")
    public String addPendaftaran(@RequestParam("dokterId") int dokterId,
                                @ModelAttribute Pendaftaran pendaftaran, @RequestParam String tanggalDaftar) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); 

        Pasien pasienLogin = pasienService.findByEmail(username).orElseThrow(() -> new RuntimeException("Pasien not found"));

        Dokter dokter = dokterService.getDokterById(dokterId);
                                    
        LocalDate tanggal = LocalDate.parse(tanggalDaftar);  

        pendaftaran.setDokter(dokter);
        pendaftaran.setPasien(pasienLogin);  
        pendaftaran.setTanggalDaftar(tanggal);


        pendaftaranService.savePendaftaran(pendaftaran);

        return "redirect:/pasien/pendaftaran"; 
    }

    @GetMapping("/pendaftaran/edit/{id}")
    public String editPendaftaranForm(@PathVariable int id, Model model) {
        Pendaftaran pendaftaran = pendaftaranService.getPendaftaranById(id);
        model.addAttribute("pendaftaran", pendaftaran);
        model.addAttribute("pasiens", pasienService.getAllPasiens());
        model.addAttribute("dokters", dokterService.getAllDokters());
        return "/pasien/edit-pendaftaran";
    }

    @PostMapping("/pendaftaran/update")
    public String updatePendaftaran(@ModelAttribute Pendaftaran pendaftaran, @RequestParam int dokterId, @RequestParam String tanggalDaftar, Model model) {

        Pendaftaran pendaftaranToUpdate = pendaftaranService.getPendaftaranById(pendaftaran.getId());
    
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); 
    
        Pasien pasienLogin = pasienService.findByEmail(username).orElseThrow(() -> new RuntimeException("Pasien not found"));
    
        if (pendaftaranToUpdate.getPasien() == null || pendaftaranToUpdate.getPasien().getId() != pasienLogin.getId()) {
            throw new RuntimeException("Pendaftaran tidak ditemukan untuk pasien ini");
        }
    
        Dokter dokter = dokterService.getDokterById(dokterId); 
    
        LocalDate tanggal = LocalDate.parse(tanggalDaftar); 
    
        pendaftaranToUpdate.setDokter(dokter);  
        pendaftaranToUpdate.setTanggalDaftar(tanggal); 
        pendaftaranToUpdate.setDiagnosa(pendaftaran.getDiagnosa()); 
    
        pendaftaranService.savePendaftaran(pendaftaranToUpdate);
    
        model.addAttribute("pendaftaran", pendaftaranToUpdate);
        model.addAttribute("dokters", dokterService.getAllDokters());
        model.addAttribute("pasienLogin", pasienLogin); 
        return "redirect:/pasien/pendaftaran";
    }
    

    @GetMapping("/pendaftaran/delete/{id}")
    public String deletePendaftaran(@PathVariable int id) {
        pendaftaranService.deletePendaftaran(id);
        return "redirect:/pasien/pendaftaran";
    }
}

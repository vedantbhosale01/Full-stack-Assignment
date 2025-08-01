package eCommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import eCommerce.entity.Admin;
import eCommerce.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping
    public List<Admin> getAllAdmins(){

        return adminService.getAllAdmins();
        
    }

    @GetMapping("/{id}")
    public Admin getAdminById(Long id){

        Admin admin = adminService.getAdminById(id);

        return admin;
    }

    @PostMapping
    public String addAdmin(@RequestBody Admin admin){

        adminService.addAdmin(admin);

        return "admin addes successfully";
    }

    @PutMapping("/{id}")
    public String updateAdmin(Long id, Admin admin){

        adminService.updateAdmin(admin);

        return "admin with " + admin.getId() + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteAdmin(@PathVariable Long id){

        adminService.deleteAdmin(id);

        return "admin with " + id + " deleted successfully";
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginAdmin(@RequestParam String email, @RequestParam String password){
        boolean status = adminService.verifyCredentials(email, password);

        if (status) {
            return ResponseEntity.ok("Admin login successfully");
        }
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
}

    
}

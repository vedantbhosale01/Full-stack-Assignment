package eCommerce.service;

import java.util.List;
import java.util.Optional;

// import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eCommerce.entity.Admin;
import eCommerce.repository.AdminRepo;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public List<Admin> getAllAdmins(){
        return adminRepo.findAll();
    }

    public Admin getAdminById(Long id){
        return adminRepo.findById(id).orElseThrow(() -> new RuntimeException("Admin with this " + id + " not found"));
    }

    public Admin addAdmin(Admin admin){

        adminRepo.save(admin);
        return admin;
    }

    public void updateAdmin(Admin admin) {
		Admin uAdmin = adminRepo.findById(admin.getId()).orElseThrow(() -> new RuntimeException("Admin with this " + admin.getId() + " not found"));

        uAdmin.setEmail(admin.getEmail());
        uAdmin.setName(admin.getName());
        uAdmin.setPassword(admin.getPassword());

        adminRepo.save(uAdmin);
    }
    
    public void deleteAdmin(Long id){

        adminRepo.deleteById(id);
    }

    public boolean verifyCredentials(String email, String password) {
        
    Optional<Admin> optionalAdmin = adminRepo.findByEmail(email);
    
    if (optionalAdmin.isEmpty()) {
        System.out.println("No admin found with email: " + email);
        return false;
    }

    Admin admin = optionalAdmin.get();
    return admin.getPassword().equals(password);
}
}
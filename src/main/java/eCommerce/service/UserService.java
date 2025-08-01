package eCommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eCommerce.entity.User;
import eCommerce.repository.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public List<User> getAllusers(){
        
        return userRepo.findAll();
    }

    public User getUserById(Long id){
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
    }

    public void updateUser(User user, Long id) {
		User user2 = userRepo.findById(user.getId()).orElseThrow(() -> new RuntimeException("User with id " + user.getId() + " not found"));

		user2.setName(user.getName());
		user2.setEmail(user.getEmail());
		user2.setPassword(user.getPassword());


		userRepo.save(user2);
	}

    public void deleteUser(Long id) {
		userRepo.findById(id).orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
		userRepo.deleteById(id);
	}
  
  public void createUser(User user) {
		userRepo.save(user);
	}

    public User findUserByEmail(String email) {
		return userRepo.findByEmail(email);
	}

    public boolean verifyCredentials(String email, String password) {
		User User = userRepo.findByEmail(email);
		if (User.getPassword().equals(password)) {
			return true;
		}
		
		return false;
    }
    
}

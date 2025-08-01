package eCommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import eCommerce.entity.Message;

public interface ContactRepo extends JpaRepository<Message, Long>{

    
}

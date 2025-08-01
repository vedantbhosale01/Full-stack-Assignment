package eCommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import eCommerce.entity.Message;
import eCommerce.service.ContactService;

@RestController
public class ContactController {

    @Autowired
	private ContactService contactService;
	
	@PostMapping("/send/message")
	public String sendMessage(Message message, Model model) {
		contactService.createMessage(message);
		model.addAttribute("confirmation", "Your message has been successfully sent!!");
		
		return "ContactUs";
	}

    
}
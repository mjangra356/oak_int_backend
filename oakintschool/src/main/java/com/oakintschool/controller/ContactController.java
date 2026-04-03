package com.oakintschool.controller;

import com.oakintschool.entity.ContactMessage;
import com.oakintschool.service.ContactService;
import org.springframework.web.bind.annotation.*;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
@Slf4j
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ContactMessage saveMessage(@RequestBody ContactMessage message) {
        log.info("Received contact message from: {}", message.getEmail());
        return contactService.saveMessage(message);
    }
}

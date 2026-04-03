package com.oakintschool.service;

import com.oakintschool.entity.ContactMessage;
import com.oakintschool.repository.ContactRepository;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public ContactMessage saveMessage(ContactMessage message) {
        log.debug("Saving contact message to repository");
        return contactRepository.save(message);
    }
}

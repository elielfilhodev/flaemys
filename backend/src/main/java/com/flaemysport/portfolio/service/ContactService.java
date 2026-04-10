package com.flaemysport.portfolio.service;

import com.flaemysport.portfolio.dto.contact.ContactRequest;
import com.flaemysport.portfolio.entity.ContactMessage;
import com.flaemysport.portfolio.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactService(ContactMessageRepository contactMessageRepository) {
        this.contactMessageRepository = contactMessageRepository;
    }

    @Transactional
    public void submit(ContactRequest req) {
        ContactMessage m = ContactMessage.builder()
                .name(req.name())
                .email(req.email())
                .message(req.message())
                .build();
        contactMessageRepository.save(m);
    }
}

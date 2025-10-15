package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.SupportTicketRequest;
import com.ra.base_spring_boot.dto.resp.SupportTicketResponse;
import com.ra.base_spring_boot.model.SupportTicket;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.constants.SupportStatus;
import com.ra.base_spring_boot.repository.SupportTicketRepository;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.SupportTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupportTicketServiceImpl implements SupportTicketService {
    private final SupportTicketRepository supportTicketRepository;
    private final IUserService iUserService;

    public SupportTicketResponse create(SupportTicketRequest supportTicketRequest) {
        User supportTicketRequestUser = iUserService.getAuthenticatedUser().getUser();
        SupportTicket supportTicket = SupportTicket.builder()
                .user(supportTicketRequestUser)
                .description(supportTicketRequest.getDescription())
                .priority(supportTicketRequest.getPriority())
                .status(SupportStatus.OPEN)
                .build();
        SupportTicket saved = supportTicketRepository.save(supportTicket);
        return SupportTicketResponse.builder()
                .id(saved.getId())
                .subject(saved.getSubject())
                .description(saved.getDescription())
                .priority(saved.getPriority())
                .status(saved.getStatus())
                .createdAt(saved.getCreatedDate().toString())
                .build();
    }
}

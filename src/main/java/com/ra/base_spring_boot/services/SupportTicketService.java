package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.SupportTicketRequest;
import com.ra.base_spring_boot.dto.resp.SupportTicketResponse;

public interface SupportTicketService {
    SupportTicketResponse create(SupportTicketRequest supportTicketRequest);
}

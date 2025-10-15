package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.FeedbackRequest;
import com.ra.base_spring_boot.model.Appointment;
import com.ra.base_spring_boot.model.Feedback;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.FeedbackRepository;
import com.ra.base_spring_boot.services.AppointmentService;
import com.ra.base_spring_boot.services.FeedbackService;
import com.ra.base_spring_boot.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {
    private final FeedbackRepository feedbackRepository;
    private final IUserService userService;
    private final AppointmentService appointmentService;

    public Feedback create(FeedbackRequest feedbackRequest) {
        User sender = userService.getAuthenticatedUser().getUser();
        User receiver = userService.findById(sender.getId());
        Appointment appointment = appointmentService.findById(feedbackRequest.getAppointmentId());
        Feedback feedback = Feedback.builder()
                .sender(sender)
                .receiver(receiver)
                .content(feedbackRequest.getContent())
                .rating(feedbackRequest.getRating())
                .anonymous(feedbackRequest.getAnonymous())
                .appointment(appointment)
                .build();
        return feedbackRepository.save(feedback);
    }

}

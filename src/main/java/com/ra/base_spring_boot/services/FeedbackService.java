package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.FeedbackRequest;
import com.ra.base_spring_boot.model.Feedback;

public interface FeedbackService {
    Feedback create(FeedbackRequest feedbackRequest);
}

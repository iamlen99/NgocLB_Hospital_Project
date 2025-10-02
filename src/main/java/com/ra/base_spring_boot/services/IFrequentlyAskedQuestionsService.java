package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.model.FrequentlyAskedQuestions;
import org.springframework.data.domain.Page;

public interface IFrequentlyAskedQuestionsService {
    FrequentlyAskedQuestions findById(Long id);
    FrequentlyAskedQuestions post(FrequentlyAskedQuestions frequentlyAskedQuestions);
    Page<FrequentlyAskedQuestions> findAll(int page, int size);
}

package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.model.FrequentlyAskedQuestions;
import com.ra.base_spring_boot.repository.FrequentlyAskedQuestionsRepository;
import com.ra.base_spring_boot.services.FrequentlyAskedQuestionsService;
import com.ra.base_spring_boot.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FrequentlyAskedQuestionsImpl implements FrequentlyAskedQuestionsService {
    @Autowired
    private FrequentlyAskedQuestionsRepository iFrequentlyAskedQuestionsRepository;
    @Autowired
    private UserService iUserService;

    public FrequentlyAskedQuestions findById(Long id) {
        return iFrequentlyAskedQuestionsRepository.findById(id).orElseThrow(()->new RuntimeException("FrequentlyAskedQuestions not found!"));
    }

    public FrequentlyAskedQuestions post(FrequentlyAskedQuestions frequentlyAskedQuestions) {
        frequentlyAskedQuestions.setUser(iUserService.getAuthenticatedUser().getUser());
        frequentlyAskedQuestions.setPostTime(LocalDateTime.now());
        return iFrequentlyAskedQuestionsRepository.save(frequentlyAskedQuestions);
    }

    public Page<FrequentlyAskedQuestions> findAll(int page, int size) {
        return iFrequentlyAskedQuestionsRepository.findAll(PageRequest.of(page, size));
    }
}

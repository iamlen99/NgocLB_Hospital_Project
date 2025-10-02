package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.model.FrequentlyAskedQuestions;
import com.ra.base_spring_boot.repository.IFrequentlyAskedQuestionsRepository;
import com.ra.base_spring_boot.services.IFrequentlyAskedQuestionsService;
import com.ra.base_spring_boot.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FrequentlyAskedQuestionsImpl implements IFrequentlyAskedQuestionsService {
    @Autowired
    private IFrequentlyAskedQuestionsRepository iFrequentlyAskedQuestionsRepository;
    @Autowired
    private IUserService  iUserService;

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

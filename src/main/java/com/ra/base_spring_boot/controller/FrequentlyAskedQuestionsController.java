package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.model.FrequentlyAskedQuestions;
import com.ra.base_spring_boot.services.IFrequentlyAskedQuestionsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
public class FrequentlyAskedQuestionsController {
    @Autowired
    private IFrequentlyAskedQuestionsService frequentlyAskedQuestionsService;

    @PostMapping("/contact")
    public ResponseEntity<?> postQuestion(@Valid @RequestBody FrequentlyAskedQuestions frequentlyAskedQuestions) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .data(frequentlyAskedQuestionsService.post(frequentlyAskedQuestions))
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @GetMapping("/faqs")
    public ResponseEntity<?> getFrequentlyAskedQuestions(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(frequentlyAskedQuestionsService.findAll(page, size))
                        .build()
        );
    }
}

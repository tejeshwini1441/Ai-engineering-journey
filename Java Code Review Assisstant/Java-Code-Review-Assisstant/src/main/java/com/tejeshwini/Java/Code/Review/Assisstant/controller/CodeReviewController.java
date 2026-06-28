package com.tejeshwini.Java.Code.Review.Assisstant.controller;

import com.tejeshwini.Java.Code.Review.Assisstant.model.CodeReview;
import com.tejeshwini.Java.Code.Review.Assisstant.service.AiCodeReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/code-review")
public class CodeReviewController {

    private final AiCodeReviewService aiCodeReviewService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public CodeReview getCodeReview(@RequestBody String code) {
        return aiCodeReviewService.codeReview(code);
    }
}

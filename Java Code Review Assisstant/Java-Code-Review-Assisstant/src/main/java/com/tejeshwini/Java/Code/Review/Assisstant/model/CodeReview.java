package com.tejeshwini.Java.Code.Review.Assisstant.model;

import com.tejeshwini.Java.Code.Review.Assisstant.enums.CodeQuality;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodeReview {
    private Integer CodeRating;
    private CodeQuality codeQuality;
    private String timeComplexity;
    private String spaceComplexity;
    private List<ReviewIssue> bugs;
    private List<ReviewIssue> improvement;
    private String codeSummary;
    private List<String> bestPracticesVoilated;

}

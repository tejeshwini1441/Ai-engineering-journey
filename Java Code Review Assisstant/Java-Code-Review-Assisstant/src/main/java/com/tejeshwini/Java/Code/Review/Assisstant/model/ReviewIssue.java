package com.tejeshwini.Java.Code.Review.Assisstant.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewIssue {
    private String title;
    private String description;
    private Integer lineNo;
    private String error;
    private String fix;
}

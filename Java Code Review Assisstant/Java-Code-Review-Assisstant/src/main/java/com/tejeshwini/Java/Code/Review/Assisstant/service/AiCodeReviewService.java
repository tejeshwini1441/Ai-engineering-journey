package com.tejeshwini.Java.Code.Review.Assisstant.service;

import com.tejeshwini.Java.Code.Review.Assisstant.llmSystemPrompt.PromptUtil;
import com.tejeshwini.Java.Code.Review.Assisstant.model.CodeReview;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level= AccessLevel.PRIVATE, makeFinal=true)
public class AiCodeReviewService {

    private final ChatClient chatClient;
    private final PromptUtil promptUtil;

    public AiCodeReviewService(ChatModel chatModel, PromptUtil promptUtil) {
        this.chatClient = ChatClient.builder(chatModel).build();
        this.promptUtil = promptUtil;
    }

    public String chat(String input){
        return chatClient.prompt()
                .user(input)
                .call()
                .content();
    }

    public CodeReview codeReview(String input1) {
        return chatClient.prompt()
                .system(promptUtil.toString())
                .user(input1)
                .call()
                .entity(CodeReview.class);
    }
}

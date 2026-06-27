package Smart_CLI_Q.A_Bot.demo;

import Smart_CLI_Q.A_Bot.demo.persona.PersonaConfig;
import Smart_CLI_Q.A_Bot.demo.persona.PersonaFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {
    private final ChatClient chatClient;
    private final ConversationHistory conversationHistory;
    private final PersonaFactory personaFactory;

    public ChatService(ChatModel chatModel, ConversationHistory conversationHistory, PersonaFactory personaFactory) {
        this.chatClient = ChatClient.builder(chatModel).build();
        this.conversationHistory = conversationHistory;
        this.personaFactory = personaFactory;
    }

    public String chat(String input) {
        if (input == null) return "input cant be null";

        String context = conversationHistory.previousContext();

//        return chatClient.prompt()
//                .user("previous context"+ context + " curr prompt"+ input)
//                .call()
//                .content();

        Flux<String> stream = chatClient.prompt()
                .user("previous context " + context + " curr prompt " + input)
                .stream()
                .content();

        stream.doOnNext(token -> {
                    System.out.println(token);
                })
                .blockLast();

        return stream.toString();
    }

    public String chat1(String input, String persona) {

        if (input == null) {
            return "Input can't be null";
        }

        String context = conversationHistory.previousContext();
        StringBuilder response = new StringBuilder();

        PersonaConfig strategy = personaFactory.getPersona(persona);

        chatClient.prompt()
                .system(strategy.getSystemPrompt())
                .user("Previous Context:\n" + context +
                        "\n\nCurrent Prompt:\n" + input)
                .stream()
                .content()
                .doOnNext(token -> {
                    System.out.print(token);
                    response.append(token);
                })
                .blockLast();

        return response.toString();
    }
}
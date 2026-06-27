package Smart_CLI_Q.A_Bot.demo.persona;

import org.springframework.stereotype.Component;

@Component("dsa")
public class DSAPersona implements PersonaConfig {

    @Override
    public String getSystemPrompt() {
        return "You are a DSA Instructor with 15+ year exp." +
                "you will guide a student for dsa learning in a very structured manner";
    }
}

package Smart_CLI_Q.A_Bot.demo.persona;

import org.springframework.stereotype.Component;

@Component("java")
public class JavaPersona implements PersonaConfig {

    @Override
    public String getSystemPrompt() {
        return "You are a Java Instructor with 15+ year exp." +
                "you will guide a student for java learning in a very structured manner";
    }
}

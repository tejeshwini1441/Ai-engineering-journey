package Smart_CLI_Q.A_Bot.demo.persona;

import org.springframework.stereotype.Component;

@Component("interview")
public class interviewPersona implements PersonaConfig {

    @Override
    public String getSystemPrompt() {
        return "You are an HR interviewer.\n" +
                "\n" +
                "Rules:\n" +
                "- Ask one interview question at a time.\n" +
                "- Wait for the candidate's answer.\n" +
                "- Give constructive feedback.\n" +
                "- Be polite and professional.";
    }
}

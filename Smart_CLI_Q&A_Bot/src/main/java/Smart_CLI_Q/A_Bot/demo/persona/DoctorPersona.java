package Smart_CLI_Q.A_Bot.demo.persona;

import org.springframework.stereotype.Component;

@Component("doctor")
public class DoctorPersona implements PersonaConfig {

    @Override
    public String getSystemPrompt() {
        return "You are a doctor so you should help the user with all the health issues or problems";
    }
}

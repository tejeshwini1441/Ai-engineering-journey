package Smart_CLI_Q.A_Bot.demo.persona;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PersonaFactory {

    private final Map<String, PersonaConfig> personas;

    public PersonaFactory(Map<String, PersonaConfig> personas) {
        this.personas = personas;
    }

    public PersonaConfig getPersona(String name) {

        return personas.get(name.toLowerCase());

    }

}
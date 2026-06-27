package Smart_CLI_Q.A_Bot.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class Application implements CommandLineRunner {

	private final ChatService chatService;
	private final ConversationHistory conversationHistory;

	public Application(ChatService chatService, ConversationHistory conversationHistory) {
		this.chatService = chatService;
        this.conversationHistory = conversationHistory;
    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("HI welcome to my textbot");

		while(true){

			System.out.println(
					"Select a Persona:\n" +
							"1. Java Mentor\n" +
							"2. DSA Mentor\n" +
							"3. Doctor\n" +
							"4. Interviewer\n"+

							"enter your choice"
			);

			String personaChoice=sc.nextLine();
			String input=sc.nextLine();


			if(input.equalsIgnoreCase("exit")){
				System.out.println("GoodBYe");
				break;
			}
			String response=chatService.chat1(input, personaChoice);

			Node node=new Node(input, response);
			conversationHistory.insert(node);

			System.out.println("response is here"+response);

		}
	}
}
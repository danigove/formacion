package crud.springboot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SpringbootThymeleafCrudWebAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootThymeleafCrudWebAppApplication.class, args);
	}
	
	  @Bean
	    public CommandLineRunner generatePassword(PasswordEncoder encoder) {
	        return args -> {
	            System.out.println("BCrypt generado: " + encoder.encode("1234"));
	        };
	    }

}

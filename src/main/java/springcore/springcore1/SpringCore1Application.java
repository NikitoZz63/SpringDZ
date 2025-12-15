package springcore.springcore1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringCore1Application {

    public static void main(String[] args) {

        var context = SpringApplication.run(SpringCore1Application.class, args);

        UserService service = context.getBean(UserService.class);
        service.hello();

        EmailService emailService = context.getBean(EmailService.class, args);
        emailService.hello();

    }




}

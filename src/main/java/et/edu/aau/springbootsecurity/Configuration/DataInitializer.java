package et.edu.aau.springbootsecurity.Configuration;

import et.edu.aau.springbootsecurity.Entity.AppUser;
import et.edu.aau.springbootsecurity.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUser(
            UserRepository repo,
            PasswordEncoder encoder){

        return args -> {

            if(repo.findByUsername("alex").isEmpty()) {

                AppUser user = AppUser.builder()
                        .username("alex")
                        .password(encoder.encode("password"))
                        .role("USER")
                        .authority("READ_PRODUCTS")
                        .build();

                repo.save(user);
            }

            if(repo.findByUsername("admin").isEmpty()) {
                AppUser admin = AppUser.builder()
                        .username("admin")
                        .password(encoder.encode("password"))
                        .role("ADMIN")
                        .authority("CREATE_PRODUCTS")
                        .build();

                repo.save(admin);
            }

        };
    }

}

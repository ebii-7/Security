package et.edu.aau.springbootsecurity.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain FilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        //Public endpoints
                        .requestMatchers("/public/**").permitAll()
                        //View product list
                        .requestMatchers(HttpMethod.GET, "/products/")
                        .hasAuthority("READ_PRODUCTS")
                        //View single product
                        .requestMatchers(HttpMethod.GET, "/products/*")
                        .hasAuthority("READ_PRODUCTS")
                        //create product
                        .requestMatchers(HttpMethod.POST, "/products")
                        .hasAuthority("CREATE_PRODUCTS")
                        //All other endpoints require authentication
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();

    }
}




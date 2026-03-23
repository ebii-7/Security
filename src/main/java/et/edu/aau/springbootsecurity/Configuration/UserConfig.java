//package et.edu.aau.springbootsecurity.Configuration;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//
//@Configuration
//public class UserConfig {
//    @Bean
//    public InMemoryUserDetailsManager userDetailsService() {
//        UserDetails alice= User.withUsername("alex")
//                .password("{noop}alexPass")
//                .roles("USER")
//                .build();
//        UserDetails admin=User.withUsername("admin")
//                .password("{noop}adminPass")
//                .roles("ADMIN")
//                .build();
//        return new InMemoryUserDetailsManager(alice, admin);
//    }
//}

package et.edu.aau.springbootsecurity.Component;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

public class CustomAuthenticationProvider  implements AuthenticationProvider {
    private final PasswordEncoder encoder;
    private final UserDetailsService userDetailsService;

    public CustomAuthenticationProvider(UserDetailsService uds, PasswordEncoder pe) {
        this.userDetailsService=uds;
        this.encoder=pe;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException{
        String username= authentication.getName();
        String password=String.valueOf(authentication.getCredentials());
        UserDetails user=userDetailsService.loadUserByUsername(username);
        if(encoder.matches(password, user.getPassword())) {
            return new UsernamePasswordAuthenticationToken(user.getUsername(),null,user.getAuthorities());
        }
        throw new BadCredentialsException("Bad credentials");
    }


    @Override
    public boolean supports(Class<?> authentication){
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}

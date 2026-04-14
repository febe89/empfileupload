package com.example.springsec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.sql.DataSource;
import java.util.HashSet;
import java.util.Set;

@Configuration
public class SecurityConfig {
@Autowired
private AuthEntryPointJWT unAuthorizedHandler;
@Autowired
private DataSource dataSource;
@Bean
public AuthTokenFilter authTokenFilter() {
    return new AuthTokenFilter();
}

    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Bean
    @Order(2147483642)
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) ->
                ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)

                        requests.requestMatchers("/h2-console/**").permitAll().
                                requestMatchers("/api/auth/**").permitAll().
                                anyRequest())
                        .authenticated())
                .headers(header->header.frameOptions(
                        frameOptionsConfig -> frameOptionsConfig.sameOrigin()
                ))
                .csrf(csrf->csrf.disable())
                .sessionManagement(session->session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                )).authenticationProvider(authenticationProvider())
                .addFilterBefore(authTokenFilter(), UsernamePasswordAuthenticationFilter.class);
        return (SecurityFilterChain)http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        authenticationProvider.setPasswordEncoder(encoder());
        return authenticationProvider;

    }


    @Bean
    public CommandLineRunner initData(UserRepository userRepository,RoleRepository roleRepository) {
        return (args) -> {
            Role userRole=new Role(AppRole.ROLE_USER);
            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            User user=new User();
            user.setUserName("user");
            user.setPassword(encoder().encode("password"));
            user.setEmail("email");
            user.setRoles(roles);
            userRepository.save(user);
            roleRepository.save(userRole);

        };
    }
    @Bean
    public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

}

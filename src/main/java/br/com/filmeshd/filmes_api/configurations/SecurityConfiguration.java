package br.com.filmeshd.filmes_api.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.httpBasic(Customizer.withDefaults())
                .formLogin(form -> form.loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .failureUrl("/erro").permitAll())

                .exceptionHandling(e -> e.accessDeniedPage("/acesso-negado"))
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers("/publico").permitAll()
                        .requestMatchers("/admin").hasRole("ADMIN")
                        .requestMatchers("/admin/**").hasRole("CHEFE")
                        .requestMatchers("/usuarios").hasRole("USER")
                        .requestMatchers("/atores/**").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails user1 = User.builder().username("usuario1").password(passwordEncoder.encode("123")).roles("USER").build();
        UserDetails user2 = User.builder().username("admin").password(passwordEncoder.encode("admin")).roles("ADMIN", "USER").build();
        UserDetails user3 = User.builder().username("chefe").password(passwordEncoder.encode("admin")).roles("CHEFE", "USER", "ADMIN").build();
        UserDetails user4 = User.builder().username("usuario2").password(passwordEncoder.encode("456")).roles("USER").build();

        return new InMemoryUserDetailsManager(user1, user2, user3, user4);
    }
}

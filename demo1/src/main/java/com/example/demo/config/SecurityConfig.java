package com.example.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtFilter;
import com.example.demo.service.UserDetailsServiceImpl;


@Configuration
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsService;
    private JwtFilter jwtFilter;
    
    public SecurityConfig(UserDetailsServiceImpl userDetailsService, JwtFilter jwtFilter) {
		super();
		this.userDetailsService = userDetailsService;
		this.jwtFilter = jwtFilter;
	}

//	public SecurityConfig(UserDetailsServiceImpl userDetailsService) {
//        this.userDetailsService = userDetailsService;
//    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                //  Public APIs
                .requestMatchers("/departments/**", "/projects/**")
                .permitAll()
                
                .requestMatchers("/auth/login").permitAll()
                //  Role-based access
                .requestMatchers("/users/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET, "/employees/**")
                .hasAnyRole("USER", "ADMIN")

                .requestMatchers(HttpMethod.POST, "/employees/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT, "/employees/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/employees/**")
                .hasRole("ADMIN")

                .anyRequest().authenticated()
            )
//            .formLogin(Customizer.withDefaults())
//            .httpBasic(Customizer.withDefaults())

            //  Attach custom user service
//            .userDetailsService(userDetailsService)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            ;

        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
    	System.out.println(new BCryptPasswordEncoder().encode("123"));
        return new BCryptPasswordEncoder();
    }
}










//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//            .csrf(csrf -> csrf.disable())
//
//            .authorizeHttpRequests(auth -> auth
//
//                .requestMatchers("/departments/**").permitAll()
//                .requestMatchers("/projects/**").permitAll()
//
//                .requestMatchers(HttpMethod.GET, "/employees/**")
//                    .hasAnyRole("USER", "ADMIN")
//
//                .requestMatchers(HttpMethod.POST, "/employees/**")
//                    .hasRole("ADMIN")
//
//                .requestMatchers(HttpMethod.PUT, "/employees/**")
//                    .hasRole("ADMIN")
//
//                .requestMatchers(HttpMethod.DELETE, "/employees/**")
//                    .hasRole("ADMIN")
//
//                .anyRequest().authenticated()
//            )
//
//            .httpBasic(Customizer.withDefaults());
//
//        return http.build();
//    }
//
//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password("{noop}123")
//                .roles("ADMIN")
//                .build();
//
//        UserDetails user = User.builder()
//                .username("user")
//                .password("{noop}1234")
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(admin, user);
////         this inmemory class is implementing UserDetailsService interface
//    }
//}
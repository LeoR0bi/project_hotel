package hu.progmasters.hotel.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {

    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;

    @Autowired
    public SecurityConfiguration(PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
    }

    @Override
    public UserDetailsService userDetailsService() {
        UserDetails defaultUser = User.withUsername("user")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_USER.getRole())
                .build();
        UserDetails adminUser = User.withUsername("admin")
                .password(passwordEncoder.encode("admin"))
                .roles(UserRole.ROLE_ADMIN.getRole(), UserRole.ROLE_USER.getRole())
                .build();
        UserDetails employeeUser = User.withUsername("employee")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_EMPLOYEE.getRole())
                .build();
        UserDetails visitorUser = User.withUsername("visitor")
//                .password(passwordEncoder.encode("visitor"))
                .roles(UserRole.ROLE_VISITOR.getRole())
                .build();

        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(defaultUser);
        manager.createUser(adminUser);
        manager.createUser(employeeUser);
        manager.createUser(visitorUser);
        return manager;
    }

//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http
//                .cors().and()
//                .csrf().disable()
//                .httpBasic()
//                .and().authorizeRequests()
//                .antMatchers("/v3/api-docs/**").permitAll()
//                .antMatchers("/swagger-ui/**").permitAll()
//                .antMatchers("/swagger-ui.html").permitAll()
//                .antMatchers("/api/guests/register").permitAll()
//                .antMatchers("/api/guests/get").hasRole(UserRole.ROLE_ADMIN.getRole())
//                .antMatchers("/api/guests/delete").authenticated()
//                .anyRequest().denyAll()
//                .and().logout();
//
//
//    }

}

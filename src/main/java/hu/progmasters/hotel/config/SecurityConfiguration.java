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
//    private final GuestService userDetailsService;
//    private final EmployeeService employeeDetailsService;


//    @Autowired
//    public SecurityConfiguration(PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
//        this.passwordEncoder = passwordEncoder;
//        this.userDetailsService = userDetailsService;
//    }

    @Autowired
    public SecurityConfiguration(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService())
                .passwordEncoder(passwordEncoder);
    }

    @Override
    public UserDetailsService userDetailsService() {
        UserDetails guestUser = User.withUsername("GUEST")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_GUEST_USER.getRole())
                .build();
        UserDetails adminUser = User.withUsername("ADMIN")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_ADMIN.getRole())
                .build();
        UserDetails employeeUser = User.withUsername("EMPLOYEE")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_EMPLOYEE_USER.getRole())
                .build();
        UserDetails viewerUser = User.withUsername("VIEWER")
                .password(passwordEncoder.encode("viewer"))
                .roles(UserRole.ROLE_VIEWER.getRole())
                .build();

        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(guestUser);
        manager.createUser(adminUser);
        manager.createUser(employeeUser);
        manager.createUser(viewerUser);
        return manager;
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
//        //@formatter:off
//        http
//                .cors().and()
//                .csrf().disable()
//                .httpBasic()
//                .and().authorizeRequests()
//                    .antMatchers("/v3/api-docs/**").permitAll()
//                    .antMatchers("/swagger-ui/**").permitAll()
//                    .antMatchers("/swagger-ui.html").permitAll()
//                    .anyRequest().permitAll()
//                .and().logout()
//                .deleteCookies("JASSIONID")
//                .invalidateHttpSession(true)
//                .clearAuthentication(true);
//        //@formatter:on

        http
                .cors()
                .and()
                .csrf().disable()
                .httpBasic()
                .and().authorizeRequests()
                .antMatchers("/api/**").permitAll()
                .antMatchers("/api/guests/registration").permitAll()
                .antMatchers("/api/employees/registration").permitAll()
                .antMatchers("/api/guests/delete/{guestId}").permitAll()
                .anyRequest().authenticated()
                .and().logout()
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .clearAuthentication(true);

//        /api/guests/{guestId}

    }

}

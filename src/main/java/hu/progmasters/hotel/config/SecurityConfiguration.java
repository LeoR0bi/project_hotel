package hu.progmasters.hotel.config;

import hu.progmasters.hotel.service.EmployeeService;
import hu.progmasters.hotel.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {

    private final PasswordEncoder passwordEncoder;
    private final GuestService userDetailsService;
//    private final EmployeeService employeeDetailsService;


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
        UserDetails defaultUser = User.withUsername("guest")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_GUEST.toString())
                .build();
        UserDetails adminUser = User.withUsername("admin")
                .password(passwordEncoder.encode("admin"))
                .roles(UserRole.ROLE_ADMIN.toString(), UserRole.ROLE_GUEST.toString())
                .build();
        UserDetails employeeUser = User.withUsername("employee")
                .password(passwordEncoder.encode("password"))
                .roles(UserRole.ROLE_EMPLOYEE.toString())
                .build();
//        UserDetails visitorUser = User.withUsername("visitor")
//                .roles(UserRole.VISITOR.toString())
//                .build();

        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(defaultUser);
        manager.createUser(adminUser);
        manager.createUser(employeeUser);
//        manager.createUser(visitorUser);
        return manager;
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .httpBasic()
//                .and().oauth2Login()
                .and().authorizeRequests()
//                .antMatchers("/v3/api-docs/**").permitAll()
//                .antMatchers("/swagger-ui/**").permitAll()
//                .antMatchers("/swagger-ui.html").permitAll()
//                .antMatchers(HttpMethod.GET,"/api/guests/**").hasRole(UserRole.ADMIN.toString())
////                .antMatchers("/api/guests/register").permitAll()
////                .antMatchers("/api/guests/get").hasRole(UserRole.ROLE_ADMIN.getRole())
////                .antMatchers("/api/guests/delete").authenticated()
////                .anyRequest().denyAll()
                .and().logout()
                        .deleteCookies("JASSIONID")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true);
//@formatter:on
//        /api/guests/{guestId}

    }

}

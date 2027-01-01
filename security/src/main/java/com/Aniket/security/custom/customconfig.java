package com.Aniket.security.custom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.DefaultSecurityFilterChain;

import com.Aniket.security.users.userss;

@Configuration
@EnableWebSecurity
public class customconfig {

	@Autowired

	userss user;

	public customconfig(userss user) {
		this.user = user;
	}

	@Bean

	public BCryptPasswordEncoder bcrypt() {
		return new BCryptPasswordEncoder();
	}

//	@Bean

//	public UserDetailsManager createuser()
//	{
//		UserDetails userDetails = User.builder().username("Aniket").password(bcrypt().encode("Aniket@123")).build();
//		
//		return  new InMemoryUserDetailsManager(userDetails);
//		
//		
//	}

	@Bean

	public DaoAuthenticationProvider authenction() {

		DaoAuthenticationProvider sc = new DaoAuthenticationProvider(user);

		sc.setPasswordEncoder(bcrypt());
		return sc;

	}

	@Bean

	public DefaultSecurityFilterChain securitys(HttpSecurity security) {

		security.csrf(csrf -> csrf.disable());

		security.authorizeHttpRequests(auth ->

		{
			auth.requestMatchers("/Getall").hasRole("ADMIN");
			auth.requestMatchers("/Deleteall").hasRole("ADMIN");
			auth.requestMatchers("/Save").permitAll().anyRequest().authenticated();
		}).httpBasic(Customizer.withDefaults());

		return security.build();

	}

}
package com.Aniket.security.users;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Aniket.security.entity.User;
import com.Aniket.security.userrepo.Userrpo;

@Service
public class userss implements UserDetailsService {

	@Autowired

	Userrpo repo;

	public userss(Userrpo repo) {
		this.repo = repo;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<User> findbyUsername = repo.findByName(username);

		System.out.println("Aniket");
		if (findbyUsername.isPresent()) {

			User user = findbyUsername.get();

			return org.springframework.security.core.userdetails.User.builder().username(user.getName())
					.password(user.getPassword()).roles(user.getRole()).build();
		} else {

			System.out.println("username not found with " + username);
		}
		return null;
	}

}

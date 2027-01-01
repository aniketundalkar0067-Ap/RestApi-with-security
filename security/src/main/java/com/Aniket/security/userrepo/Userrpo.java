package com.Aniket.security.userrepo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Aniket.security.entity.User;

public interface Userrpo extends JpaRepository<User, Integer> {

	Optional<User> findByName(String name);

}

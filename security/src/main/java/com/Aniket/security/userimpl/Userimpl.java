package com.Aniket.security.userimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Aniket.security.entity.User;
import com.Aniket.security.reponse.userreponse;
import com.Aniket.security.uerinterface.userinterface;
import com.Aniket.security.userdto.Userdto;
import com.Aniket.security.userrepo.Userrpo;

@Service
public class Userimpl implements userinterface {

	@Autowired
	Userrpo repo;

	public Userimpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String Saveuser(Userdto dto) {

		BCryptPasswordEncoder password = new BCryptPasswordEncoder();
		User users = new User();
		users.setName(dto.getName());
		users.setPassword(password.encode(dto.getPassword()));
		users.setGender(dto.getGender());

		if (dto.getName().equals("Aniket")) {
			users.setRole("ADMIN");
		} else {
			users.setRole("User");
		}

		repo.save(users);

		return "data saved successfully";
	}

	@Override
	public List<userreponse> getdata() {
		List<userreponse> sc = new ArrayList<userreponse>();
		List<User> all = repo.findAll();
		for (User user : all) {

			userreponse res = new userreponse();

			res.setId(user.getId());
			res.setName(user.getName());
			res.setPassword(user.getPassword());
			res.setRole(user.getRole());
			res.setGender(user.getGender());

			sc.add(res);

		}

		return sc;
	}

	@Override
	public userreponse get(Integer id) {

		Optional<User> byId = repo.findById(id);
		userreponse res = new userreponse();

		if (byId.isPresent()) {

			User user = byId.get();

			res.setId(user.getId());
			res.setName(user.getName());
			res.setPassword(user.getPassword());
			res.setRole(user.getRole());
			res.setGender(user.getGender());

		}
		return res;
	}

	@Override
	public String deleteAll() {
		repo.deleteAll();
		return "all data deleted..!";
	}

	@Override
	public String deleteid(Integer id) {

		Optional<User> byId = repo.findById(id);

		if (byId.isPresent()) {
			User user = byId.get();
			repo.delete(user);

			return "user delete with id" + id;

		}

		return  "user not found with id= "+id;

	}

	@Override
	public String updatename(Integer id, String name) {
	
		Optional<User> byId = repo.findById(id);
		if(byId.isPresent())
		{
			User user = byId.get();
			user.setName(name);
			repo.save(user);
			return  "User Updated succesfully";
		}
		
		return "user not found with id= "+id;
	}

	@Override
	public String update(Integer id ,Userdto users) {
		
		
		Optional<User> byId = repo.findById(id);
		
		
		if(byId.isPresent())
		{
			User user = byId.get();
			
			
			
			user.setName(users.getName());
			user.setPassword(new BCryptPasswordEncoder().encode(users.getPassword()));
			user.setGender(users.getGender());
			
			
			
			repo.save(user);
			
			return "Update data successfully";
			
		}
		return "user not found with id= "+id;
	}

}

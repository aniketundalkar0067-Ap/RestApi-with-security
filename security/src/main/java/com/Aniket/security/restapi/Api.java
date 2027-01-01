package com.Aniket.security.restapi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Aniket.security.entity.User;
import com.Aniket.security.reponse.userreponse;
import com.Aniket.security.userdto.Userdto;
import com.Aniket.security.userimpl.Userimpl;

@RestController
public class Api {

	@Autowired

	Userimpl impl;

	public Api(Userimpl impl) {

		this.impl = impl;
		// TODO Auto-generated constructor stub
	}

	@PostMapping("/Save")

	public String save(@RequestBody Userdto dto) {
		return impl.Saveuser(dto);

	}

	@GetMapping("/Getall")

	public List<userreponse> getall() {
		return impl.getdata();
	}

	@GetMapping("/Get/{id}")
	public userreponse get(@PathVariable Integer id) {
		return impl.get(id);
	}

	@DeleteMapping("/Deleteall")

	public String delete() {
		return impl.deleteAll();

	}

	@DeleteMapping("/Delete/{id}")

	public String deleteid(@PathVariable Integer id) {
		return impl.deleteid(id);

	}

	@PutMapping("/Update/{id}")

	public String updatename(@PathVariable Integer id, @RequestBody String name) {

		return impl.updatename(id, name);

	}

	@PutMapping("/Updateall/{id}")

	public String updatename(@PathVariable Integer id, @RequestBody Userdto user) {

		return impl.update(id, user);

	}

	
}

package com.Aniket.security.reponse;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;

@JsonPropertyOrder({
	
	"id",
   "name",
   "password",
   "gender",
   "Role"
	
	
})

@Data
public class userreponse {

	Integer id ;
	String name;
	String password;
	String gender;
	String Role;
}

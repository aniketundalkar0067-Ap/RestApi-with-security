package com.Aniket.security.uerinterface;

import java.util.List;

import com.Aniket.security.reponse.userreponse;
import com.Aniket.security.userdto.Userdto;

public interface userinterface {

	public String Saveuser(Userdto dto);

	public List<userreponse> getdata();

	public userreponse get(Integer id);

	public String deleteAll();

	public String deleteid(Integer id);
	
	public String updatename( Integer id ,String name );
	
	public String update(Integer id ,Userdto user);
	
}

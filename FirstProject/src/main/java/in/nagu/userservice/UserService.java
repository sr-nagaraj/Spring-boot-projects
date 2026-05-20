package in.nagu.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import in.nagu.dao.UserDao;

@Component
public class UserService {

	public UserService() {
		System.out.println("Zero param constructor");
	}
	
	private UserDao dao;
	@Autowired
	public UserService(@Qualifier("dao1")UserDao dao) {
		System.out.println("User Service Constructor");
		this.dao =dao;
	}
	
	public void getUserName(int id) {
		
		String name =dao.findNameById(id);
		System.out.println(name);
	}
	public void getName(String key) {
		String name = dao.findNameByKey(key);
		System.out.println(name);
	}
}

package in.nagu.dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("dao2")
public class UserDaoImpl2 implements UserDao{
	
	@Override
	public String findNameById(int id) {
		return null;
	}

	@Override
	public String findNameByKey(String key) {
		if(key == "ks") {
			return "Kishan";
		}else if(key == "na") {
			return "Nagaraj";
	}
		return null;

}
}
	

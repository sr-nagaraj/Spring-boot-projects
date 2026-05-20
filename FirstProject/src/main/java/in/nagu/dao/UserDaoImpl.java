package in.nagu.dao;

import org.springframework.stereotype.Component;

@Component("dao1")
public class UserDaoImpl implements UserDao {

	public UserDaoImpl() {
		System.out.println("user implement constructor called");
	}
    @Override
    public String findNameById(int id) {

        if (id == 100) {
            return "Raju";
        } else if (id == 200) {
            return "Manoj";
        } else if (id == 300) {
            return "Kishan";
        }
        return null;
    }
	@Override
	public String findNameByKey(String key) {
		// TODO Auto-generated method stub
		return null;
	}
}
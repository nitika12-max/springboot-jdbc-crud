package in.sp.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringBootProject7jdbcCrudApplication implements CommandLineRunner {

    @Autowired
    private UserDao userDao;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootProject7jdbcCrudApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        //------------------INSERT---------------------
//        User user1 = new User("Nitika", "nitika@123", "Female", "Muzaffarnagar");
//        boolean status = userDao.insertUser(user1);
//        if (status) {
//            System.out.println("User is inserted successfully");
//        } else {
//            System.out.println("User is not inserted successfully");
//        }

        //-------------------UPDATE-----------------------
//        User user = new User("Amita", "amit@123", "Female", "Manipur");
//        boolean status = userDao.updateUser(user);
//        if (status) {
//            System.out.println("Updation success");
//        } else {
//            System.out.println("Updation unsuccess");
//        }
    	
    	//------------------DELETE------------------------
//    
//    	boolean status = userDao.deleteUserByEmail("nitika@123");
//    	if(status) {
//    		System.out.println("Deletion done");
//    	}else
//    	{
//    		System.out.println("Deletion fail");
//    	}
//    
    //-----------------------SELECT ONE USer-----------------
//   User user= userDao.getUserByEmail("amit@123");
//   System.out.println("Name : "+user.getName());
//   System.out.println("Email : "+user.getEmail());
//   System.out.println("Gender : "+user.getGender());
//   System.out.println("City : "+user.getCity());
    	
    	//---------------------SELECT ALL USER------------
    	List<User> list = userDao.getAllUsers();
    	for(User user : list)
    	{
    	   System.out.println("Name : "+user.getName());
    	   System.out.println("Email : "+user.getEmail());
    	   System.out.println("Gender : "+user.getGender());
    	   System.out.println("City : "+user.getCity());
    	   System.out.println("------------------------");
    	}
    
}
}

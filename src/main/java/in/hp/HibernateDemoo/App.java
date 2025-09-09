package in.hp.HibernateDemoo;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	User user1 = new User();
    	user1.setName("Butter");
    	user1.setEmail("butter123@gmail.com");
    	user1.setPassword("12345");
    	user1.setCity("Bengaluru");
    	
    	User user2 = new User();
    	user1.setName("Nilesh");
    	user1.setEmail("Nilesh123@gmail.com");
    	user1.setPassword("123");
    	user1.setCity("Bengaluru");
    	
    	User user3 = new User();
    	user1.setName("Aarti");
    	user1.setEmail("aarti123@gmail.com");
    	user1.setPassword("1234");
    	user1.setCity("Bengaluru");
    	
    	
        Configuration cfg = new Configuration();
        cfg.configure();
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        // Insert Operation---------------------------------------------
//        try {
//        session.save(user1);
//        transaction.commit();
//        System.out.println("USER INFO SUCCESSFULLY ADDED!");
//        }
//        catch(Exception e) {
//        	transaction.rollback();
//        	e.printStackTrace();
//        	
//        System.out.println("ERROR OCCURED!");
       // }
        
        //Select operation-----------------------------------
        
//        try {
//        	User user = session.get(User.class, 1);
//        	if(user != null)
//        	{
//        	System.out.println(user.getId());
//        	System.out.println(user.getName());
//        	System.out.println(user.getCity());
//        	System.out.println(user.getEmail());
//        	System.out.println(user.getPassword());
//        	}
//        	else {
//        		System.out.println("USER NOT FOUND");
//        	}
//        	
//        }
//        catch(Exception e) {
//        	e.printStackTrace();
//        }
        
        // Update Operation---------------------------------------------
      
//      try {
//    	  
//      User user = session.get(User.class, 3);
//      user.setPassword("9113");
//    	  
//      session.saveOrUpdate(user);
//      transaction.commit();
//      System.out.println("USER INFO UPDATED SUCCESSFULLY!");
//      }
//      catch(Exception e) {
//      	transaction.rollback();
//      	e.printStackTrace();
//      	
//      System.out.println("ERROR OCCURED!");
//      }
        // Delete operation ---------------------------------------------------->
        
        try {
      	  
            User user = new User();
            user.setId(3);
          	  
            session.delete(user);
            transaction.commit();
            System.out.println("USER INFO DELETED SUCCESSFULLY!");
            }
            catch(Exception e) {
            	transaction.rollback();
            	e.printStackTrace();
            	
            System.out.println("ERROR OCCURED!");
            }
    }
}

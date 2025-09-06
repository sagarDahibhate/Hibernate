package firsthibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import firsthibernate.model.Student;

public class Test {
	public static void main(String[] args) {
      Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
      
      SessionFactory sessionFactory = cfg.buildSessionFactory();
      
      Session session = sessionFactory.openSession();
      
      Transaction transaction = session.beginTransaction();
      
      Student s=new Student();
      s.setName("sagar dahibhate");
      s.setStandard(10);
      
      session.persist(s);
      System.out.println("record is inserted into the database");
      
      
      System.out.println("Reading record from database for Id 1 ");
      Student student = session.get(Student.class, 1);
      
      if(student!=null) {
    	  System.out.println("Student: " + student.getName() + " - " + student.getStandard());
      }
      
      System.out.println("update record  into the database");
      
      Student std=session.get(Student.class, 1);
      if(std!=null) {
    	  std.setName("Kiyansh");
    	  session.update(std);
      }
      
      System.out.println("read updated record  into the database");
       Student stde = session.get(Student.class, 1);
      
      if(stde!=null) {
    	  System.out.println("Student: " + stde.getName() + " - " + stde.getStandard());
      }
      
      transaction.commit();
      
      session.close();
      sessionFactory.close();
      
      
      
      
	}
}

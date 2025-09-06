package firsthibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import firsthibernate.model.Student;

public class CreateRecord {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();

			Student s = new Student();
			s.setName("Bhakti Dahibhate");
			s.setStandard(1);

			session.persist(s);
			
			
			
			Student s1=new Student();
			s1.setId(1);
			s1.setName("krishiv");
			s1.setStandard(1);
			
			session.saveOrUpdate(s1);
			

			transaction.commit();
			factory.close();
//			
//			Above operations are one row  one object (Single row) operations, it means at a time delete
//			one row , select one row, update one row ……etc.
//			To perform multi-row operations Session(I) has provided
//			Query
//			Criteria APIs
			
//			Transaction (tx) must be created using Session(I) in hibernate for non-select operations. It
//			is not applicable for select operations

		} catch (Exception e) {
			System.out.println("Exception Occured due to " + e.getMessage());
		}

	}

}

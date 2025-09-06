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
			

			transaction.commit();
			factory.close();

		} catch (Exception e) {
			System.out.println("Exception Occured due to " + e.getMessage());
		}

	}

}

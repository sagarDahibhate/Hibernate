package firsthibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import firsthibernate.model.Student;

public class DeleteStudent {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

		try (Session session = cfg.buildSessionFactory().openSession()) {
			Transaction transaction = session.beginTransaction();
			Student student = session.get(Student.class, 7);

			session.delete(student);
			transaction.commit();

		} catch (Exception e) {
			System.out.println("Exception Occured due to " + e.getMessage());
		}
	}
}

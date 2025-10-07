package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;
public class UpdateOperation {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		BankAcc obj = new BankAcc(1, "10002", "Ram", 500, "SAVING", "2025-09-24", "Narhe", "SBIN0001");
		Transaction tr = session.beginTransaction();
		session.update(obj);
		tr.commit();
	}

}

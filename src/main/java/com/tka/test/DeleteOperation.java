package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class DeleteOperation {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		BankAcc obj = session.get(BankAcc.class, 2);
		Transaction tr = session.beginTransaction();
		session.delete(obj);
		tr.commit();
	}
}

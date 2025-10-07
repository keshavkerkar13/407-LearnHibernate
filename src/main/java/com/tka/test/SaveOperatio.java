package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class SaveOperatio {
	public static void main(String[] args) {
		BankAcc obj = new BankAcc("10007", "Sidesh", 700, "Current", "2025-09-24", "Narhe", "SBON0001");
		SessionFactory sf=HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		session.save(obj);
		tr.commit();
	}

}

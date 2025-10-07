package com.tka.config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.tka.entity.BankAcc;

public class HibernateConfig {

	public static SessionFactory getSessionfactory() {
		Configuration configuration = new Configuration();
		configuration.configure();
		configuration.addAnnotatedClass(BankAcc.class);
		SessionFactory sf = configuration.buildSessionFactory();
		Session session = sf.openSession();
		return sf;
	}
}

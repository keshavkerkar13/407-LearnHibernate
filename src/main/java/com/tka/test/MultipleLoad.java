package com.tka.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class MultipleLoad {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		List<BankAcc> acc = session.byMultipleIds(BankAcc.class).multiLoad(2, 3, 4, 5, 6);
		for (BankAcc b : acc) {
			if (b != null) {
				b.display();
			}
		}
	}
}

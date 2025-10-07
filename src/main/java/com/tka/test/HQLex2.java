package com.tka.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class HQLex2 {

	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		String hql = "from BankAcc where balance > 500";
		Query query = session.createQuery(hql);
		List<BankAcc> list = query.list();
		for (BankAcc bankAcc : list) {
			bankAcc.display();
		}
	}

}

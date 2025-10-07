package com.tka.test;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import com.tka.config.HibernateConfig;

public class HQLex3 {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();

		String hql = "Select id, accHolderName from BankAcc where balance > 500";
		Query<Object[]> query = session.createQuery(hql, Object[].class);
		List<Object[]> list = query.list();

		for (Object[] object : list) {
			System.out.println(object[0] + "\t" + object[1]);
		}

	}
}

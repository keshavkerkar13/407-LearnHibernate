package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class OrderBy {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
//		
		Criteria criteria = session.createCriteria(BankAcc.class);
		criteria.addOrder(Order.asc("accHolderName"));
		
		List<BankAcc> acc = criteria.list();
		for (BankAcc bankAcc : acc) {
			bankAcc.display();
			
		}
	}

}

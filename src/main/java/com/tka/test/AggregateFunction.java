package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.AggregateProjection;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class AggregateFunction {
	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
//		AggregateProjection aggre = Projections.max("balance");
//		AggregateProjection aggre = Projections.min("balance");
//		AggregateProjection aggre = Projections.sum("balance");
//		AggregateProjection aggre = Projections.count("balance");
//		AggregateProjection aggre = Projections.avg("balance");
		Projection rowCount = Projections.rowCount();
		criteria.setProjection(rowCount);
		List<Double> value = criteria.list();
		System.out.println(value);
	}

}

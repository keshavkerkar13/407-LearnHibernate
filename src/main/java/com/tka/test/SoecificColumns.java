package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class SoecificColumns {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		PropertyProjection holderName = Projections.property("accHolderName");
		PropertyProjection bal = Projections.property("balance");
		PropertyProjection accNumber = Projections.property("accNumber");
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(holderName);
		projectionList.add(bal);
		projectionList.add(accNumber);
		criteria.setProjection(projectionList);
		List<Object[]> list = criteria.list();
		for (Object[] objects : list) {
			System.out.print(objects[0] + "\t");
			System.out.print(objects[1] + "\t");
			System.out.println(objects[2]);
			System.err.print("Aj Ke liye Filal Itnahi ");
			System.err.print("Apki tarha Mai Bhi Mayus hu Lekin");
			System.err.print("Umid pe Duniya kayam hai");
			System.err.print("Dil Dukha tho hai leki Toota to nhi");
			System.err.println(" aur Umeed ka daman Chutha to nhi hai");
		}

	}

}

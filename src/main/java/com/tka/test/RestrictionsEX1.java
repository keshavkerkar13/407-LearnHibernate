package com.tka.test;

import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;
import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;




public class RestrictionsEX1 {

	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
//		SimpleExpression gt = Restrictions.gt("balance", 500d);// gt,lt,ge,le
//		Criterion in = Restrictions.in("balance", 200d,500d,900d);//bal=200,500,900
//		 Criterion between = Restrictions.between("balance", 0d,900d);//bal between o and 900
//		SimpleExpression eq = Restrictions.eq("accHolderName", "keshav"); // & || or operation
//		SimpleExpression eq1 = Restrictions.eq("accType", "Current");
//		LogicalExpression or = Restrictions.or(eq,eq1);
//		SimpleExpression like = Restrictions.like("accHolderName", "k%");
//		SimpleExpression ge = Restrictions.ge("balance", 500);
//		criteria.add(ge);
		PropertyProjection holdername = Projections.property("accHolderName");
		PropertyProjection id = Projections.property("id");
		PropertyProjection bal = Projections.property("balance");
		SimpleExpression ge = Restrictions.ge("balance", 500d);
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(id);
		projectionList.add(holdername);
		projectionList.add(bal);
		criteria.setProjection(projectionList);
		criteria.add(ge);
		List<Object[]> chotulist = criteria.list();

		for (Object[] obj : chotulist) {
			System.out.print(obj[0] + "\t");
			System.out.print(obj[1] + "\t");
			System.out.println(obj[2]);
		}
	}
}

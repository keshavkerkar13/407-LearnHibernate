
package com.tka.dao;

import java.util.List;
import java.util.Objects;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;
import org.hibernate.internal.CriteriaImpl.CriterionEntry;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class BankAccDao {
	SessionFactory sf = HibernateConfig.getSessionfactory();

	// Method to create a new account and save it in database
	public String createAccount(BankAcc account) {
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		session.save(account);
		tr.commit();
		session.close();
		return "Account Created ";

	}

	// Method to fetch and return all accounts from database
	public List<BankAcc> showAllAccount() {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		List<BankAcc> list = criteria.list();
		session.close();
		return list;

	}

	// Method to delete an account from database using ID
	public String deleteAccount(int id) {
		Session session = sf.openSession();

		BankAcc bankAccount = session.get(BankAcc.class, id);

		if (bankAccount != null) {
			Transaction tr = session.beginTransaction();
			session.delete(bankAccount);
			tr.commit();
			return "Account Deleted ";
		} else {
			return "Account Not Exist with ID : " + id;
		}
	}

	// Method to update an existing account in database
	public String updateAccount(BankAcc account) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.update(account);

		return "Updated Successfully";

	}

	// Method to fetch multiple accounts by a list of IDs
	public List<BankAcc> getByIds(List<Integer> ids) {

		Session session = sf.openSession();

		List<BankAcc> list = session.byMultipleIds(BankAcc.class).multiLoad(ids);
		return list;

	}

	public List<BankAcc> getAllAccount() {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		List<BankAcc> list = criteria.list();
		return list;
	}

	public List<BankAcc> getAllInASC(String propertyName) {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		Criteria order = criteria.addOrder(Order.asc("balance"));
		List<BankAcc> list = order.list();
		return list;
	}

	public List<BankAcc> pagination(int startFrom, int howMany) {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		criteria.setFirstResult(0);
		criteria.setMaxResults(7);
		List<BankAcc> list = criteria.list();
		if (list != null) {
			System.out.println("Account not found in Database");
		}
		return list;
	}

//	public List<BankAcc> getByNameType(String holderName, String accType) {
//	    Session session = sf.openSession();
//	    Criteria criteria = session.createCriteria(BankAcc.class);
//	    PropertyProjection holdername = Projections.property("holderName");
//	    PropertyProjection accType1 = Projections.property("accType");
//	    ProjectionList projectionList = Projections.projectionList();
//	    projectionList.add(holdername);
//	    projectionList.add(accType1);
//	    criteria.setProjection(projectionList);
//	    List<Object[]> list = criteria.list();
//		return list;
//	}


	public List<BankAcc> startWithInitial(char initial) {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAcc.class);
		SimpleExpression like = Restrictions.like("accHolderName", "K%");
		criteria.add(like);
		List<BankAcc> list = criteria.list();
		return list;

	}

	public List<Object[]> getNameBalance() {
		return null;

	}

	public List<BankAcc> maxBalanceAccount() {
		return null;

	}

	public List<BankAcc> getAllAccountsHQL() {
		return null;

	}

	public List<BankAcc> getAccountsWithBalanceGreaterThan(double balance) {
		return null;

	}

	public double aggregateEx() {
		return 0;

	}

}

package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.AggregateProjection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class AggregationProblem {
    public static void main(String[] args) {
        SessionFactory sf = HibernateConfig.getSessionfactory();
        Session session = sf.openSession();

        // Step 1: Get max balance
        Criteria criteria1 = session.createCriteria(BankAcc.class);
        AggregateProjection max = Projections.max("balance");
        criteria1.setProjection(max);
        List list2 = criteria1.list();    // raw list
        List<Double> list = list2;        // cast to double list
        Double double1 = list.get(0);     // max balance

        // Step 2: Get all accounts with that max balance
        Criteria criteria2 = session.createCriteria(BankAcc.class);
        criteria2.add(Restrictions.eq("balance", double1));
        List<BankAcc> accounts = criteria2.list();

        // Step 3: Print account details
        for (BankAcc acc : accounts) {
            acc.display();
        }

        session.close();
    }
}

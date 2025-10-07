package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAcc;

public class ShowAccount {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionfactory();
		Session session = sf.openSession();
		BankAcc obj = new BankAcc();
		obj.display();
		session.close();
		System.err.println("Aj Ke liye Filal Itnahi ");
		System.err.println("Apki tarha Mai Bhi Mayus hu Lekin");
		System.err.println("Umid pe Duniya kayam hai");
		System.err.println("Dil Dukha tho hai leki Toota to nhi");
		System.err.println("aur Umeed ka daman Chutha to nhi hai");
		System.out.println("Good Night Guys");
	}
}

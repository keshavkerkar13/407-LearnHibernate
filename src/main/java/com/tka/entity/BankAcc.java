package com.tka.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bank_account")
public class BankAcc {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(unique = true, nullable = false)
	private String accNummber;

	@Column(nullable = false)
	private String accHolderName;

	private double balance;

	@Column(nullable = false)
	private String accType;

	@Column(nullable = false)
	private String createdAt;

	@Column(nullable = false)
	private String branch;

	@Column(nullable = false)
	private String ifsccode;

	public BankAcc() {
		super();
	}

	public BankAcc(String accNummber, String accHolderName, double balance, String accType, String createdAt,
			String branch, String ifsccode) {
		super();
		this.accNummber = accNummber;
		this.accHolderName = accHolderName;
		this.balance = balance;
		this.accType = accType;
		this.createdAt = createdAt;
		this.branch = branch;
		this.ifsccode = ifsccode;
	}

	public BankAcc(int id, String accNummber, String accHolderName, double balance, String accType, String createdAt,
			String branch, String ifsccode) {
		super();
		this.id = id;
		this.accNummber = accNummber;
		this.accHolderName = accHolderName;
		this.balance = balance;
		this.accType = accType;
		this.createdAt = createdAt;
		this.branch = branch;
		this.ifsccode = ifsccode;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccNummber() {
		return accNummber;
	}

	public void setAccNummber(String accNummber) {
		this.accNummber = accNummber;
	}

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public void display() {
		System.out.println("=======================================");
		System.out.println("ID:" + id);
		System.out.println("Account NUmber:" + accNummber);
		System.out.println("Account Holder name :" + accHolderName);
		System.out.println("Balance :" + balance);
		System.out.println("branch:" + branch);
		System.out.println("Account Type:" + accType);
		System.out.println("Created At:" + createdAt);
		System.out.println("=======================================");

	}

}

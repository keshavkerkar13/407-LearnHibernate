package com.tka.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tka.dao.BankAccDao;
import com.tka.entity.BankAcc;

public class BankAccService {

    private final BankAccDao dao = new BankAccDao();
    private final Scanner scanner = new Scanner(System.in);

    // Create a new bank account
    public String createAccount(BankAcc account) {
        return dao.createAccount(account);
    }

    // Show all accounts
    public List<BankAcc> showAllAccounts() {
        return dao.showAllAccount();
    }

    // Delete account by ID
    public String deleteAccount(int id) {
        return dao.deleteAccount(id);
    }

    // Update account
    public String updateAccount(BankAcc account) {
        return dao.updateAccount(account);
    }

    // Get accounts by multiple IDs
    public List<BankAcc> getByIds() {
        System.out.print("Enter number of IDs to fetch: ");
        int totalIds = scanner.nextInt();
        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < totalIds; i++) {
            System.out.print("Enter ID #" + (i + 1) + ": ");
            ids.add(scanner.nextInt());
        }
        return dao.getByIds(ids);
    }

    // Get all accounts (alias method for clarity)
    public List<BankAcc> getAllAccounts() {
        return dao.getAllAccount();
    }

    // Get all accounts sorted in ascending order by a property
    public List<BankAcc> getAllInASC(String propertyName) {
        return dao.getAllInASC(propertyName);
    }

    // Get paginated accounts
    public List<BankAcc> getPaginatedAccounts(int startFrom, int howMany) {
        return dao.pagination(startFrom, howMany);
    }

//	public List<Object[]> getByNameType (String holderName,String accType){
//		List<BankAcc> byNameType = dao.getByNameType(holderName, accType);
//		return list;
//		
//	}
	
	public List<BankAcc> startWithInitial(char initial){
		List<BankAcc> startWithInitial = dao.startWithInitial(initial);
		return startWithInitial;
		
	}
	
	public List<Object[]> getNameBalance() {
		return null;
		
	}
	
	public List<BankAcc> maxBalanceAccount(){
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

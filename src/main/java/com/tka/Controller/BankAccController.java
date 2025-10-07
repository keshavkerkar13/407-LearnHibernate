package com.tka.Controller;

import java.util.List;
import java.util.Scanner;

import com.tka.entity.BankAcc;
import com.tka.service.BankAccService;

public class BankAccController {

	public static void main(String[] args) {

		int userChoice;
		Scanner scanner = new Scanner(System.in);
		boolean toContinue = true;

		BankAccService service = new BankAccService();

		do {
			System.out.println("1. Create Account");
			System.out.println("2. Show Account");
			System.out.println("3. Delete Account");
			System.out.println("4. Update Account");
			System.out.println("5. By Specific IDS");
			System.out.println("6. Show All Accounts");
			System.out.println("7. Show in ASC");
			System.out.println("8. Pagination");
			System.out.println("9. Restriction Ex 1");
			System.out.println("10. Restriction Ex 2");
			System.out.println("11. Specific Column");
			System.out.println("12. Max Balance Account");
			System.out.println("13. HQL 1");
			System.out.println("14. HQL 2");
			System.out.println("15. Aggretae Ex");

			System.out.println("0. Exit");

			System.out.println("Choose any operation");

			userChoice = scanner.nextInt();

			switch (userChoice) {
			case 1: {
				BankAcc account = new BankAcc("101", "Aa", 500, "SAVING", "2025-09-28", "Warje", "SBI0001");
				String msg = service.createAccount(account);
				System.out.println(msg);
				break;
			}
			case 2: {
				List<BankAcc> list = service.showAllAccounts();
				for (BankAcc bankAccount : list) {
					bankAccount.display();
				}
				break;
			}
			case 3: {
				System.out.println("Enter Id To Delete Account");
				int id = scanner.nextInt();
				String msg = service.deleteAccount(id);
				System.out.println(msg);
				break;
			}
			case 4: {
				System.out.println("Enter Which ID Should be Update");
				BankAcc obj = new BankAcc(1, "1101", "Akash", 800, "Saving", "30-09-2025", "Karvenagar", "CBIN0280701");
				int id = scanner.nextInt();
				String msz = service.updateAccount(obj);
				System.out.println(msz);
				break;
			}
			case 5: {
				List<BankAcc> list = service.getByIds();
				for (BankAcc bankAccount : list) {
					if (bankAccount != null) {
						bankAccount.display();
					}
				}
				break;
			}
			case 6: {
				List<BankAcc> allAccount = service.getAllAccounts();
				for (BankAcc bankAcc : allAccount) {
					bankAcc.display();
				}
				break;
			}
			case 7: {
				List<BankAcc> allInASC = service.getAllInASC("balance");
				for (BankAcc bankAcc : allInASC) {
					bankAcc.display();
				}
				break;
			}
			case 8: {
				List<BankAcc> pagination = service.getPaginatedAccounts(0, 7);
				for (BankAcc bankAcc : pagination) {
					bankAcc.display();
				}
				break;
			}
//			case 9: {
//				List<Object[]> byNameType = service.getByNameType("accHolderName","accType");
//				for (Object[] objects : byNameType) {
//					System.out.println(objects[0] + "\t");
//					System.out.println(objects[1]);
//				}
//				}
//				break;
//			}
			case 10: {
				
				List<BankAcc> list = service.startWithInitial('k');
				for (BankAcc bankAcc : list) {
					bankAcc.display();
				}
				break;
			}
			case 11: {
				break;
			}
			case 12: {
				break;
			}
			case 13: {
				break;
			}
			case 14: {
				break;
			}
			case 15: {
				break;
			}
			case 0: {
				toContinue = false;
				break;
			}

			default:
				System.out.println("Invalid Choice ... 1-15");
				break;
			}

		} while (toContinue);

		System.err.println("App Terminated...");
	}

}
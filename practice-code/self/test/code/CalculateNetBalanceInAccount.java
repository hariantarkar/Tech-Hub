package self.test.code;
import java.util.*;
/*
Problem Statement:
You have a list of Transaction objects:
class Transaction {
    private String accountNumber;
    private double amount;
    private String type; // "DEBIT" or "CREDIT"
}

Write a method:
Map<String, Double> calculateNetBalances(List<Transaction> transactions)

This method should:
- Group the transactions by accountNumber.
- For each account, calculate the net balance as: sum of "CREDIT" amounts minus sum of "DEBIT" amounts.
- Return a Map<String, Double> representing: accountNumber → net balance.

Constraints & Notes:
- The input list may contain transactions in any order.
- An account may have only "CREDIT" or only "DEBIT" transactions.
- If there are no "DEBIT" transactions for an account, treat it as 0.
- Use Java 8 Streams if possible.
*/
public class CalculateNetBalanceInAccount {
	

	public Map<String,Double>calculateNetB(List<Transaction>transactions){
		
		Map<String,Double>map=new LinkedHashMap<String, Double>();
		
		for(Transaction t:transactions) {
			
			double value="credit".equalsIgnoreCase(t.getType())?t.getAmount():-t.getAmount();
			map.merge(t.getAccountNumber(),value, Double::sum);
		}
		
		
		return map;
	}
		
	
	public static void main(String x[]) {
		
		CalculateNetBalanceInAccount cal=new CalculateNetBalanceInAccount();
	List<Transaction>list=Arrays.asList(new Transaction("abc123",4500,"credit"));
	
	System.out.print(cal.calculateNetB(list));
	
		
	}	
}





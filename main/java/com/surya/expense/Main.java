
package main.java.com.surya.expense;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Stream;

public class Main {
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RESET = "\u001B[0m";
	public ArrayList<Expense> expenses=new ArrayList<>();
	String pattern = "yyyy-MM-dd HH:mm:ss EEEE";
	SimpleDateFormat formatter = new SimpleDateFormat(pattern);	
	int nextId=1;

	/**Adding Expense*/
	public boolean addExpense(String name, double expAmount) {
		int id=nextId++;
		Date expDate=new Date();
		Expense expense = new Expense(id, name, expAmount, expDate);
		this.expenses.add(expense);
		System.out.println();
		  System.out.println("Expense : " + id + " | " + name + " | " + String.format("%.2f", expAmount) + " | " + formatter.format(expDate));
		return true;
	}
	
	/**View All Expense*/
	public void listExpenses(ArrayList<Expense> expenses) {
		if(expenses.isEmpty()) {
			System.out.println("No expenses found");
		} else {
			String pattern="yyyy-MM-dd";
			SimpleDateFormat dateFormatter=new SimpleDateFormat(pattern);
			System.out.println(" ID  |  NAME  |  AMOUNT  |  DATE");
			for(int i = 0; i < expenses.size(); i++) {
				Expense expense = expenses.get(i);
				System.out.println(expense.getId() + " | " + expense.getName() + " | " + expense.getAmount() + " | " + dateFormatter.format(expense.getDate()));
			}
		}
	}
	
	/**View All Expense*/
	public void listExpenses() {
		if(expenses.isEmpty()) {
			System.out.println("No expenses found");
		} else {
			String pattern="yyyy-MM-dd";
			SimpleDateFormat dateFormatter=new SimpleDateFormat(pattern);
			System.out.println(" ID  |  NAME  |  AMOUNT  |  DATE");
			for(int i = 0; i < expenses.size(); i++) {
				Expense expense = expenses.get(i);
				System.out.println(expense.getId() + " | " + expense.getName() + " | " + expense.getAmount() + " | " + dateFormatter.format(expense.getDate()));
			}
		}
	}
	
	/**View Expense*/
	public boolean getExpense(int id) {
		String pattern="yyyy-MM-dd";
		SimpleDateFormat dateFormatter=new SimpleDateFormat(pattern);
		for (int i = 0; i < expenses.size(); i++) {
			Expense expense = expenses.get(i);
			if(expense.getId()==id) {
				System.out.println(expense.getId() + " | " + expense.getName() + " | " + expense.getAmount() + " | " + dateFormatter.format(expense.getDate()));
				return true;
			}
		}
		System.err.println("There is no expense on the ID = "+id);
		return false;
	}
	
	public boolean deleteExpense(int id) {
	    if (id <= 0) {
	        System.out.println("Entered invalid ID");
	        return false;
	    }
	    if (expenses.isEmpty()) {
	        System.out.println("No expenses to delete");
	        return false;
	    }
	    
	    if(id > expenses.size()) {
	    	System.out.println("Expense ID not found = " + id);
	    	return false;
	    }

	    for (int i = 0; i < expenses.size(); i++) {
	        Expense expense = expenses.get(i);
	        if (expense.getId() == id) {
	            expenses.remove(i);
	            System.out.println("Expense removed: " 
	                    + expense.getId() + " | " 
	                    + expense.getName() + " | " 
	                    + expense.getAmount());
	            System.out.println();
	            return true;
	        }
	    }

	    
	    return false;
	}
	
	public ArrayList<Expense> getExpenses() {
	    return expenses;
	}
	
	public boolean saveToCsv(String filePath) {
		if(expenses.isEmpty()) {
			System.out.println("No Expense to Save");
			return false;
		}
		
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
			writer.write("id,name,amount,dateTime");
			Expense exp = null;
			for(int i = 0; i<expenses.size(); i++) {
				exp=expenses.get(i);
				writer.newLine();
				writer.write(exp.getId()+","+exp.getName()+","+String.format("%.2f", exp.getAmount())+","+formatter.format(exp.getDate()));
			}
		} catch (IOException e) {
			System.out.println("Problem Occurred while file creation");
		}
		System.out.println("Expense saved to the file path " + filePath);
		return true;
	}
	
	public boolean loadFromCsv(String filePath) throws FileNotFoundException, IOException, ParseException {
		expenses.clear();
		int maxId=0;
		int count=0;
		try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			reader.readLine();
			String line;
			while((line = reader.readLine()) != null) {
				String[] exp = line.split(",");
				int id=Integer.parseInt(exp[0]);
				String name = exp[1].trim();
				Double amount=Double.parseDouble(exp[2].trim());
				Date date = formatter.parse(exp[3].trim());
				expenses.add(new Expense(id, name, amount, date));
				if(id > maxId) maxId=id;
				count++;
			}						
		}
		nextId=maxId+1;
		System.out.println("Loaded "+count+" Expense From "+ filePath);
		return true;
	}

	public static void userRequestProcessing() {
		System.out.println("-----PERSONAL EXPENSE TRACKER------");
		Main main=new Main();
		Scanner requestInput = new Scanner(System.in);
		Set<Integer> existingOptions = Set.of(0,1,2,3,4,5,6);
		String filePath="C:\\Users\\surya\\Documents\\expenses.csv";
		while(true) {
			int userRequest=-1;
			System.out.println();
			System.out.println("***************Menu**************");
			System.out.println();
			System.out.println("ADD EXPENSE    --> Enter number [ 1 ]");
			System.out.println("LIST EXPENSES  --> Enter number [ 2 ]");
			System.out.println("GET EXPENSE    --> Enter number [ 3 ]");
			System.out.println("DELETE EXPENSE --> Enter number [ 4 ]");
			System.out.println("SAVE EXPENSES  --> Enter number [ 5 ]");
			System.out.println("LOAD EXPENSES  --> Enter number [ 6 ]");
			System.out.println("To Exit        --> Enter number [ 0 ]");
			System.out.println();
			System.out.println("-----------------------------------");
			System.out.println();
			System.out.print("Enter Number Here :: ");
			try {
				userRequest=requestInput.nextInt();
				requestInput.nextLine();
			} catch (InputMismatchException e) {
				requestInput.nextLine();
				System.out.println();
				System.out.println("X-----------------------------------X");
				System.err.println("Try again! Enter correct number");
				System.out.println("X-----------------------------------X");
				continue;
			}
			
			if(!existingOptions.contains(userRequest)) {
				System.out.println();
				System.err.println("Try again! Enter existing number to get proceed");
				System.out.println("Existing number "+ existingOptions);
				System.out.println();
				continue;
			} else if(userRequest == 0){
				break;
			}
			System.out.println();
			switch(userRequest) {
			case 1:
				System.out.println("Please enter the required expense details.");
				System.out.println();
				System.out.print("Enter name :: ");
				String name=requestInput.nextLine().trim();
				if(name.isEmpty()) {
					System.err.println("Name cannot be empty");
					continue;
				}
				System.out.print("Enter amount (eg: 75.00 ) :: ");
				double expAmount=0;
				try {
					expAmount=requestInput.nextDouble();
					requestInput.nextLine();
					if(expAmount <= 0) {
						System.err.println("Amount must be greater than 0");
						continue;
					}
				}catch(InputMismatchException e) {
					requestInput.nextLine();
					System.out.println();
					System.err.println("Entered value is not correct please retry");
					continue;
				}
				boolean addExpense = main.addExpense(name, expAmount);
				System.err.println((addExpense) ? ANSI_GREEN+"Expense Added"+ANSI_RESET : "Expense Not Added");
				break;
			case 2:
				System.out.println();
				main.listExpenses();
				System.out.println();
				break;
			case 3:
				System.out.print("Enter expense ID :: ");
				int getExpId=0;
				try {
					getExpId=requestInput.nextInt();
					requestInput.nextLine();
					System.out.println();
					
				} catch(InputMismatchException e) {
					requestInput.nextLine();
					System.out.println();
					continue;
				}
				main.getExpense(getExpId);
				break;
			case 4:
				System.out.println();
				System.out.print("Enter expense ID to delete :: ");
				int deleteExpId=0;
				try {
					deleteExpId=requestInput.nextInt();
					requestInput.nextLine();
				} catch (InputMismatchException e) {
					requestInput.nextLine();
					System.out.println();
					continue;
				}
				System.out.println();
				main.deleteExpense(deleteExpId);
				break;
			case 5:
				System.out.println();
				main.saveToCsv(filePath);
				System.out.println();
				break;
			case 6:
				System.out.println();
				try {
					main.loadFromCsv(filePath);
				} catch (IOException | ParseException e) {
					System.out.println("File Having an issue");
				}
				System.out.println();
			}
			System.out.println();
		}
		requestInput.close();
	}
 	
	public static void main(String[] args) {
		
		userRequestProcessing();
	}
}



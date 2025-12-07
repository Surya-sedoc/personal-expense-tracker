package main.java.com.surya.expense;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Expense {

	private int id;
	private String name;
	private double amount;
	private Date date;
	
	public Expense(int id, String name, double amount, Date date) {
		this.id = id;
		this.name = name;
		this.amount = amount;
		this.date = date;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}
	
//	@Override
//	public String toString() {
//		String pattern="yyyy-MM-dd";
//		SimpleDateFormat dateFormatter=new SimpleDateFormat(pattern);
//		return getId() + " | " + getName() + " | " + getAmount() + " | " + dateFormatter.format(getDate());
//	}
	
}

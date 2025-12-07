package test.java.com.surya.practice;

import org.junit.jupiter.api.Test;

import main.java.com.surya.expense.Expense;
import main.java.com.surya.expense.Main;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class MainTest {
	Main main;
	
	@BeforeEach
	public void mainObj() {
		main=new Main();
	}
 
	@Test
    public void addExpenseTest() {
		boolean addExpense = main.addExpense("Coffee", 75.50);
		assertTrue(addExpense);
		assertEquals(1, main.getExpenses().size());
		Expense expense = main.getExpenses().get(0);
		assertEquals(1, expense.getId());
	    assertEquals("Coffee", expense.getName());
	    assertEquals(75.50, expense.getAmount(), 0.01);  // Delta for double comparison
    }
	
	@Test
	public void getExpenseTest() {
		main.addExpense("Coffee", 75.50);
		boolean expense = main.getExpense(1);
		assertTrue(expense);
		boolean expense2 = main.getExpense(2);
		assertFalse(expense2);
	}
	
	@Test
	public void DeleteExpenseTest() {
		main.addExpense("Coffee", 75.50);
		boolean deleteExpense = main.deleteExpense(1);
		assertTrue(deleteExpense);
	}
	
	@Test
	public void DeleteInvalidId_Test() {
		boolean deleteExpense = main.deleteExpense(999);
		assertFalse(deleteExpense);
	}
	

}

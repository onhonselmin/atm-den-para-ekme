 package cis111_2025_3_e3P1__ATM;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TS_Atm_jUnit {

	@Test
	void testNoMoney() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(2,2,3,1,0);
		String expected = "Please try another ATM";
		assertEquals(2, atm.getBanknoteCount(100));
		assertEquals(770, atm.getTotalBalance());
		atm.withdraw(650);
		assertEquals(2, atm.getBanknoteCount(50));
		atm.withdraw(120);
		String actual = atm.withdraw(100);
		assertEquals(expected, actual);
	}
	
	@Test
	void testNegMoney() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(1,2,3,4,5);
		String expected = "Invalid amount";
		assertEquals(1, atm.getBanknoteCount(200));
		assertEquals(680, atm.getTotalBalance());
		atm.withdraw(350);
		assertEquals(1, atm.getBanknoteCount(100));
		String actual = atm.withdraw(-10);
		assertEquals(expected, actual);
	}
	
	@Test
	void testNotEnough() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(5,4,3,2,1);
		String expected = "Insufficient funds in ATM";
		assertEquals(1, atm.getBanknoteCount(10));
		assertEquals(1600, atm.getTotalBalance());
		atm.withdraw(350);
		assertEquals(4, atm.getBanknoteCount(200));
		String actual = atm.withdraw(2000);
		assertEquals(expected, actual);
	}
	
	@Test
	void testMulofTen() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(6,6,8,9,4);
		String expected = "You can only withdraw multiples of 10 TL";
		assertEquals(9, atm.getBanknoteCount(20));
		assertEquals(2420, atm.getTotalBalance());
		atm.withdraw(420);
		assertEquals(8, atm.getBanknoteCount(20));
		String actual = atm.withdraw(205);
		assertEquals(expected, actual);
	}
	
	@Test
	void testSucWit1() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(9,5,1,3,7);
		String expected = "2270 TL withdrawn successfully";
		String actual = atm.withdraw(2270);
		assertEquals(7, atm.getBanknoteCount(10));
		assertEquals(0, atm.getBanknoteCount(200));
		assertEquals(1, atm.getBanknoteCount(100));
		assertEquals(210, atm.getTotalBalance());
		assertEquals(expected, actual);
	}
	
	@Test
	void testSucWit2() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(7,3,5,4,6);
		String expected = "1380 TL withdrawn successfully";
		String actual = atm.withdraw(1380);
		assertEquals(5, atm.getBanknoteCount(10));
		assertEquals(1, atm.getBanknoteCount(200));
		assertEquals(2, atm.getBanknoteCount(100));
		assertEquals(710, atm.getTotalBalance());
		assertEquals(expected, actual);
	}
	
	@Test
	void testPropAmount1() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(2,8,4,1,7);
		String expected = "Cannot dispense requested amount. Proposed amount: 20 TL";
		atm.withdraw(1150);
		assertEquals(3, atm.getBanknoteCount(50));
		assertEquals(0, atm.getBanknoteCount(200));
		atm.withdraw(90); 
		assertEquals(0, atm.getBanknoteCount(20));
		atm.withdraw(80);
		assertEquals(2, atm.getBanknoteCount(10));
		atm.withdraw(50);
		String actual = atm.withdraw(60);
		assertEquals(120, atm.getTotalBalance());
		assertEquals(expected, actual);
	}
	
	@Test
	void testPropAmount2() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(2,1,0,1,2);
		String expected = "Cannot dispense requested amount. Proposed amount: 200 TL";
		String actual = atm.withdraw(180);
		atm.withdraw(140);
		assertEquals(400, atm.getTotalBalance());
		assertEquals(0, atm.getBanknoteCount(100));
		assertEquals(expected, actual);
	}
	
	@Test
	void testPropAmount3() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(7,2,0,3,1);
		String expected = "Cannot dispense requested amount. Proposed amount: 100 TL";
		String actual = atm.withdraw(90);
		atm.withdraw(1670);
		assertEquals(0, atm.getTotalBalance());
		assertEquals(0, atm.getBanknoteCount(50));
		assertEquals(expected, actual);
	}
	
	@Test
	void testMix() {
		System.out.println("\n->" + StackWalker.getInstance().walk(s -> s.skip(0).findFirst()).get().getMethodName());
		
		Atm atm = new Atm(8,6,1,2,1);
		String expected1 = "2150 TL withdrawn successfully";
		String actual1 = atm.withdraw(2150);
		String expected2 = "Cannot dispense requested amount. Proposed amount: 100 TL";
		String actual2 = atm.withdraw(80);
		assertEquals(150, atm.getTotalBalance());
		assertEquals(0, atm.getBanknoteCount(50));
		assertEquals(1, atm.getBanknoteCount(100));
		atm.withdraw(50);
		String expected3 = "Cannot dispense requested amount. Proposed amount: 100 TL";
		String actual3 = atm.withdraw(10);
		assertEquals(expected1, actual1);
		assertEquals(expected2, actual2);
		assertEquals(expected3, actual3);
	}

}

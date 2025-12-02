package cis111_2025_3_e3P1__ATM;

public class Atm_Test {

	public static void main(String[] args) {
		Atm a1 = new Atm(1, 1, 1, 2, 3);

		System.out.println(a1.withdraw(90));
		System.out.println();
		System.out.println(a1.getBanknoteCount(200));
		System.out.println();
		System.out.println(a1.withdraw(10));
		System.out.println();
		System.out.println(a1.withdraw(60));
	}

}

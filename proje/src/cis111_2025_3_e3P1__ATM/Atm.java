cpackage cis111_2025_3_e3P1__ATM;

public class Atm {

	private int count200;
	private int count100;
	private int count50;
	private int count20;
	private int count10;
	private int proposedAmount;

	public Atm(int count200, int count100, int count50, int count20, int count10) {
		this.count200 = count200;
		this.count100 = count100;
		this.count50 = count50;
		this.count20 = count20;
		this.count10 = count10;
	}

	public String withdraw(int amount) {

		// below-0123456789-V toDo // do not change this line ~~~~~~~~~~ V
		
		if (getTotalBalance() == 0) {
            return "Please try another ATM";
        }

        if (amount <= 0) {
            return "Invalid amount";
        }

        if (amount > getTotalBalance()) {
            return "Insufficient funds in ATM";
        }

        if (amount % 10 != 0) {
            return "You can only withdraw multiples of 10 TL";
        }

        if (canWithdrawAmount(amount)) {
            int kalanPara = amount;
            int verilecekAdet;

            verilecekAdet = Math.min(kalanPara / 200, count200);
            kalanPara -= verilecekAdet * 200;
            count200 -= verilecekAdet;

            verilecekAdet = Math.min(kalanPara / 100, count100);
            kalanPara -= verilecekAdet * 100;
            count100 -= verilecekAdet;

            verilecekAdet = Math.min(kalanPara / 50, count50);
            kalanPara -= verilecekAdet * 50;
            count50 -= verilecekAdet;

            verilecekAdet = Math.min(kalanPara / 20, count20);
            kalanPara -= verilecekAdet * 20;
            count20 -= verilecekAdet;

            verilecekAdet = Math.min(kalanPara / 10, count10);
            kalanPara -= verilecekAdet * 10;
            count10 -= verilecekAdet;
            
            return amount + " TL withdrawn successfully";
            
        } else {
            int proposedAmount = findClosestAmount(amount);
            return "Cannot dispense requested amount. Proposed amount: " + proposedAmount + " TL";
        }
		
		// above-0123456789-A toDo // do not change this line ~~~~~~~~~~ A

	}

	private boolean canWithdrawAmount(int amount) {
		// below-0123456789-V toDo // do not change this line ~~~~~~~~~~ V
		
		if (amount <= 0 || amount % 10 != 0) {
            return false;
        }
        
        if (amount > getTotalBalance()) {
            return false;
        }

        int kalanPara = amount;
        int kullanilabilecekParaAdeti;

        kullanilabilecekParaAdeti = Math.min(kalanPara / 200, count200);
        kalanPara -= kullanilabilecekParaAdeti * 200;

        kullanilabilecekParaAdeti = Math.min(kalanPara / 100, count100);
        kalanPara -= kullanilabilecekParaAdeti * 100;

        kullanilabilecekParaAdeti = Math.min(kalanPara / 50, count50);
        kalanPara -= kullanilabilecekParaAdeti * 50;

        kullanilabilecekParaAdeti = Math.min(kalanPara / 20, count20);
        kalanPara -= kullanilabilecekParaAdeti * 20;

        kullanilabilecekParaAdeti = Math.min(kalanPara / 10, count10);
        kalanPara -= kullanilabilecekParaAdeti * 10;

        if (kalanPara == 0) {
            return true;
        } else {
            return false;
        }

		// above-0123456789-A toDo // do not change this line ~~~~~~~~~~ A
	}

	private int findClosestAmount(int amount) {
		// below-0123456789-V toDo // do not change this line ~~~~~~~~~~ V
		
		int lower = amount - 10;
        int upper = amount + 10;
        int totalMax = getTotalBalance(); 

        while (true) {
            if (lower > 0 && canWithdrawAmount(lower)) {
                return lower;
            }
            if (upper <= totalMax && canWithdrawAmount(upper)) {
                return upper;
            }
            
            if (lower <= 0 && upper > totalMax) {
                break;
            }

            lower -= 10;
            upper += 10;
        }
        
        return 0;
		
		// above-0123456789-A toDo // do not change this line ~~~~~~~~~~ A
	}

	public int getBanknoteCount(int denomination) {
		// below-0123456789-V toDo // do not change this line ~~~~~~~~~~ V
		
		switch (denomination) {
        case 200:
            return count200;
        case 100:
            return count100;
        case 50:
            return count50;
        case 20:
            return count20;
        case 10:
            return count10;
        default:
            
            return 0; 
    }

		// above-0123456789-A toDo // do not change this line ~~~~~~~~~~ A
	}

	public int getTotalBalance() {
		// below-0123456789-V toDo // do not change this line ~~~~~~~~~~ V
		
		return (count200 * 200) + (count100 * 100) + (count50 * 50) + (count20 * 20) + (count10 * 10);
		
		// above-0123456789-A toDo // do not change this line ~~~~~~~~~~ A
	}

}

public class TestSimpleBankAccount {

	private TestSimpleBankAccount() {
	}

	public static void main(String[] args) {
		final AccountHolder mario = new AccountHolder("Mario", "Rossi", 1);
		final AccountHolder luigi = new AccountHolder("Luigi", "Bianchi", 2);
		
		final SimpleBankAccount marioAccount = new SimpleBankAccount(mario.getUserID(), 0);
		final SimpleBankAccount luigiAccount = new SimpleBankAccount(luigi.getUserID(), 0);
		
		marioAccount.deposit(mario.getUserID(), 100);
		marioAccount.withdraw(mario.getUserID(), 30);
		marioAccount.depositFromATM(mario.getUserID(), 50);
		
		luigiAccount.deposit(luigi.getUserID(), 200);
		luigiAccount.withdrawFromATM(luigi.getUserID(), 40);
		
		System.out.println(mario + " -> saldo: " + marioAccount.getbalance());
		System.out.println(luigi + " -> saldo: " + luigiAccount.getbalance());
		
		/*provare a prelevare fornendo un idusr sbagliato*/
		marioAccount.withdraw(999, 50);
		
		System.out.println("Saldo Mario dopo prelievo con ID errato: " + marioAccount.getbalance());

	}

}

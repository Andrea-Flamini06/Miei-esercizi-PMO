
public class SimpleBankAccount {
	
	static final double ATM_TRANSACTION_FEE = 1;

	private int userID;
	private double balance;
	private int transactions;
       
	
	public SimpleBankAccount(final int userID, final double balance) {
		this.userID = userID;
		this.balance = balance;
		this.transactions = 0;
	}
	//Selettori
	public double getuserID() { /*per ottenere l'id utente del possessore del conto*/
		return this.userID;
	}
	
	public double getbalance() { /*per ottenere il numero di transazioni effettuate*/
		return  this.balance;
	}
	
	public int getTransactionsCount() {
		return this.transactions;
	}
	
	public void deposit(final int userID, final double amount) {
		this.transactionOp(userID, amount);
	}
	
	public void withdraw(final int userID, final double amount) {
		this.transactionOp(userID, -amount);
	}
	
	public void depositFromATM(final int userID, final double amount) {
		this.deposit(userID, amount - ATM_TRANSACTION_FEE);
	}
	
	public void withdrawFromATM(final int userID, final double amount) {
		this.withdraw(userID, amount + ATM_TRANSACTION_FEE);
	}
	
	private void transactionOp(final int userID, final double amount) {
		if (this.checkUser(userID)) {
			this.balance += amount;
			this.transactions++;
		}
	}
	
	private boolean checkUser(final int id) {
		return this.userID == id;
	}
}

    /*
     * Aggiungere i seguenti campi:
     * - double balance: ammontare del conto
     * - int userID: id del possessore del conto (già dichiarato: si veda al riguardo il metodo checkUser dichiarato in fondo alla classe)
     * - int nTransactions: numero delle operazioni effettuate
     * - static double ATM_TRANSACTION_FEE = 1: costo delle operazioni via ATM
     */

    /*
     * Creare un costruttore pubblico che prenda in ingresso un intero (ossia l'id
     * dell'utente) ed un double (ossia, l'ammontare iniziale del conto corrente).
     */

    /*
    
     
 

    
    
        /*
         * Incrementa il numero di transazioni e aggiunge amount al totale del
         * conto Nota: il deposito va a buon fine solo se l'id utente
         * corrisponde
         */
    

        /*
         * Incrementa il numero di transazioni e rimuove amount al totale del
         * conto. Note: - Il conto puo' andare in rosso (ammontare negativo) -
         * Il prelievo va a buon fine solo se l'id utente corrisponde
         */
    

        /*
         * Incrementa il numero di transazioni e aggiunge amount al totale del
         * conto detraendo le spese (costante ATM_TRANSACTION_FEE) relative
         * all'uso dell'ATM (bancomat) Nota: il deposito va a buon fine solo se
         * l'id utente corrisponde
         */
    

    
        /*
         * Incrementa il numero di transazioni e rimuove amount + le spese
         * (costante ATM_TRANSACTION_FEE) relative all'uso dell'ATM (bancomat)
         * al totale del conto. Note: - Il conto puo' andare in rosso (ammontare
         * negativo) - Il prelievo va a buon fine solo se l'id utente
         * corrisponde
         */
    

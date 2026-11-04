
public class UseTrain {

	public static void main(String[] args) {
		/*
		 * Premesse per un corretto testing della classe. Per ragioni di coerenza e
		 * semplicità: - I vari metodi siano sempre invocati passando dei parametri di
		 * input validi e consistenti (p.e. non invocare i metodi per effettuare delle
		 * prenotazioni specificando un numero di posti superiore alla capienza del
		 * treno, ai posti disponibili per la classe (prima/seconda) considerata, al
		 * numero di posti correntemente liberi
		 *
		 * 5) Prenotare nuovamente dei posti e stampare le nuove percentuali di
		 * occupazione
		 */
		Train t = new Train(10, 20);
		t.reserveFirstClassSeats(9);
		t.reserveSecondClassSeats(17);

		System.out.println("Prima classe: " + t.getFirstClassOccupancyRatio());
		System.out.println("Seconda classe: " + t.getSecondClassOccupancyRatio());
		System.out.println("Occupazione totale: " + t.getTotOccupancyRatio());

		t.deleteAllReservation();
		System.out.println("Prima classe: " + t.getFirstClassOccupancyRatio());
		System.out.println("Seconda classe: " + t.getSecondClassOccupancyRatio());
		System.out.println("Occupazione totale: " + t.getTotOccupancyRatio());

	}

}

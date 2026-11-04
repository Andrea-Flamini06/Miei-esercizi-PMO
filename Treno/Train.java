
public class Train {
	private int nTotSeats; // non è un parametro->somma dei due succ.
	private int nFirstClassSeats;
	private int nSecondClassSeats;
	private int nFirstClassReservedSeats; // non è un parametro-> un treno appena creato non ha prenotaz.-> li metti a 0
	private int nSecondClassReservedSeats; // " " "

	// Inizializzazione campi
	Train(int nFirstClassSeats, int nSecondClassSeats) {
		this.nFirstClassSeats = nFirstClassSeats;
		this.nSecondClassSeats = nSecondClassSeats;
		nTotSeats = nFirstClassSeats + nSecondClassSeats;
		nFirstClassReservedSeats = 0;
		nSecondClassReservedSeats = 0;
	}

	// Metodi
	public void reserveFirstClassSeats(int nSeats) {
		if (nFirstClassReservedSeats + nSeats <= nFirstClassSeats) {
			nFirstClassReservedSeats += nSeats;
		}
	}

	public void reserveSecondClassSeats(int nSeats) {
		if (nSecondClassReservedSeats + nSeats <= nSecondClassSeats) {
			nSecondClassReservedSeats += nSeats;
		}
	}

	public void deleteAllReservation() {
		nFirstClassReservedSeats = 0;
		nSecondClassReservedSeats = 0;
	}

	public double getFirstClassOccupancyRatio() {
		return 100.0 * nFirstClassReservedSeats / nFirstClassSeats;
	}

	public double getSecondClassOccupancyRatio() {
		return 100.0 * nSecondClassReservedSeats / nSecondClassSeats;
	}

	public double getTotOccupancyRatio() {
		return 100.0 * (nFirstClassReservedSeats + nSecondClassReservedSeats) / nTotSeats;
	}
}

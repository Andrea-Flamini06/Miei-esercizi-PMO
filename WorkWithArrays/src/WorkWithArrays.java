
import java.util.Arrays;

public class WorkWithArrays {
	
	public static int countOccurrencies(final int[] array, final int elem) { //final: le variabili non verranno riassegnate all'interno del metodo
		int count = 0;
		for (int current : array) { //for each: ottimo per lettura totale val.array
			if (current == elem) { 
				count++; //se if vero incrementa contatore di 1
			}
		}
		return count;
	}

	public static int[] evenElements(final int[] array) {
		int size = (array.length + 1) / 2; //creazione array: dim. fissa in jav.(non cambia dopo creaz.)
		int[]res = new int[size]; //alloco mem. esatta
		int j = 0; //seconda variabile dedicata SOLO a 'res'
		for (int i = 0; i < array.length; i += 2) {
			res[j++]= array[i]; //res[j++]: usa val attuale di j come indice per inserire num in res nelle celle dell arr. e dopo averlo inserito aumenta di 1 per giro succ.
		}
		return res;
	}

	public static int[] oddElements(final int[] array) {
		int size = (array.length ) / 2; //diff. x num dispari
		int[]res = new int[size]; 
		int j = 0;
		for (int i = 1; i < array.length; i += 2) { //diff. x num disp.
			res[j++] = array[i];
		}
		return res;
	}

	public static int mostRecurringElement(final int[] array) {
		int mostFrequent = 0; //indice + frequente
		int maxCount = 0; //massimo array
		for (int current : array) { //riutilizzo del codice  (rispettando regole DRY)
			int count = countOccurrencies(array, current);
			if ( count > maxCount ) { //algoritmo del massimo: quando trovo elem. maggiore del conto max
				maxCount = count; //aggiorno il record
				mostFrequent = current; //salvando 'vincitore' provvisorio
			}
		}
		return mostFrequent;
	}

	public static int[] revertUpTo(int[] a, int stopElement) {
		int stopIndex =-1; //valore sentinella: (trucco standard)-> indici arrray partono da 0, -1 è un val imp. che indica che non l'ho ancora trovato
		for (int i = 0; i < a.length; i++) { 
			if (a[i] == stopElement) {
				stopIndex = i;
				break; //appena indice coincide con stopelement, salvo pos. in stopindex e uso break per interrompere ciclo for
			}
		} 
		int[] res = Arrays.copyOf(a, a.length); //..copyOF(..) metodo libreria standard: crea nuovo array della lung. specificata e ci copia tutti elem di 'a'. Usandolo, ho già tutta seconda metà dell' array pronta.
		if (stopIndex != -1) { //verifica effetivamente che elem. sia stato trovato prima di invertire
			for (int i =0; i <= stopIndex; i++) { //mentre i sale da '0' fino a 'stopindex'
				res[i] = a[stopIndex - i]; //l'espr. 'stopindex - 1' scende da 'stopindex' fino a '0'
			}
		}
		return res;
	}

	/*
	 * Testing methods
	 */

	/* Utility method for testing revertUpTo method */
	public static boolean testRevertUpTo() {
		return Arrays.equals(revertUpTo(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 5),
				new int[] { 5, 4, 3, 2, 1, 6, 7, 8, 9, 10 })
				&& Arrays.equals(revertUpTo(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 3),
						new int[] { 3, 2, 1, 4, 5, 6, 7, 8, 9, 10 })
				&& Arrays.equals(revertUpTo(new int[] { 1, 2, 3 }, 3), new int[] { 3, 2, 1 });
	}

	public static boolean testCountOccurrencies() {
		return countOccurrencies(new int[] { 1, 2, 3, 4 }, 1) == 1
				&& countOccurrencies(new int[] { 0, 2, 3, 4 }, 1) == 0
				&& countOccurrencies(new int[] { 7, 4, 1, 9, 3, 1, 5 }, 2) == 0
				&& countOccurrencies(new int[] { 1, 2, 1, 3, 4, 1 }, 1) == 3;
	}

	public static boolean testEvenElements() {
		return Arrays.equals(evenElements(new int[] { 1, 2, 3, 4 }), new int[] { 1, 3 })
				&& Arrays.equals(evenElements(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 }), new int[] { 1, 3, 5, 7, 9 })
				&& Arrays.equals(evenElements(new int[] { 4, 6, 7, 9, 1, 5, 23, 11, 73 }),
						new int[] { 4, 7, 1, 23, 73 })
				&& Arrays.equals(evenElements(new int[] { 7, 5, 1, 24, 12, 46, 23, 11, 54, 81 }),
						new int[] { 7, 1, 12, 23, 54 });
	}

	public static boolean testOddElements() {
		return Arrays.equals(oddElements(new int[] { 1, 2, 3, 4 }), new int[] { 2, 4 })
				&& Arrays.equals(oddElements(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 }), new int[] { 2, 4, 6, 8 })
				&& Arrays.equals(oddElements(new int[] { 4, 6, 7, 9, 1, 5, 23, 11, 73 }), new int[] { 6, 9, 5, 11 })
				&& Arrays.equals(oddElements(new int[] { 7, 5, 1, 24, 12, 46, 23, 11, 54, 81 }),
						new int[] { 5, 24, 46, 11, 81 });
	}

	public static boolean testMostRecurringElement() {
		return mostRecurringElement(new int[] { 1, 2, 1, 3, 4 }) == 1
				&& mostRecurringElement(new int[] { 7, 1, 5, 7, 7, 9 }) == 7
				&& mostRecurringElement(new int[] { 1, 2, 3, 1, 2, 3, 3 }) == 3
				&& mostRecurringElement(new int[] { 5, 11, 2, 11, 7, 11 }) == 11;
	}

	public static void main(final String[] args) {
		System.out.println("testCountOccurrencies: " + testCountOccurrencies());
		System.out.println("testREVERT: " + testRevertUpTo());
		System.out.println("testEvenElems: " + testEvenElements());
		System.out.println("testOddElems: " + testOddElements());
		System.out.println("testGetMostRecurringElem: " + testMostRecurringElement());
	}
}
package nov30;

public class MetodiStringhe {

	public static void main(String[] args) {
		String greet = " HOW ".trim(); // trim() rimuove gli spazi all'inizio e alla fine
		System.out.println(greet); // HOW
		String lc = greet + "DY".toLowerCase(); // toLowerCase() trasforma la stringa in minuscolo
		System.out.println(lc); // HOWdy
		
		//                  0123456
		String theString = "Hello World!";
		int stringLength = theString.length(); // length() recupera la lunghezza della stringa
		System.out.println(stringLength); // 12
		String partString = theString.substring(6); // substring() preleva una porzione della stringa partendo dal carattere nella posizione indicata nell'argomento (6) che deve essere di tipo int
		System.out.println(partString); // World
		boolean endWorld = theString.endsWith("World"); // endsWith() verifica se la stringa termina come richiesto in parentesi
		System.out.println(endWorld); // false
 	}

}
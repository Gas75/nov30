package nov30;

public class Rubrica {
	public StringBuilder name = new StringBuilder(8); // è richiesta capacità iniziale 8
	public StringBuilder phone = new StringBuilder(); // uso StringBuilder perché dovrò inserire dei trattini
	
	public void mostraInfo() {
		System.out.println("Nome e cognome: " + name);
		System.out.println("Capacità aggiornata di name: " + name.capacity()); // capacity() non è la lunghezza dello StringBuilder
		// la capacità è incrementata da Java secondo questa regola: 2 volte la capacità precedente (8) + 2 (fisso) = 2*8 + 2 = 18
		System.out.println("Numero di telefono: " + phone);
	}
	
}
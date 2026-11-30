package nov30;

public class Capitalizza {
	// Classe che trasforma parole: iniziali in maiuscolo, resto delle parole in minuscolo
	public String nome, cognome;
	
	public void inizialeMaiuscola() {
		String inizialeNome = nome.substring(0, 1); // volendo l'iniziale, prelevo dalla posizione 0 un carattere
		String restoNome = nome.substring(1); // prelevo il resto della stringa (dalla posizione 1 in poi)
		String inizialeCognome = cognome.substring(0, 1); // come rigo 8
		String restoCognome = cognome.substring(1); // come rigo 9
		inizialeNome = inizialeNome.toUpperCase(); // in maiuscolo
		restoNome = restoNome.toLowerCase(); // in minuscolo
		inizialeCognome = inizialeCognome.toUpperCase(); // in maiuscolo
		restoCognome = restoCognome.toLowerCase(); // in minuscolo
		nome = inizialeNome + restoNome; // concateno i "pezzi" manipolati
		cognome = inizialeCognome + restoCognome; // concateno i "pezzi" manipolati
		System.out.println("Ti chiami " + nome + " " + cognome);
	}
	
}

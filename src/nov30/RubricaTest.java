package nov30;

public class RubricaTest {

	public static void main(String[] args) {
		Rubrica miaRubrica = new Rubrica();
		miaRubrica.name.append("Enrico").append(" ").append("Papi"); // append() equivale a concat() delle String
		//                       0123456789
		miaRubrica.phone.append("3470001212"); // numero di telefono da adattare alla consegna
		miaRubrica.phone.insert(3, "-");
		miaRubrica.phone.insert(7, "-"); // devo indicare indice 7 perché il trattino precedente ha causato un offset degli indici
		miaRubrica.mostraInfo();
	}

}
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class Top10 implements Serializable {

	ArrayList<Spiller> resultatListe = new ArrayList<>();

	public Top10() {
	}

	public void leggTilResultat(Spiller p){
		resultatListe.add(p);
	}

	public void sortObject() {
		Collections.sort(resultatListe, new ScoreComparator());
	}

	public void checkListSize() {
		sortObject();
		if (resultatListe.size() > 10) {
			resultatListe.remove(0);
		}
	}

	public void writeToFile() {
		checkListSize();
		try (FileOutputStream fileOut = new FileOutputStream("Top10.ser");
			 ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
			out.writeObject(resultatListe);
			System.out.println("Serialized data is saved in Top10.ser");
		} catch (IOException i) {
			i.printStackTrace();
		}
	}

	public void readFromFile() {
		File file = new File("Top10.ser");
		if (!file.exists()) {
			return;
		}

		try (FileInputStream fileIn = new FileInputStream(file);
			 ObjectInputStream in = new ObjectInputStream(fileIn)) {
			resultatListe = (ArrayList<Spiller>) in.readObject();
			for (int i = 0; i < resultatListe.size(); i++) {
				System.out.println(resultatListe.get(i).getScore() + " " + resultatListe.get(i).getNavn());
			}
		} catch (IOException i) {
			i.printStackTrace();
		} catch (ClassNotFoundException c) {
			System.out.println("Spiller class not found");
			c.printStackTrace();
		}
	}

}

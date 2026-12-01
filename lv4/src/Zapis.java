import java.io.File;
import java.io.FileWriter;
import java.io.IOException;



public class Zapis {
    public static void spremiDatoteku(Student[] lista) {
        try {
            File file = new File("studenti.txt");
            FileWriter writer = new FileWriter(file);

            for (int i = 0; i < (lista[i].getBrojStudenata()); i++) {
                writer.write("Ime: " + lista[i].getIme() + "\n");
                writer.write("Prezime: " + lista[i].getPrezime() + "\n");
                writer.write("Ocjena: " + lista[i].getOcjena() + "\n");
                writer.write("JMBAG: " + lista[i].getJmbag() + "\n");
                writer.write("\n");
            }

            writer.close();
            System.out.println("Podaci su spremljeni u studenti.txt!");

        } catch (
                IOException e) {
            System.out.println("Greška kod zapisivanja u datoteku!");
            e.printStackTrace();
        }
    }
}


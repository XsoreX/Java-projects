import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.print("Unesite broj studenata: ");
        Scanner input = new Scanner(System.in);
        while(!input.hasNextInt()){
            System.out.print("Unesite broj studenata: ");
            input.next();
        }

        int broj_studenata = input.nextInt();
        Student[] studenti = new Student[broj_studenata];

        for(int i =0;i< broj_studenata;i++){
            studenti[i] = new Student();
            System.out.print("Unesite ime studenta " + (i+1) + ":");
            studenti[i].setIme(input.next());
            System.out.print("Unesite prezime studenta " + (i+1) + ":");
            studenti[i].setPrezime(input.next());
            System.out.print("Unesite ocjenu studenta " + (i+1) + ":");
            while(!input.hasNextInt()){
                System.out.print("Unesite ocjenu studenata " + (i+1) + ":");
                input.next();
            }
            studenti[i].setOcjena(input.nextInt());
            System.out.print("Unesite JMBAG studenta: ");
            studenti[i].setJmbag(input.nextInt());
        }



        Imenik imenik = new Imenik(studenti);
        imenik.ispisStudenta();

        System.out.print("Pretrazivanje po JMBAG-u: ");
        imenik.pronadjiStudentaPoJMBAG(input.nextInt());

        try {
            File file = new File("studenti.txt");
            FileWriter writer = new FileWriter(file);

            for(int i = 0; i < broj_studenata; i++){
                writer.write("Ime: " + studenti[i].getIme() + "\n");
                writer.write("Prezime: " + studenti[i].getPrezime() + "\n");
                writer.write("Ocjena: " + studenti[i].getOcjena() + "\n");
                writer.write("JMBAG: " + studenti[i].getJmbag() + "\n");
                writer.write("--------------------\n");
            }

            writer.close();
            System.out.println("Podaci su spremljeni u studenti.txt!");

        } catch(IOException e) {
            System.out.println("Greška kod zapisivanja u datoteku!");
            e.printStackTrace();
        }
        imenik.ispisStudenta();
        }
}

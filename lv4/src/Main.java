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
            System.out.print("Unesite tip studenta: A(redovni)|B(izvanredni)");
            String tipStudenta = input.next();
            System.out.print("Odabir: " + tipStudenta);
            while(!input.hasNext)
            System.out.print("Unesite ime studenta " + (i+1) + ": ");
            studenti[i].setIme(input.next());
            System.out.print("Unesite prezime studenta " + (i+1) + ": ");
            studenti[i].setPrezime(input.next());
            System.out.print("Unesite ocjenu studenta " + (i+1) + ": ");
            while(!input.hasNextInt()){
                System.out.print("Unesite ocjenu studenata " + (i+1) + ": ");
                input.next();
            }
            studenti[i].setOcjena(input.nextInt());
            System.out.print("Unesite JMBAG studenta: ");
            studenti[i].setJmbag(input.nextInt());
        }



        Imenik imenik = new Imenik(studenti);
        imenik.ispisStudenta();

        //System.out.print("Pretrazivanje po JMBAG-u: ");
        //imenik.pronadjiStudentaPoJMBAG(input.nextInt());


        imenik.ispisStudenta();

        Zapis zapis = new Zapis("imenik.ser");

        try{
            zapis.spremi(imenik);
            Imenik imenikIzFile = zapis.ucitaj();
            imenikIzFile.ispisStudenta();
        }catch (Exception e){
            throw new RuntimeException(e);
        }








    }


}

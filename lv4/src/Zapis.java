import java.io.*;


public class Zapis {
    private String putanja;

    public Zapis(String putanja) {
        this.putanja = putanja;
    }

    public void spremi(Imenik imenik) throws IOException {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(
                new FileOutputStream(putanja))) {
            objectOutputStream.writeObject(imenik);
        }
    }


    public Imenik ucitaj()throws IOException,ClassNotFoundException{
        try(ObjectInputStream objectInputStream = new ObjectInputStream(
                new FileInputStream(putanja))){
            return (Imenik) objectInputStream.readObject();
        }
    }

}
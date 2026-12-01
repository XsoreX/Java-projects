public class RedovniStudent extends Student {
    private boolean pravoNaPrehranu;

    public RedovniStudent(String ime,String prezime,int jmbag,int ocjena,boolean pravoNaPrehranu){
        super(ime,prezime,jmbag,ocjena);

        this.pravoNaPrehranu = pravoNaPrehranu;
    }

    public boolean isPravoNaPrehranu() {
        return pravoNaPrehranu;
    }

    public void setPravoNaPrehranu(boolean pravoNaPrehranu) {
        this.pravoNaPrehranu = pravoNaPrehranu;
    }
}


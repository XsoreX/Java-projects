public class IzvanredniStudent extends Student {

    private double IznosSkolarine

    public IzvanredniStudent(String ime,String prezime,int jmbag,int ocjena,double iznosSkolarine){
        super(ime,prezime,jmbag,ocjena);
        this.IznosSkolarine = iznosSkolarine;
    }

    public double getIznosSkolarine() {
        return IznosSkolarine;
    }

    public void setIznosSkolarine(double iznosSkolarine) {
        IznosSkolarine = iznosSkolarine;
    }
}

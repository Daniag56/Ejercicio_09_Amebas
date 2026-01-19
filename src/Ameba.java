public class Ameba implements CDA{
    int peso;

    public Ameba() {
        this.peso = 3;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Soy una madafakin Ameba y peso " + peso +" microgramos";
    }

    @Override
    public void come(int comido) {
        peso += comido-1;
    }

    @Override
    public void come(Ameba ameba) {
        this.peso += ameba.peso;
        ameba.peso = 0; 
    }
    
}

package atividadepoo;

public class FRedondo implements IFormato {
    private double raio;

    
    public FRedondo(double raio) {
        this.raio = raio;
    }
    public double area(){
        return 3.14 * raio * raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public String toString() {
        return "Redondo";
    }
    
}

package atividadepoo;

public class FQuadrado implements IFormato{
    private double lado;

    public FQuadrado(double lado) {
        this.lado = lado;
    }

    public double area(){
        return lado * lado;
    }
    
    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public String toString() {
        return "Quadrado";
    }

    
    
}

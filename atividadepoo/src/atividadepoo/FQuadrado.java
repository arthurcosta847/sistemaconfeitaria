package atividadepoo;

public class FQuadrado {
    private double lado;

    public FQuadrado(double lado){
        this.lado = lado;
    }
    public double area(){
        return this.lado * this.lado;
    }
}

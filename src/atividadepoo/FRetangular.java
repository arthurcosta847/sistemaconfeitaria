package atividadepoo;

public class FRetangular implements IFormato{
    private double ladoa;
    private double ladob;

    public FRetangular(double ladoa, double ladob) {
        this.ladoa = ladoa;
        this.ladob = ladob;
    }
    
    public double area(){
        return ladoa * ladob;
    }

    public double getLadoa() {
        return ladoa;
    }

    public void setLadoa(double ladoa) {
        this.ladoa = ladoa;
    }

    public double getLadob() {
        return ladob;
    }

        public void setLadob(double ladob) {
        this.ladob = ladob;
    }

    @Override
    public String toString() {
        return "Retangular";
    }
    
    }

package atividadepoo;

public class BoloSimples extends Bolo {
	
	private boolean semLactose;
	
	public BoloSimples(int id, double custo, IFormato formato) {
		super(id, custo, formato);
		
	}
	
	public BoloSimples(int id, double custo, IFormato formato, boolean semLactose) {
		super(id, custo, formato);
		this.semLactose = semLactose;
	}
	
	public double preco() {
		if (semLactose){
			return getCusto() * getFormato().area() + 35;
			
		} else {
			return getCusto() * getFormato().area();
		}
		
	}

	public boolean getSemLactose() {
		return semLactose;
	}
	
	public void setSemLactose(boolean semLactose) {
		this.semLactose = semLactose;
	}

	@Override
	public String toString() {
		return "Bolo Simples [ " + super.toString() + " | Sem Lactose? = " + semLactose + " ]";
	}
	
	
}

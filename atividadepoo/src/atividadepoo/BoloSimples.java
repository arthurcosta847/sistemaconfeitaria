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
	
	public static double preco() {
		if (semLactose){
			return getCusto() * getFormato().area() + 35;
		} else {
			return getCusto() * getFormato().area();
		}
		
	}

	@Override
	public String toString() {
		return "BoloSimples [Sem Lactose? =" + semLactose + "]";
	}
	
	
}

package atividadepoo;

public class Torta extends Bolo {

	private boolean recheio;
	private boolean cobertura;
	
	public Torta(int id, double custo, IFormato formato, boolean recheio, boolean cobertura) {
		super(id, custo, formato);
		this.recheio = recheio;
		this.cobertura = cobertura;
	}

	public Torta(int id, double custo, IFormato formato) {
		super(id, custo, formato);
	}
	
	public static double preco() {
		if (recheio) {
			return getCusto + getFormato().area() + 12.50;
		} else if (cobertura) {
			return getCusto + getFormato().area() + 20;
		} else if (cobertura && recheio) {
			return getCusto + getFormato().area() + 12.50 + 20;
		} else {
			return getCusto + getFormato().area();
		}
	}

	@Override
	public String toString() {
		return "Torta [Recheio? = " + recheio + " | Cobertura? = " + cobertura + "]";
	}

	
	
	
	
	
}

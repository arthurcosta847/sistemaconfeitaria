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

	public boolean getRecheio() {
		return recheio;
	}

	public void setRecheio(boolean recheio) {
		this.recheio = recheio;
	}

	public boolean getCobertura() {
		return cobertura;
	}

	public void setCobertura(boolean cobertura) {
		this.cobertura = cobertura;
	}
	
	public double preco() {
		if (recheio){
			return getCusto() * getFormato().area() + 12.50;
		} else if (cobertura){
			return getCusto() * getFormato().area() + 20;
		} else if (recheio && cobertura){
			return getCusto() * getFormato().area() + 20 + 12.50;
		} else {
			return getCusto() * getFormato().area();
		}
		
	}

	@Override
	public String toString() {
		return "Torta [ " + super.toString() + " | Recheio? = " + recheio + " | Cobertura? = " + cobertura + " ]";
	}

	
	
	
	
	
}

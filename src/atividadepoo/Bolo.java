package atividadepoo;

public abstract class Bolo implements IBolo {

	private int id;
	private double custo;
	private IFormato formato;
	
	
	public Bolo(int id, double custo) {
		
		this.id = id;
		this.custo = custo;
		
	}
	
	
	public Bolo(int id, double custo, IFormato formato) {
		super();
		this.id = id;
		this.custo = custo;
		this.formato = formato;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getCusto() {
		return custo;
	}

	public void setCusto(double custo) {
		this.custo = custo;
	}

	public IFormato getFormato() {
		return formato;
	}

	public void setFormato(IFormato formato) {
		this.formato = formato;
	}

	public boolean getSemLactose() {
		return false;
	}
	
	public void setSemLactose(boolean semLactose) {
		
	}
	
	public boolean getRecheio() {
		return false;
	}
	
	public void setRecheio(boolean recheio) {
		
	}

	public boolean getCobertura() {
		return false;
	}
	
	public void setCobertura(boolean cobertura) {
		
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof IBolo) {
            Bolo outro = (Bolo) o;
            return this.id == outro.id;
        }
        return false;
	}


	@Override
	public String toString() {
		return "id = " + id + " | Preço = R$" + preco() + " | Formato = " + formato;
	}
	
	
	
}

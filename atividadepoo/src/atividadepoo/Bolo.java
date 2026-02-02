package atividadepoo;

import java.util.Objects;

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

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (obj == null)
			return false;
		if (getClass() != o.getClass())
			return false;
		if (this.getId() == ((Bolo) o).getId()) {
			return true;
		} else {
			return false;
		}
		Bolo other = (Bolo) o;
		return Double.doubleToLongBits(custo) == Double.doubleToLongBits(other.custo)
				&& Objects.equals(formato, other.formato) && id == other.id;
	}

	@Override
	public String toString() {
		return "Bolo [id = " + id + " | Preço = " + custo + " | Formato = " + formato + "]";
	}
	
	
	
}

package atividadepoo;

import java.util.*;

public class VetorPrateleira implements IPrateleira {

	private int id;
	private IBolo[] prateleira;
	private int qtdBolo;

	
	public VetorPrateleira(int tamanho, int id) {
        this.prateleira = new IBolo[tamanho];
        this.qtdBolo = 0;
        this.id = id;
    }
	
	public VetorPrateleira() {
	}
	
	public int buscar(IBolo bolo) {
		for (int i = 0; i < qtdBolo; i++) {
            if (prateleira[i] != null && prateleira[i].equals(bolo)) {
				return i;
			}
        }
        return -1;
	}

	public boolean cheia() {
		return prateleira.length == qtdBolo;
	}

	public boolean vazia() {
		return qtdBolo == 0;
	}

	public boolean existe(IBolo bolo) {
		if (buscar(bolo) == -1){
			return false;
		} else {
			return true;
		}
	}
	
	public boolean inserir(IBolo bolo) throws SoBoloException{
		if (existe(bolo)) {
			throw new SoBoloException("Esse bolo já está cadastrado!");
		}
		if(cheia()){
			throw new SoBoloException("A prateleira está cheia!");
		}
		
		prateleira[qtdBolo] = bolo;
		qtdBolo++;
		return true;
	}
	
	public IBolo remover(int ind) throws SoBoloException{
		if (ind < 0 || ind >= qtdBolo){
			throw new SoBoloException("Índice inválido.");
		}
        IBolo removido = prateleira[ind];
        for (int i = ind; i < qtdBolo - 1; i++) {
            prateleira[i] = prateleira[i + 1];
        }
        prateleira[ind] = null;
		qtdBolo--;
        return removido;
	}

	public IBolo remover(IBolo bolo) throws SoBoloException {
		int ind = buscar(bolo);
        if (ind == -1) throw new SoBoloException("Esse bolo não está cadastrado!");
        return remover(ind);
	}

	public List<IBolo> listar(char tipoDoBolo) throws SoBoloException {
		List<IBolo> lista = new ArrayList<IBolo>(); 
		tipoDoBolo = Character.toUpperCase(tipoDoBolo);
		if (!(tipoDoBolo == 'S' || tipoDoBolo == 'T')) {
			throw new SoBoloException("Tipo de bolo inválido!");
		} else {
		if (prateleira != null) {
			for (IBolo b : prateleira) {
				if (tipoDoBolo == 'S' && b instanceof BoloSimples) {
					lista.add(b);
				} else if (tipoDoBolo == 'T' && b instanceof Torta) {
					lista.add(b);
				}
			}
		}
		System.out.println(lista);
		return lista;
		}
	}

	public IBolo[] listar() {
		if (prateleira == null) {
			System.out.println("Nenhum bolo cadastrado!");
			return null;
		} else {
			System.out.println(Arrays.toString(prateleira));
		return prateleira;
		}
	}
	
	public IBolo consultar(IBolo bolo) throws SoBoloException{
			int i = buscar(bolo);
			if (i == -1) {
				throw new SoBoloException("Bolo não cadastrado!");
			}
		return prateleira[i];
		
	}

	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Prateleira [ID: " + id + ", Tamanho: " + prateleira.length + ", Bolos: " + qtdBolo + "]";
	}

}

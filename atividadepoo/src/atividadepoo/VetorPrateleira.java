package atividadepoo;

import java.util.*;

public class VetorPrateleira implements Prateleira {

	private List<IBolo> prateleira;
	private int qtdBolo;
	
	public VetorPrateleira(int qtdBolo) {
		this.qtdBolo = qtdBolo;
		this.prateleira = new ArrayList<IBolo>;
	}
	
	public VetorPrateleira() {
	}
	
	public static int buscar(IBolo bolo) {}

	public static boolean cheia(Bolo bolo) {}

	public static boolean vazia(Bolo bolo) {}

	public static boolean existe(Bolo bolo) {}
	
	public boolean inserir(Bolo bolo) throws SoBoloException{
		if (prateleira.contains(bolo.getId())) {
			throw new SoBoloException("Esse bolo já está cadastrado!");
		}
		
		prateleira.add(bolo);
	}
	
	public IBolo remover(Bolo bolo) {
		if (!prateleira.contains(bolo.getId())) {
			throw new SoBoloException("Esse bolo não existe!");
		}
		
		prateleira.remove(bolo);
		return bolo;
	}

	public IBolo listar(char tipoDoBolo) {
		List<IBolo> lista = new ArrayList<IBolo>; 
		for (IBolo b : prateleira) {
			if (tipoDoBolo == 'S' && b instanceof BoloSimples) {
				lista.add(b);
			} else if (tipoDoBolo == 'T' && b instanceof Torta) {
				lista.add(b);
			}
		}
	}
	
	public IBolo consultar(IBolo bolo) throws SoBoloException{
		for (IBolo b : prateleira) {
			if (b.equals(bolo)) {
				return b;
			}
		}
		throw new SoBoloException("Bolo não cadastrado!");
	}
	
	
}

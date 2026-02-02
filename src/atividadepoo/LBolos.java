package atividadepoo;

import java.util.ArrayList;
import java.util.List;

public class LBolos {
    private ArrayList<Bolo> listabolos;

    public LBolos() {
        this.listabolos = new ArrayList<Bolo>();
    }

    public void inserir(Bolo bolo) {
        for (Bolo b : listabolos) {
            if (b.getId() == bolo.getId()) {
                System.out.println("Um bolo com esse ID já está cadastrado!");
                return;
            }
        }
        listabolos.add(bolo);
        System.out.println("Bolo cadastrado com sucesso!");
        
    }
    public Bolo buscar(int id) {
        for (Bolo b : listabolos) {
            if (b.getId() == id) {
                return b;
            }
        }
        System.out.println("Bolo não encontrado!");
        return null;
    }

    public List<IBolo> listar(char tipoDoBolo) throws SoBoloException {
		List<IBolo> lista = new ArrayList<IBolo>(); 
		if (!(Character.toUpperCase(tipoDoBolo) == 'S' || Character.toUpperCase(tipoDoBolo) == 'T')) {
			throw new SoBoloException("Tipo de bolo inválido!");
            
		} else {
		for (IBolo b : listabolos) {
			if (Character.toUpperCase(tipoDoBolo) == 'S' && b instanceof BoloSimples) {
				lista.add(b);
			} else if (Character.toUpperCase(tipoDoBolo) == 'T' && b instanceof Torta) {
				lista.add(b);
			}
		}
		if (lista.isEmpty()) {
			System.out.println("Nenhum bolo do tipo especificado cadastrado.");
		} else {
            System.out.println(lista);
			return lista;
		}
        return null;
    }
		
	}

	public List<Bolo> listar() throws SoBoloException {
        if (listabolos.isEmpty()) {
            throw new SoBoloException("Nenhum bolo cadastrado!");
        } else {
            System.out.println(this.listabolos);
		    return this.listabolos;
        }
	}

    public ArrayList<Bolo> getListabolos() {
        return listabolos;
    }

    public void remover(int id) throws SoBoloException {
        int index = -1;
        for (int i = 0; i < listabolos.size(); i++) {
            if (listabolos.get(i).getId() == id) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new SoBoloException("Bolo não encontrado!");
        }
        listabolos.remove(index);
        System.out.println("Bolo removido com sucesso!");
    }
}

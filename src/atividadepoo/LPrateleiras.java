package atividadepoo;

import java.util.ArrayList;
import java.util.List;

public class LPrateleiras {

    private ArrayList<VetorPrateleira> listaprateleiras;

    public LPrateleiras() {
        this.listaprateleiras = new ArrayList<VetorPrateleira>();
    }

    public void inserir(VetorPrateleira prateleira) {
        for (VetorPrateleira p : listaprateleiras) {
            if (p.getId() == prateleira.getId()) {
                System.out.println("Uma prateleira com esse ID já está cadastrada!");
                return;
            }
        }
        listaprateleiras.add(prateleira);
        System.out.println("Prateleira cadastrada com sucesso!");
    }

	public List<VetorPrateleira> listar() throws SoBoloException {
        if (listaprateleiras.isEmpty()) {
            
            throw new SoBoloException("Nenhuma prateleira cadastrada!");
            
        } else {
            System.out.println(this.listaprateleiras);
		return this.listaprateleiras;
        }
        
	}

    public VetorPrateleira buscar(int id) throws SoBoloException {
        for (VetorPrateleira p : listaprateleiras) {
            if (p.getId() == id) {
                return p;
            }     
        } 
        return null;
    }

    public void adicionarBoloAPrateleira(int idPrateleira, int idBolo, LBolos listaBolos) throws SoBoloException {
        
        if (buscar(idPrateleira) == null) {
            throw new SoBoloException("Prateleira não encontrada!");
        }
        
        if (listaBolos.buscar(idBolo) == null) {
            throw new SoBoloException("Bolo não encontrado!");
        }
        buscar(idPrateleira).inserir(listaBolos.buscar(idBolo));
        System.out.println("Bolo adicionado à prateleira com sucesso!");
    }

    public void remover(int id) throws SoBoloException {
        int index = -1;
        for (int i = 0; i < listaprateleiras.size(); i++) {
            if (listaprateleiras.get(i).getId() == id) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new SoBoloException("Prateleira não encontrada!");
        }
        listaprateleiras.remove(index);
        System.out.println("Prateleira removida com sucesso!");
    }
}

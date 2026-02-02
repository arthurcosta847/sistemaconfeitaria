package atividadepoo;

import java.util.List;

public interface IPrateleira {
	
	public int buscar(IBolo bolo);

	public boolean cheia();

	public boolean vazia();

	public boolean existe(IBolo bolo);
	
	public boolean inserir(IBolo bolo) throws SoBoloException;
	
	public IBolo remover(IBolo bolo) throws SoBoloException;

	public IBolo remover(int id) throws SoBoloException;

	public List<IBolo> listar(char tipoDobolo) throws SoBoloException;

	public IBolo[] listar();
	
	public IBolo consultar(IBolo bolo) throws SoBoloException;
}

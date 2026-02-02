package atividadepoo;

public interface IPrateleira {
	
	public static int buscar(IBolo bolo) {}

	public static boolean cheia(Bolo bolo) {}

	public static boolean vazia(Bolo bolo) {}

	public static boolean existe(Bolo bolo) {}
	
	public static boolean inserir(Bolo bolo) {}
	
	public static IBolo remover(Bolo bolo) {}

	public static IBolo listar(char tipoDobolo) {}
	
	public static IBolo consultar(Bolo bolo) {}
}

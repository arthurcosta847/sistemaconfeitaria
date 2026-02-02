package atividadepoo;
import java.util.Scanner;
public class SoBoloApp extends Menus {
    public static void main(String[] args) throws SoBoloException {
        LPrateleiras listaprateleiras = new LPrateleiras();
        LBolos listabolos = new LBolos();
        menu(listaprateleiras, listabolos);
}
}
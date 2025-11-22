
import semana.pkg13p.impresora.Impresora;

public class ImpresoraGenerica<T> implements Impresora<T> {

    @Override
    public void imprimir(T dato) {
        System.out.println("Imprimiendo: " + dato);
    }
}
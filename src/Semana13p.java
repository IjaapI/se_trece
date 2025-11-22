
public class Semana13p {


    public static void main(String[] args) {

        ImpresoraGenerica<Integer> impresoraNum = new ImpresoraGenerica<>();
        impresoraNum.imprimir(123);

        ImpresoraGenerica<String> impresoraTexto = new ImpresoraGenerica<>();
        impresoraTexto.imprimir("Hola mundo");

        ImpresoraGenerica<Double> impresoraDecimal = new ImpresoraGenerica<>();
        impresoraDecimal.imprimir(3.1416);
    }
    
}

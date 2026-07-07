import carros.CarroCorrida;
import carros.CarroEletrico;
import carros.Garagem;

public class Main {
    public static void main(String[] args) {
        CarroCorrida f1 =new CarroCorrida("Ferrari",200);
        CarroEletrico eletrico =new CarroEletrico("BYD",120);
        f1.acelerar(f1);
        Garagem garagem =new Garagem();
        garagem.estacionarCarro(f1);
        garagem.estacionarCarro(eletrico);
        garagem.exibirCarros();
    }
}
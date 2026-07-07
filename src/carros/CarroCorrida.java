package carros;

public class CarroCorrida extends Carro {

    public CarroCorrida(String modelo, int velocidade){
        this.setModelo(modelo);
        this.setVelocidade(velocidade);
        System.out.format("\nModelo: %s\nVelocidade: %d\nCombustivel: %d\n",getModelo(),getVelocidade(),getCombustivel());
    }

    @Override
    public void acelerar(Carro adversario){
        setCombustivel(getCombustivel()-10);
        setVelocidade(getVelocidade()+20);
        System.out.format("\n%s Acelerou\nCombustivél restante: %d",getModelo(),getCombustivel());
        System.out.format("\nVelocidade Atual: %d\n\n",getVelocidade());
    }
}

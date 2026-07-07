package carros;

public class CarroEletrico extends Carro {
    public CarroEletrico(String modelo, int velocidade){
        this.setModelo(modelo);
        this.setVelocidade(velocidade);
    }

    @Override
    public void acelerar(Carro adversario){
        adversario.setVelocidade(adversario.getVelocidade()-15);
        System.out.println("Velocidade do Adversário: "+adversario.getVelocidade());
    }

}

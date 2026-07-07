package carros;

public class Carro {
    private String modelo;
    private  int velocidade;
    private int combustivel=100;

    public Carro(){

    }
    public void acelerar(Carro adversario){
        System.out.println("\ncarros.Carro acelerando! ");
    }

    public String getModelo(){
        return modelo;
    }
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
    public int getCombustivel(){
        return combustivel;
    }

    public void setCombustivel(int combustivel) {
        this.combustivel = combustivel;
    }
    public int getVelocidade(){
       return velocidade;
    }
    public void setVelocidade(int velocidade){
        this.velocidade=velocidade;
    }

}

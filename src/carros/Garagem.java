package carros;

import java.util.ArrayList;

public class Garagem {
    ArrayList <Carro> vagas = new ArrayList<Carro>();
    public void estacionarCarro(Carro carro){
        vagas.add(carro);
        System.out.format("%s estacionou na garagem!\n",carro.getModelo());
    }
    public void exibirCarros(){
        for (Carro carro : vagas){
            System.out.println("Modelo carros.Carro: "+carro.getModelo()+" Combustivel: "+carro.getCombustivel()+"l");
        }
    }
}

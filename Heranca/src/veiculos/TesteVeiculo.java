package veiculos;
/*Classe de Teste:
Crie instâncias das classes.
Crie uma variável do tipo Veiculo e faça-a apontar para um Aviao. Chame o método mover().
Mude a mesma variável para apontar para um CarroEletrico. Chame o método mover() novamente.*/
public class TesteVeiculo {
    public static void main(String[] args){
        Aviao av1 = new Aviao(12000.0f, "Boeing", "737", 850.0f);
        CarroEletrico cre1 = new CarroEletrico(400, "Model 3", "Tesla", 200.0f);

        Veiculo veiculo;

        veiculo = av1;
        veiculo.mover();

        veiculo = cre1;
        veiculo.mover();

        //pegar código atualizado com professor
    }

}

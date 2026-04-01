package veiculos;
/*Exercício 1:
Enunciado:
Modele um sistema de transporte seguindo as instruções abaixo:

Classe Pai Veiculo:
Atributos: marca (String), modelo (String), velocidade (float).
Método mover(): Deve imprimir "Veículo se movendo...".
Método abastecer(): Deve imprimir "Veículo reabastecendo...".
*/
public class Veiculo {
    protected String marca, modelo;
    protected float velocidade;

    public Veiculo(){
    }

    public Veiculo(String marca, String modelo, float velocidade){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = velocidade;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(float velocidade) {
        this.velocidade = velocidade;
    }

    @Override
    public String toString(){
        return "Veiculo= {" +
                "marca= " + marca +
                ", modelo= " + modelo +
                ", velocidade= " + velocidade +
                "}";
    }

    public void mover(){
        System.out.println("Veículo se movendo...");
    }

    public void abastecer(){
        System.out.println("Veículo reabastecendo...");
    }
}

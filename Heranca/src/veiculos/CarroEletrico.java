package veiculos;
/*Classe Filha CarroEletrico:
Atributo próprio: autonomiaBateria (int).
Anule o método mover(): Deve imprimir "Carro elétrico movendo-se silenciosamente".
Anule o método abastecer(): Deve imprimir "Recarregando bateria em posto de carga rápida".*/
public class CarroEletrico extends Veiculo{
    private int autonomiaBateria;

    public CarroEletrico(){
        super();
    }

    public CarroEletrico(int autonomiaBateria, String modelo, String marca, float velocidade){
        super(marca, modelo, velocidade);
        this.autonomiaBateria = autonomiaBateria;
    }

    public int getAutonomiaBateria(){
        return autonomiaBateria;
    }

    public void setAutonomiaBateria(int autonomiaBateria){
        this.autonomiaBateria = autonomiaBateria;
    }

    @Override
    public void mover(){
        System.out.println("Carro elétrico movendo-se silenciosamente.");
    }

    @Override
    public void abastecer(){
        System.out.println("Recarregando bateria em posto de carga rápida.");
    }

    @Override
    public String toString() {
        return "Carro Eletrico{" +
                super.toString() +
                ", autonomia bateria= " + autonomiaBateria +
                "}";
    }
}

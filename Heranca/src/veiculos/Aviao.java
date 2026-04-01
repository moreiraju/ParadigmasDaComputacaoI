package veiculos;
/*Enunciado:
Modele um sistema de transporte seguindo as instruções abaixo:

Classe Pai Veiculo:
Atributos: marca (String), modelo (String), velocidade (float).
Método mover(): Deve imprimir "Veículo se movendo...".
Método abastecer(): Deve imprimir "Veículo reabastecendo...".

Classe Filha Aviao:
Atributo próprio: altitudeMax (float).
Anule o método mover(): Deve imprimir "Avião voando a [velocidade] km/h e [altitude] metros".
Anule o método abastecer(): Deve imprimir "Abastecendo com querosene de aviação".*/
public class Aviao extends Veiculo{
    private float altitudeMax;

    public Aviao(){
        super();
    }

    public Aviao(float altitudeMax, String marca, String modelo, float velocidade){
        super(marca, modelo, velocidade);
        this.altitudeMax = altitudeMax;
    }

    public float getAltitudeMax() {
        return altitudeMax;
    }

    public void setAltitudeMax(float altitudeMax) {
        this.altitudeMax = altitudeMax;
    }

    @Override
    public void mover(){
        System.out.println("Avião voando a " + this.velocidade + " km/h e " + this.altitudeMax + " metros.");
    }

    @Override
    public void abastecer(){
        System.out.println("Abastecendo com querosene de aviação.");
    }

    @Override
    public String toString(){
        return "Avião{" +
                super.toString() +
                ", altitude maxima= " + altitudeMax +
                "}";
    }
}

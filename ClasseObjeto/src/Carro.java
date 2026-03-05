import java.sql.SQLOutput;

public class Carro{
    //variaveis ou propriedade ou atributos
    public String marca, modelo; // tipo de dado classe
    public float velocidade; // tipo de dado primitivo -> não tem metodo ao seu dispor
    public boolean motor; //tipo de dado primitivo

    //metodo converte o objeto em String
    public String toString(){
        //this representa o objeto que chama o metodo
        return " Marca: " + this.marca +
                " Modelo: " + this.modelo +
                " Velocidade: " + this.velocidade +
                " Motor: " + this.motor;
    }

    //Liga o carro
    public void ligar(){
        if(!this.motor) {
            this.motor = true;
            System.out.println("Motor ligado.");
        } else {
            System.out.println("Motor já está ligado");
        }
    }

    //Desliga o carro
    public void desligar(){
        if(this.motor) {
            this.motor = false;
            this.velocidade = 0;
            System.out.println("Motor desligado.");
        } else System.out.println("Motor já está desligado");

    }

    //Acelera o carro
    public void acelerar(float x){
        if(this.motor){
            this.velocidade += x;
            System.out.println("Nova valocidade: " + this.velocidade);
        }
    }

    //Frear o carro
    public void frear(float x){
        if (this.motor && this.velocidade - x >= 0){
            this.velocidade -= x;
            System.out.println("Nova valocidade: " + this.velocidade);
        }
        else System.out.println("Não foi possível frear!");
    }

    //metodo construtir com 4 parametros (todos)
    public Carro(String marca, String modelo, float velocidade, boolean motor){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = velocidade;
        this.motor = motor;
    }
}
package tarefa;

public class SmartHome {
    public static void main(String[] args) {

        // Fechadura
        FechaduraEletronica fechadura = new FechaduraEletronica();
        fechadura.validarAcesso("1234");
        fechadura.ligar();   // destrancar
        fechadura.desligar(); // trancar

        System.out.println("-------------------");

        // Termostato
        TermostatoSmart termostato = new TermostatoSmart();
        termostato.ligar();
        termostato.lerTemperatura();
        termostato.desligar();

        System.out.println("-------------------");

        // Polimorfismo
        DispositivoLigavel dispositivo;

        dispositivo = new FechaduraEletronica();
        dispositivo.ligar(); // comportamento da fechadura

        dispositivo = new TermostatoSmart();
        dispositivo.ligar(); // comportamento do termostato
    }
}


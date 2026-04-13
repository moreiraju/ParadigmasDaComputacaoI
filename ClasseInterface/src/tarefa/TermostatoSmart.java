package tarefa;

public class TermostatoSmart implements DispositivoLigavel, SensorTemperatura {

    private boolean ligado = false;
    private double temperatura = 25.0;

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Termostato ligado.");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Termostato desligado.");
    }

    @Override
    public double lerTemperatura() {
        if (ligado) {
            System.out.println("Temperatura atual: " + temperatura + "°C");
            return temperatura;
        } else {
            System.out.println("Termostato desligado. Não é possível ler a temperatura.");
            return 0;
        }
    }
}




public class ArCondicionado {
    private String marca, modelo;
    private int temperatura;
    private boolean ligado;

    // construtor vazio
    public ArCondicionado(){

    }

    // construtor com parâmetros
    public ArCondicionado(String marca, String modelo, int temperatura, boolean ligado){
        this.setMarca(marca);
        this.setModelo(modelo);
        this.setTemperatura(temperatura);
        this.ligado = ligado;
    }

    // setter temperatura
    public void setTemperatura(int t){
        if (t >= 16 && t <= 30){
            this.temperatura = t;
        }
        else System.out.println("Temperatura fora da faixa");
    }

    public int getTemperatura(){
        return this.temperatura;
    }

    // setter marca
    public void setMarca(String m){
        if (m.length() >= 3){
            this.marca = m;
        }
        else System.out.println("Marca inválida");
    }

    public String getMarca(){
        return this.marca;
    }

    // setter modelo
    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getModelo(){
        return this.modelo;
    }

    public void setLigado(boolean ligado){
        this.ligado = ligado;
    }

    public boolean isLigado(){
        return this.ligado;
    }

    // método público
    public void ativarModoTurbo(){
        if (this.verificarCompressor()){
            System.out.println("Modo turbo ativado!");
            this.setTemperatura(16);
        }
        else System.out.println("Falha no compressor. Turbo não ativado.");
    }

    // método privado
    private boolean verificarCompressor(){
        System.out.println("Verificando compressor...");
        int randomico = (int)(Math.random() * 10);

        if (randomico > 2){
            System.out.println("Compressor OK");
            return true;
        }
        else{
            System.out.println("Falha no compressor");
            return false;
        }
    }

    public String toString(){
        return "Marca: " + marca +
                "\nModelo: " + modelo +
                "\nTemperatura: " + temperatura +
                "\nLigado: " + ligado;
    }
}

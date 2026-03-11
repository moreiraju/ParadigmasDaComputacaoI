public class Drone {
    private String codigo;
    private float altura;
    private int bateria;
    private boolean emVoo;

    public Drone(){

    }

    public Drone(String codigo, float altura, int bateria){
        this.setCodigo(codigo);
        this.setAltura(altura);
        this.setBateria(bateria);
        this.emVoo = false;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public String getCodigo(){
        return this.codigo;
    }

    // setter altura
    public void setAltura(float a){
        if (a >= 0 && a <= 120){
            this.altura = a;
        }
        else System.out.println("Altura inválida");
    }

    public float getAltura(){
        return this.altura;
    }

    // setter bateria
    public void setBateria(int b){
        if (b >= 0 && b <= 100){
            this.bateria = b;
        }
        else System.out.println("Bateria inválida");
    }

    public int getBateria(){
        return this.bateria;
    }

    public boolean isEmVoo(){
        return this.emVoo;
    }

    // método de decolagem
    public void decolar(){
        if (this.bateria > 20){
            if (this.testarMotores()){
                System.out.println("Drone decolando...");
                this.emVoo = true;
                this.setAltura(2);
            }
            else System.out.println("Motores falharam");
        }
        else System.out.println("Bateria insuficiente para decolar");
    }

    // método privado
    private boolean testarMotores(){
        System.out.println("Testando hélices...");
        System.out.println("Calibrando GPS...");

        int randomico = (int)(Math.random() * 10);

        if (randomico < 8){
            System.out.println("Motores prontos");
            return true;
        }
        else{
            System.out.println("Erro nos motores");
            return false;
        }
    }

    // subir
    public void subir(float x){
        this.setAltura(this.altura + x);
    }

    // descer
    public void descer(float x){
        this.setAltura(this.altura - x);
    }
}

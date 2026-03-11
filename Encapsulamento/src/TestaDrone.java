public class TestaDrone {

    public static void main(String[] args){

        // cria drone
        Drone d1 = new Drone("DR001", 0, 50);

        System.out.println("Altura atual: " + d1.getAltura());
        System.out.println("Bateria: " + d1.getBateria());

        // tentar decolar
        d1.decolar();

        // subir
        d1.subir(20);
        System.out.println("Altura após subir: " + d1.getAltura());

        // descer
        d1.descer(5);
        System.out.println("Altura após descer: " + d1.getAltura());

        // teste de altura inválida
        d1.subir(200);

    }

}

public class TestaArCondicionado {

    public static void main(String[] args){

        // cria objeto
        ArCondicionado ar1 = new ArCondicionado("LG", "Split", 22, true);

        // mostra dados
        System.out.println(ar1);

        // alterar temperatura
        ar1.setTemperatura(18);
        System.out.println("Temperatura atual: " + ar1.getTemperatura());

        // temperatura inválida
        ar1.setTemperatura(10);

        // ativar modo turbo
        ar1.ativarModoTurbo();

        // mostrar novamente
        System.out.println(ar1);

    }

}

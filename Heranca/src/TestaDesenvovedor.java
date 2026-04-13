import java.util.ArrayList;
public class TestaDesenvovedor {
    public static void exibir(Desenvolvedor camaleao){
        camaleao.codar();
        System.out.println(camaleao.toString() + " Bônus " + camaleao.calcularBonus());
    }
    public static void main(String[] args){

        Junior jr1 = new Junior("Julior", "Java", 4000, "Fulano");
        exibir(jr1);

        Pleno pl1 = new Pleno("Fulano", "Java", 6000, 5);
        exibir(pl1);

        Senior sn1 = new Senior("Ciclano", "Java", 8000, 2000);
        exibir(sn1);

        ArrayList<Desenvolvedor> empresa = new ArrayList<Desenvolvedor>();
        //adicionando os devs no vetor
        empresa.add(jr1);
        empresa.add(pl1);
        empresa.add(sn1);
        for(Desenvolvedor dev : empresa){
            exibir(dev);
        }
    }

}

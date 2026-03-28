/*Utilizando a estrutura de classes Desenvolvedor, Junior, Pleno e Senior que
fizemos em sala, crie uma classe chamada TestaVetorPolimorfico. No método main, realize os
seguintes passos:
Crie um vetor (array) de tamanho 4 do tipo Desenvolvedor. Preencha o vetor com:
Um objeto Junior.
Um objeto Pleno.
Um objeto Senior.
Um objeto Desenvolvedor (genérico).
Utilizando um laço de repetição (for ou foreach), percorra o vetor e, para cada objeto:
Chame o método codar().
Imprima o resultado do método calcularBonus().
Imprima o toString() do objeto.*/
public class TestaVetorPolimorfico {
    public static void main(String[] args){
        Desenvolvedor devs[] = new Desenvolvedor[4];
        devs[0] = new Junior("Julior", "Java", 4000, "Fulano");
        devs[1] = new Pleno("Fulano", "Java", 6000, 5);
        devs[2] = new Senior("Ciclano", "Java", 8000, 2000);
        devs[3] = new Desenvolvedor("Dev", "Python", 3000);

        for(Desenvolvedor dev : devs){
            dev.codar();
            System.out.println("Bônus: " + dev.calcularBonus());
            System.out.println(dev.toString());
        }

    }
}

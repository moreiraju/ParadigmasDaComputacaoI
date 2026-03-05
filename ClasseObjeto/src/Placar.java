public class Placar {
    //variaveis ou propriedade ou atributos
    public String nomeTimeCasa, nomeTimeVistante; // tipo de dado classe
    public int pontosCasa, pontosVisitante, periodoQuarto; // tipo de dado primitivo -> não tem metodo ao seu dispor

    //metodo construtir
    public Placar(String nomeTimeCasa, String nomeTimeVistante ){
        this.nomeTimeCasa = nomeTimeCasa;
        this.nomeTimeVistante = nomeTimeVistante;
        this.pontosCasa = 0;
        this.pontosVisitante = 0;
        this.periodoQuarto = 1;
    }

    /* registrarPonto(String time, int tipo): O parâmetro time diz qual time pontuou
     ("casa" ou "visitante"). O parâmetro tipo recebe o valor do ponto
     ($1$ para lance livre, $2$ para cesta normal ou $3$ para cesta de três).
     O metodo deve somar ao atributo correspondente. */

    public void registrarPonto(String nomeTime, int tipo){
        int pontos = 0;
        if(tipo == 1){
            pontos = 1;
        } else if (tipo == 2){
            pontos = 2;
        } else if ( tipo == 3){
            pontos = 3;
        } else {
            System.out.println("Valor inválido!");
            return;
        }

        if(nomeTime.equalsIgnoreCase("visitante")){
            this.pontosVisitante += pontos;
        } else if(nomeTime.equalsIgnoreCase("casa")){
            this.pontosCasa += pontos;
        } else {
            System.out.println("Time inválido");
        }
    }

	/*o	proximoQuarto(): Incrementa o periodoQuarto. Se já estiver no $4$, deve avisar que o jogo terminou.*/
    public void proximoQuarto(){
        if(this.periodoQuarto < 4){
            this.periodoQuarto++;
            System.out.println("Período " + this.periodoQuarto + " iniciado!");
        } else {
            System.out.println("O jogo já terminou");
        }
    }

	/*toString(): Exibe o placar atual: "TIME A [pontos] x [pontos] TIME B - Período: [quarto]".*/
    public String toString(){
        return this.nomeTimeCasa + " " + this.pontosCasa +
                " x " +
                this.pontosVisitante + " " + this.nomeTimeVistante +
                " - Período: " + this.periodoQuarto;
    }
}

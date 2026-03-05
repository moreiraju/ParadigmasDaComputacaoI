public class Streaming {
    //variaveis ou propriedade ou atributos
    public String usuario, plano, ultimoFilmeAssistido; // tipo de dado classe
    public float mensalidade; // tipo de dado primitivo -> não tem metodo ao seu dispor
    public boolean ativo; //tipo de dado primitivo

    //metodo construtir
    public Streaming(String usuario, String plano ){
        this.usuario = usuario;
        this.plano = plano;
        this.ativo = true;
        this.ultimoFilmeAssistido = "";

        if(plano.equalsIgnoreCase("Básico")){
            this.mensalidade = 25.90f;
        } else if(plano.equalsIgnoreCase("Premium")){
            this.mensalidade = 45.90f;
        } else if(plano.equalsIgnoreCase("Família")){
            this.mensalidade = 60.90f;
        }
    }

    /* assistirFilme(String nomeFilme): Se a conta estiver ativa, atualiza o ultimoFilmeAssistido
     e imprime "Assistindo: [nome]". Se estiver inativa, avisa que precisa pagar a fatura.*/
    public void assistirFilme(String nomeFilme){
        if(this.ativo == true){
            this.ultimoFilmeAssistido = nomeFilme;
            System.out.println("Assistindo: " + nomeFilme);
        } else {
            System.out.println("É necessário pagar a fatura!");
        }
    }

	/*o	cancelarAssinatura(): Muda o status ativo para false*/
    public void cancelarAssinatura(){
        if(!this.ativo){
            System.out.println("Conta já suspensa!");
        }else {
            this.ativo = false;
            System.out.println("Assinatura cancelada!");
        }
    }

	/*o	toString(): Exibe todos os dados, formatando o status de
	"Ativo" para "Suspenso" se for falso.*/
    public String toString(){
        //this representa o objeto que chama o metodo
        return " Usuário: " + this.usuario +
                " | Plano: " + this.plano +
                " | Mensalidade: R$" + this.mensalidade +
                " | Ativo: " + (this.ativo ? "Ativo" : "Suspenso") +
                " | Último filme assistido: " + this.ultimoFilmeAssistido;
    }
}

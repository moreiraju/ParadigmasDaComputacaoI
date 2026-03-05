public class Conta {
    //variaveis ou propriedade ou atributos
    public String nomeCliente; // tipo de dado classe
    public float saldo; // tipo de dado primitivo -> não tem metodo ao seu dispor
    public boolean status; //tipo de dado primitivo
    public int numeroConta, agencia;

    //metodo construtir
    public Conta(int numeroConta, int agencia, String nomeCliente){
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = 0.0f;
        this.status = true;
    }

    /*o	depositar(float valor): Só deve permitir o depósito se a conta estiver ativa.
    Se estiver ativa, soma o valor ao saldo e exibe uma mensagem de confirmação.*/

    public void depositar(float valor){
        if(this.status == true){
            this.saldo += valor;
            System.out.println("Novo depósito realizado de: " + valor + ". Saldo atual: "+ this.saldo);
        } else {
            System.out.println("A conta não está ativa para depositar!");
        }
    }
	/*sacar(float valor): Só deve permitir o saque se a conta estiver ativa e se o saldo
    atual for maior ou igual ao valor solicitado. Caso contrário, exibe uma mensagem de erro
    ("Saldo insuficiente" ou "Conta inativa").*/

    public void sacar(float valor){
        if(!this.status){
            System.out.println("Conta inativa!");
        } else if(this.saldo < valor){
            System.out.println("Saldo insuficiente!");
        }else {
            this.saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        }
    }

	/*encerrarConta(): Altera o status da conta para false apenas se o saldo estiver zerado.
    Se houver dinheiro na conta, deve avisar que o cliente precisa sacar o valor antes de encerrar.*/

    public void encerrarConta(){
        if(!this.status){
            System.out.println("Conta já encerrada!");
        } else if(this.saldo == 0){
            this.status = false;
            System.out.println("Conta encerrada com sucesso!");
        } else {
            System.out.println("Antes de encerrar a conta deve sacar todo o valor depositado!");
        }
    }


	/*toString(): Deve retornar uma String formatada contendo todos os dados da conta
    (Número, Agência, Cliente, Saldo atual e se está Ativa ou Encerrada).*/

    //metodo converte o objeto em String
    public String toString(){
        //this representa o objeto que chama o metodo
        return " Numero da Conta: " + this.numeroConta +
                " | Agencia: " + this.agencia +
                " | Cliente: " + this.nomeCliente +
                " | Saldo R$: " + this.saldo +
                " | Status: " + (this.status ? "Ativa" : "Encerrada");
    }
}

public class TestaConta {
    public static void main(String[] args){
        /*1.	Instancie um objeto c1 para o cliente "João Silva".
        2.	Tente realizar um depósito de $R\$ 500,00$.
        3.	Tente realizar um saque de $R\$ 200,00$ e imprima o estado da conta.
        6.	Tente encerrar a conta c1 enquanto ela ainda tem saldo e veja o que acontece.
        7.	Saque o restante do dinheiro de c1, encerre a conta e imprima os dados
        finais para confirmar o status. */

        Conta obj1= new Conta( 1, 1, "João Silva");
        System.out.println(obj1.toString());
        obj1.depositar(500);
        obj1.sacar(200);
        System.out.println(obj1.toString());
        obj1.encerrarConta();
        obj1.sacar(300);
        obj1.encerrarConta();
        System.out.println(obj1.toString());

        /* 4.	Instancie um objeto c2 para a cliente "Maria Souza".
        5.	Tente sacar $R\$ 50,00$ (sem ter saldo) e verifique a mensagem de erro. */
        Conta obj2 = new Conta(2, 2, "Maria Souza");
        System.out.println(obj2.toString());
        obj2.sacar(50);


    }

}

package tarefa;

public class FechaduraEletronica implements Autenticavel, DispositivoLigavel {

    private String senhaCorreta = "1234";
    private boolean acessoPermitido = false;

    @Override
    public void validarAcesso(String senha) {
        if (senha.equals(senhaCorreta)) {
            acessoPermitido = true;
            System.out.println("Acesso permitido!");
        } else {
            acessoPermitido = false;
            System.out.println("Acesso negado!");
        }
    }

    @Override
    public void ligar() {
        if (acessoPermitido) {
            System.out.println("Fechadura destrancada.");
        } else {
            System.out.println("Acesso não validado. Não é possível destrancar.");
        }
    }

    @Override
    public void desligar() {
        System.out.println("Fechadura trancada.");
    }
}


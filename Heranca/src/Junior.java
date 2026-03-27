public class Junior extends Desenvolvedor{
    private String mentor;

    public Junior(){
        super(); //mentor da super classe
    }

    public Junior(String nome, String linguagem, float salarioBase, String mentor){
        super(nome, linguagem, salarioBase);
        this.mentor = mentor;
    }

    public String getMentor() {
        return mentor;
    }

    public void setMentor(String mentor) {
        this.mentor = mentor;
    }

    @Override //anulação de método
    public void codar(){
        System.out.println("Junior desenvolvendo código com mentorias de " + this.mentor);
    }

    @Override
    public String toString(){
        return "Junior{" +
                //toString da subclasse (hernca/ reutilização de código)
                super.toString() +
                " mentor= " + mentor + '\'' +
                "}";
    }

}

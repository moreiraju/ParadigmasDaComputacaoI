public class TestaSmartTv {

    public static void main(String[] args) {

        System.out.println("----- TESTE TV 1 -----");
        //cria uma instância de SmartTv
        SmartTv s1 = new SmartTv();

        //testando setter de volume
        s1.setVolume(-40);
        s1.setVolume(120);
        s1.setVolume(30);
        System.out.println("Volume de s1: " + s1.getVolume());

        //testando aumentar e diminuir volume
        s1.aumentarVolume(20);
        System.out.println("Volume após aumentar: " + s1.getVolume());

        s1.diminuirVolume(10);
        System.out.println("Volume após diminuir: " + s1.getVolume());

        //testando setter de marca
        s1.setMarca("Sony");
        System.out.println("Marca de s1: " + s1.getMarca());

        //marca inválida (mais de 30 caracteres)
        s1.setMarca("MarcaMuitoMuitoMuitoMuitoMuitoGrande");

        //testando setter de modelo
        s1.setModelo("Bravia");
        System.out.println("Modelo de s1: " + s1.getModelo());

        //modelo inválido (começa com minúscula)
        s1.setModelo("bravia");

        //testando youtube
        s1.abrirYouTube();


        System.out.println("\n----- TESTE TV 2 -----");
        SmartTv s2 = new SmartTv("Samsung", "Qled de 45 polegadas", 0);

        System.out.println("Marca: " + s2.getMarca());
        System.out.println("Modelo: " + s2.getModelo());
        System.out.println("Volume: " + s2.getVolume());

        s2.aumentarVolume(50);
        System.out.println("Volume após aumentar: " + s2.getVolume());

        s2.abrirYouTube();


        System.out.println("\n----- TESTE TV 3 -----");
        SmartTv s3 = new SmartTv("LG", "WideScreen 65", -30);

        System.out.println("Marca: " + s3.getMarca());
        System.out.println("Modelo: " + s3.getModelo());
        System.out.println("Volume: " + s3.getVolume());

        s3.diminuirVolume(10);
        System.out.println("Volume após diminuir: " + s3.getVolume());

        s3.abrirYouTube();
    }
}